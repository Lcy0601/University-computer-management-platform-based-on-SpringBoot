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
import com.yb.entity.PotentialsafetyhazardEntity;
import com.yb.entity.view.PotentialsafetyhazardView;

import com.yb.service.PotentialsafetyhazardService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 安全隐患
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
@RestController
@RequestMapping("/potentialsafetyhazard")
public class PotentialsafetyhazardController {
    @Autowired
    private PotentialsafetyhazardService potentialsafetyhazardService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PotentialsafetyhazardEntity potentialsafetyhazard,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			potentialsafetyhazard.setStudentid((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<PotentialsafetyhazardEntity> ew = new QueryWrapper<PotentialsafetyhazardEntity>();


        //查询结果
		PageUtils page = potentialsafetyhazardService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, potentialsafetyhazard), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PotentialsafetyhazardEntity potentialsafetyhazard,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date appointmentdatestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date appointmentdateend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date reportingtimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date reportingtimeend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<PotentialsafetyhazardEntity> ew = new QueryWrapper<PotentialsafetyhazardEntity>();
        if(appointmentdatestart!=null) ew.ge("appointmentdate", appointmentdatestart);
        if(appointmentdateend!=null) ew.le("appointmentdate", appointmentdateend);
        if(reportingtimestart!=null) ew.ge("reportingtime", reportingtimestart);
        if(reportingtimeend!=null) ew.le("reportingtime", reportingtimeend);

        //查询结果
		PageUtils page = potentialsafetyhazardService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, potentialsafetyhazard), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( PotentialsafetyhazardEntity potentialsafetyhazard){
       	QueryWrapper<PotentialsafetyhazardEntity> ew = new QueryWrapper<PotentialsafetyhazardEntity>();
      	ew.allEq(MPUtil.allEQMapPre( potentialsafetyhazard, "potentialsafetyhazard"));
        return R.ok().put("data", potentialsafetyhazardService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PotentialsafetyhazardEntity potentialsafetyhazard){
        QueryWrapper< PotentialsafetyhazardEntity> ew = new QueryWrapper< PotentialsafetyhazardEntity>();
 		ew.allEq(MPUtil.allEQMapPre( potentialsafetyhazard, "potentialsafetyhazard"));
		PotentialsafetyhazardView potentialsafetyhazardView =  potentialsafetyhazardService.selectView(ew);
		return R.ok("查询安全隐患成功").put("data", potentialsafetyhazardView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PotentialsafetyhazardEntity potentialsafetyhazard = potentialsafetyhazardService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(potentialsafetyhazard,deSens);
        return R.ok().put("data", potentialsafetyhazard);
    }

    /**
     * 前台详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PotentialsafetyhazardEntity potentialsafetyhazard = potentialsafetyhazardService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(potentialsafetyhazard,deSens);
        return R.ok().put("data", potentialsafetyhazard);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增安全隐患")
    public R save(@RequestBody PotentialsafetyhazardEntity potentialsafetyhazard, HttpServletRequest request){
        //ValidatorUtils.validateEntity(potentialsafetyhazard);
        potentialsafetyhazardService.save(potentialsafetyhazard);
        return R.ok().put("data",potentialsafetyhazard.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增安全隐患")
    @RequestMapping("/add")
    public R add(@RequestBody PotentialsafetyhazardEntity potentialsafetyhazard, HttpServletRequest request){
        //ValidatorUtils.validateEntity(potentialsafetyhazard);
        potentialsafetyhazardService.save(potentialsafetyhazard);
        return R.ok().put("data",potentialsafetyhazard.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改安全隐患")
    public R update(@RequestBody PotentialsafetyhazardEntity potentialsafetyhazard, HttpServletRequest request){
        //ValidatorUtils.validateEntity(potentialsafetyhazard);
        //全部更新
        potentialsafetyhazardService.updateById(potentialsafetyhazard);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除安全隐患")
    public R delete(@RequestBody Long[] ids){
        potentialsafetyhazardService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否



    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,PotentialsafetyhazardEntity potentialsafetyhazard, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("student")) {
            potentialsafetyhazard.setStudentid((String)request.getSession().getAttribute("username"));
        }
        QueryWrapper<PotentialsafetyhazardEntity> ew = new QueryWrapper<PotentialsafetyhazardEntity>();
        long count = potentialsafetyhazardService.count(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, potentialsafetyhazard), params), params));
        return R.ok().put("data", count);
    }

}
