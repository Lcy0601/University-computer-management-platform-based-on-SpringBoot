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
import com.yb.entity.LaboratoryevaluationEntity;
import com.yb.entity.view.LaboratoryevaluationView;

import com.yb.service.LaboratoryevaluationService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 实验室评价
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
@RestController
@RequestMapping("/laboratoryevaluation")
public class LaboratoryevaluationController {
    @Autowired
    private LaboratoryevaluationService laboratoryevaluationService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LaboratoryevaluationEntity laboratoryevaluation,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			laboratoryevaluation.setStudentid((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<LaboratoryevaluationEntity> ew = new QueryWrapper<LaboratoryevaluationEntity>();


        //查询结果
		PageUtils page = laboratoryevaluationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, laboratoryevaluation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LaboratoryevaluationEntity laboratoryevaluation,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date appointmentdatestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date appointmentdateend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<LaboratoryevaluationEntity> ew = new QueryWrapper<LaboratoryevaluationEntity>();
        if(appointmentdatestart!=null) ew.ge("appointmentdate", appointmentdatestart);
        if(appointmentdateend!=null) ew.le("appointmentdate", appointmentdateend);

        //查询结果
		PageUtils page = laboratoryevaluationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, laboratoryevaluation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LaboratoryevaluationEntity laboratoryevaluation){
       	QueryWrapper<LaboratoryevaluationEntity> ew = new QueryWrapper<LaboratoryevaluationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( laboratoryevaluation, "laboratoryevaluation"));
        return R.ok().put("data", laboratoryevaluationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LaboratoryevaluationEntity laboratoryevaluation){
        QueryWrapper< LaboratoryevaluationEntity> ew = new QueryWrapper< LaboratoryevaluationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( laboratoryevaluation, "laboratoryevaluation"));
		LaboratoryevaluationView laboratoryevaluationView =  laboratoryevaluationService.selectView(ew);
		return R.ok("查询实验室评价成功").put("data", laboratoryevaluationView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LaboratoryevaluationEntity laboratoryevaluation = laboratoryevaluationService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(laboratoryevaluation,deSens);
        return R.ok().put("data", laboratoryevaluation);
    }

    /**
     * 前台详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LaboratoryevaluationEntity laboratoryevaluation = laboratoryevaluationService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(laboratoryevaluation,deSens);
        return R.ok().put("data", laboratoryevaluation);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增实验室评价")
    public R save(@RequestBody LaboratoryevaluationEntity laboratoryevaluation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(laboratoryevaluation);
        laboratoryevaluationService.save(laboratoryevaluation);
        return R.ok().put("data",laboratoryevaluation.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增实验室评价")
    @RequestMapping("/add")
    public R add(@RequestBody LaboratoryevaluationEntity laboratoryevaluation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(laboratoryevaluation);
        laboratoryevaluationService.save(laboratoryevaluation);
        return R.ok().put("data",laboratoryevaluation.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改实验室评价")
    public R update(@RequestBody LaboratoryevaluationEntity laboratoryevaluation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(laboratoryevaluation);
        //全部更新
        laboratoryevaluationService.updateById(laboratoryevaluation);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除实验室评价")
    public R delete(@RequestBody Long[] ids){
        laboratoryevaluationService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
