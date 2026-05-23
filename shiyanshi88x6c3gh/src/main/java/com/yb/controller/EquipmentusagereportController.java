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
import com.yb.entity.EquipmentusagereportEntity;
import com.yb.entity.view.EquipmentusagereportView;

import com.yb.service.EquipmentusagereportService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 设备使用报告
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
@RestController
@RequestMapping("/equipmentusagereport")
public class EquipmentusagereportController {
    @Autowired
    private EquipmentusagereportService equipmentusagereportService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,EquipmentusagereportEntity equipmentusagereport,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			equipmentusagereport.setStudentid((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<EquipmentusagereportEntity> ew = new QueryWrapper<EquipmentusagereportEntity>();


        //查询结果
		PageUtils page = equipmentusagereportService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, equipmentusagereport), params), params));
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
    public R list(@RequestParam Map<String, Object> params,EquipmentusagereportEntity equipmentusagereport,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date reportingtimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date reportingtimeend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<EquipmentusagereportEntity> ew = new QueryWrapper<EquipmentusagereportEntity>();
        if(reportingtimestart!=null) ew.ge("reportingtime", reportingtimestart);
        if(reportingtimeend!=null) ew.le("reportingtime", reportingtimeend);

        //查询结果
		PageUtils page = equipmentusagereportService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, equipmentusagereport), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( EquipmentusagereportEntity equipmentusagereport){
       	QueryWrapper<EquipmentusagereportEntity> ew = new QueryWrapper<EquipmentusagereportEntity>();
      	ew.allEq(MPUtil.allEQMapPre( equipmentusagereport, "equipmentusagereport"));
        return R.ok().put("data", equipmentusagereportService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(EquipmentusagereportEntity equipmentusagereport){
        QueryWrapper< EquipmentusagereportEntity> ew = new QueryWrapper< EquipmentusagereportEntity>();
 		ew.allEq(MPUtil.allEQMapPre( equipmentusagereport, "equipmentusagereport"));
		EquipmentusagereportView equipmentusagereportView =  equipmentusagereportService.selectView(ew);
		return R.ok("查询设备使用报告成功").put("data", equipmentusagereportView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        EquipmentusagereportEntity equipmentusagereport = equipmentusagereportService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(equipmentusagereport,deSens);
        return R.ok().put("data", equipmentusagereport);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        EquipmentusagereportEntity equipmentusagereport = equipmentusagereportService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(equipmentusagereport,deSens);
        return R.ok().put("data", equipmentusagereport);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增设备使用报告")
    public R save(@RequestBody EquipmentusagereportEntity equipmentusagereport, HttpServletRequest request){
        //ValidatorUtils.validateEntity(equipmentusagereport);
        equipmentusagereportService.save(equipmentusagereport);
        return R.ok().put("data",equipmentusagereport.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增设备使用报告")
    @RequestMapping("/add")
    public R add(@RequestBody EquipmentusagereportEntity equipmentusagereport, HttpServletRequest request){
        //ValidatorUtils.validateEntity(equipmentusagereport);
        equipmentusagereportService.save(equipmentusagereport);
        return R.ok().put("data",equipmentusagereport.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改设备使用报告")
    public R update(@RequestBody EquipmentusagereportEntity equipmentusagereport, HttpServletRequest request){
        //ValidatorUtils.validateEntity(equipmentusagereport);
        //全部更新
        equipmentusagereportService.updateById(equipmentusagereport);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除设备使用报告")
    public R delete(@RequestBody Long[] ids){
        equipmentusagereportService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
