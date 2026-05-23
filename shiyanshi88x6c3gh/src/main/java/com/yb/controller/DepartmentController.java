package com.yb.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.yb.utils.*;
import com.yb.service.*;
import com.yb.entity.*;
import com.yb.entity.view.*;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.yb.annotation.IgnoreAuth;
import com.yb.annotation.SysLog;
import com.yb.entity.DepartmentEntity;
import com.yb.entity.view.DepartmentView;

import com.yb.service.DepartmentService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 院系
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DepartmentEntity department,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DepartmentEntity> ew = new QueryWrapper<DepartmentEntity>();


        //查询结果
		PageUtils page = departmentService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, department), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DepartmentEntity department,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DepartmentEntity> ew = new QueryWrapper<DepartmentEntity>();

        //查询结果
		PageUtils page = departmentService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, department), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DepartmentEntity department){
       	QueryWrapper<DepartmentEntity> ew = new QueryWrapper<DepartmentEntity>();
      	ew.allEq(MPUtil.allEQMapPre( department, "department"));
        return R.ok().put("data", departmentService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DepartmentEntity department){
        QueryWrapper< DepartmentEntity> ew = new QueryWrapper< DepartmentEntity>();
 		ew.allEq(MPUtil.allEQMapPre( department, "department"));
		DepartmentView departmentView =  departmentService.selectView(ew);
		return R.ok("查询院系成功").put("data", departmentView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DepartmentEntity department = departmentService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(department,deSens);
        return R.ok().put("data", department);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DepartmentEntity department = departmentService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(department,deSens);
        return R.ok().put("data", department);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增院系")
    public R save(@RequestBody DepartmentEntity department, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(departmentService.count(new QueryWrapper<DepartmentEntity>().eq("department", department.getDepartment()))>0) {
            return R.error("院系已存在");
        }
        //ValidatorUtils.validateEntity(department);
        departmentService.save(department);
        return R.ok().put("data",department.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增院系")
    @RequestMapping("/add")
    public R add(@RequestBody DepartmentEntity department, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(departmentService.count(new QueryWrapper<DepartmentEntity>().eq("department", department.getDepartment()))>0) {
            return R.error("院系已存在");
        }
        //ValidatorUtils.validateEntity(department);
        departmentService.save(department);
        return R.ok().put("data",department.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改院系")
    public R update(@RequestBody DepartmentEntity department, HttpServletRequest request){
        //ValidatorUtils.validateEntity(department);
        //验证字段唯一性，否则返回错误信息
        if(departmentService.count(new QueryWrapper<DepartmentEntity>().ne("id", department.getId()).eq("department", department.getDepartment()))>0) {
            return R.error("院系已存在");
        }
        //全部更新
        departmentService.updateById(department);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除院系")
    public R delete(@RequestBody Long[] ids){
        departmentService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
