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
import com.yb.entity.ExperimentalequipmentEntity;
import com.yb.entity.view.ExperimentalequipmentView;

import com.yb.service.ExperimentalequipmentService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.StoreupService;
import com.yb.entity.StoreupEntity;

/**
 * 实验设备
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
@RestController
@RequestMapping("/experimentalequipment")
public class ExperimentalequipmentController {
    @Autowired
    private ExperimentalequipmentService experimentalequipmentService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ExperimentalequipmentEntity experimentalequipment,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ExperimentalequipmentEntity> ew = new QueryWrapper<ExperimentalequipmentEntity>();


        //查询结果
		PageUtils page = experimentalequipmentService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, experimentalequipment), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ExperimentalequipmentEntity experimentalequipment,
                @RequestParam(required = false) Double quantitystart,
                @RequestParam(required = false) Double quantityend,
                @RequestParam(required = false) Double onshelvesstart,
                @RequestParam(required = false) Double onshelvesend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ExperimentalequipmentEntity> ew = new QueryWrapper<ExperimentalequipmentEntity>();
        if(quantitystart!=null) ew.ge("quantity", quantitystart);
        if(quantityend!=null) ew.le("quantity", quantityend);
        if(onshelvesstart!=null) ew.ge("onshelves", onshelvesstart);
        if(onshelvesend!=null) ew.le("onshelves", onshelvesend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = experimentalequipmentService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, experimentalequipment), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ExperimentalequipmentEntity experimentalequipment){
       	QueryWrapper<ExperimentalequipmentEntity> ew = new QueryWrapper<ExperimentalequipmentEntity>();
      	ew.allEq(MPUtil.allEQMapPre( experimentalequipment, "experimentalequipment"));
        return R.ok().put("data", experimentalequipmentService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ExperimentalequipmentEntity experimentalequipment){
        QueryWrapper< ExperimentalequipmentEntity> ew = new QueryWrapper< ExperimentalequipmentEntity>();
 		ew.allEq(MPUtil.allEQMapPre( experimentalequipment, "experimentalequipment"));
		ExperimentalequipmentView experimentalequipmentView =  experimentalequipmentService.selectView(ew);
		return R.ok("查询实验设备成功").put("data", experimentalequipmentView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ExperimentalequipmentEntity experimentalequipment = experimentalequipmentService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(experimentalequipment,deSens);
        return R.ok().put("data", experimentalequipment);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ExperimentalequipmentEntity experimentalequipment = experimentalequipmentService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(experimentalequipment,deSens);
        return R.ok().put("data", experimentalequipment);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增实验设备")
    public R save(@RequestBody ExperimentalequipmentEntity experimentalequipment, HttpServletRequest request){
        //ValidatorUtils.validateEntity(experimentalequipment);
        experimentalequipmentService.save(experimentalequipment);
        return R.ok().put("data",experimentalequipment.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增实验设备")
    @RequestMapping("/add")
    public R add(@RequestBody ExperimentalequipmentEntity experimentalequipment, HttpServletRequest request){
        //ValidatorUtils.validateEntity(experimentalequipment);
        experimentalequipmentService.save(experimentalequipment);
        return R.ok().put("data",experimentalequipment.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改实验设备")
    public R update(@RequestBody ExperimentalequipmentEntity experimentalequipment, HttpServletRequest request){
        //ValidatorUtils.validateEntity(experimentalequipment);
        //全部更新
        experimentalequipmentService.updateById(experimentalequipment);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除实验设备")
    public R delete(@RequestBody Long[] ids){
        experimentalequipmentService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
