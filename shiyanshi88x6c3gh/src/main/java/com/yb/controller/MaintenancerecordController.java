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
import com.yb.entity.MaintenancerecordEntity;
import com.yb.entity.view.MaintenancerecordView;

import com.yb.service.MaintenancerecordService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 维护记录
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
@RestController
@RequestMapping("/maintenancerecord")
public class MaintenancerecordController {
    @Autowired
    private MaintenancerecordService maintenancerecordService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,MaintenancerecordEntity maintenancerecord,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<MaintenancerecordEntity> ew = new QueryWrapper<MaintenancerecordEntity>();


        //查询结果
		PageUtils page = maintenancerecordService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, maintenancerecord), params), params));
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
    public R list(@RequestParam Map<String, Object> params,MaintenancerecordEntity maintenancerecord,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date maintenancetimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date maintenancetimeend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<MaintenancerecordEntity> ew = new QueryWrapper<MaintenancerecordEntity>();
        if(maintenancetimestart!=null) ew.ge("maintenancetime", maintenancetimestart);
        if(maintenancetimeend!=null) ew.le("maintenancetime", maintenancetimeend);

        //查询结果
		PageUtils page = maintenancerecordService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, maintenancerecord), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( MaintenancerecordEntity maintenancerecord){
       	QueryWrapper<MaintenancerecordEntity> ew = new QueryWrapper<MaintenancerecordEntity>();
      	ew.allEq(MPUtil.allEQMapPre( maintenancerecord, "maintenancerecord"));
        return R.ok().put("data", maintenancerecordService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(MaintenancerecordEntity maintenancerecord){
        QueryWrapper< MaintenancerecordEntity> ew = new QueryWrapper< MaintenancerecordEntity>();
 		ew.allEq(MPUtil.allEQMapPre( maintenancerecord, "maintenancerecord"));
		MaintenancerecordView maintenancerecordView =  maintenancerecordService.selectView(ew);
		return R.ok("查询维护记录成功").put("data", maintenancerecordView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        MaintenancerecordEntity maintenancerecord = maintenancerecordService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(maintenancerecord,deSens);
        return R.ok().put("data", maintenancerecord);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        MaintenancerecordEntity maintenancerecord = maintenancerecordService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(maintenancerecord,deSens);
        return R.ok().put("data", maintenancerecord);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增维护记录")
    public R save(@RequestBody MaintenancerecordEntity maintenancerecord, HttpServletRequest request){
        //ValidatorUtils.validateEntity(maintenancerecord);
        maintenancerecordService.save(maintenancerecord);
        return R.ok().put("data",maintenancerecord.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增维护记录")
    @RequestMapping("/add")
    public R add(@RequestBody MaintenancerecordEntity maintenancerecord, HttpServletRequest request){
        //ValidatorUtils.validateEntity(maintenancerecord);
        maintenancerecordService.save(maintenancerecord);
        return R.ok().put("data",maintenancerecord.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改维护记录")
    public R update(@RequestBody MaintenancerecordEntity maintenancerecord, HttpServletRequest request){
        //ValidatorUtils.validateEntity(maintenancerecord);
        //全部更新
        maintenancerecordService.updateById(maintenancerecord);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除维护记录")
    public R delete(@RequestBody Long[] ids){
        maintenancerecordService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
