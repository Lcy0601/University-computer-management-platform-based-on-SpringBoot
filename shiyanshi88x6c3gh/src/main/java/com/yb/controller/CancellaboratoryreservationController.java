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
import com.yb.entity.CancellaboratoryreservationEntity;
import com.yb.entity.view.CancellaboratoryreservationView;

import com.yb.service.CancellaboratoryreservationService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 取消实验室预约
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
@RestController
@RequestMapping("/cancellaboratoryreservation")
public class CancellaboratoryreservationController {
    @Autowired
    private CancellaboratoryreservationService cancellaboratoryreservationService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CancellaboratoryreservationEntity cancellaboratoryreservation,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			cancellaboratoryreservation.setStudentid((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<CancellaboratoryreservationEntity> ew = new QueryWrapper<CancellaboratoryreservationEntity>();


        //查询结果
		PageUtils page = cancellaboratoryreservationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cancellaboratoryreservation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CancellaboratoryreservationEntity cancellaboratoryreservation,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date appointmentdatestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date appointmentdateend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date canceltimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date canceltimeend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<CancellaboratoryreservationEntity> ew = new QueryWrapper<CancellaboratoryreservationEntity>();
        if(appointmentdatestart!=null) ew.ge("appointmentdate", appointmentdatestart);
        if(appointmentdateend!=null) ew.le("appointmentdate", appointmentdateend);
        if(canceltimestart!=null) ew.ge("canceltime", canceltimestart);
        if(canceltimeend!=null) ew.le("canceltime", canceltimeend);

        //查询结果
		PageUtils page = cancellaboratoryreservationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cancellaboratoryreservation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CancellaboratoryreservationEntity cancellaboratoryreservation){
       	QueryWrapper<CancellaboratoryreservationEntity> ew = new QueryWrapper<CancellaboratoryreservationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cancellaboratoryreservation, "cancellaboratoryreservation"));
        return R.ok().put("data", cancellaboratoryreservationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CancellaboratoryreservationEntity cancellaboratoryreservation){
        QueryWrapper< CancellaboratoryreservationEntity> ew = new QueryWrapper< CancellaboratoryreservationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cancellaboratoryreservation, "cancellaboratoryreservation"));
		CancellaboratoryreservationView cancellaboratoryreservationView =  cancellaboratoryreservationService.selectView(ew);
		return R.ok("查询取消实验室预约成功").put("data", cancellaboratoryreservationView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CancellaboratoryreservationEntity cancellaboratoryreservation = cancellaboratoryreservationService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(cancellaboratoryreservation,deSens);
        return R.ok().put("data", cancellaboratoryreservation);
    }

    /**
     * 前台详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CancellaboratoryreservationEntity cancellaboratoryreservation = cancellaboratoryreservationService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(cancellaboratoryreservation,deSens);
        return R.ok().put("data", cancellaboratoryreservation);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增取消实验室预约")
    public R save(@RequestBody CancellaboratoryreservationEntity cancellaboratoryreservation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cancellaboratoryreservation);
        cancellaboratoryreservationService.save(cancellaboratoryreservation);
        return R.ok().put("data",cancellaboratoryreservation.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增取消实验室预约")
    @RequestMapping("/add")
    public R add(@RequestBody CancellaboratoryreservationEntity cancellaboratoryreservation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cancellaboratoryreservation);
        cancellaboratoryreservationService.save(cancellaboratoryreservation);
        return R.ok().put("data",cancellaboratoryreservation.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改取消实验室预约")
    public R update(@RequestBody CancellaboratoryreservationEntity cancellaboratoryreservation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cancellaboratoryreservation);
        //全部更新
        cancellaboratoryreservationService.updateById(cancellaboratoryreservation);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核取消实验室预约")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<CancellaboratoryreservationEntity> list = new ArrayList<CancellaboratoryreservationEntity>();
        for(Long id : ids) {
            CancellaboratoryreservationEntity cancellaboratoryreservation = cancellaboratoryreservationService.getById(id);
            cancellaboratoryreservation.setSfsh(sfsh);
            cancellaboratoryreservation.setShhf(shhf);
            list.add(cancellaboratoryreservation);
        }
        cancellaboratoryreservationService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除取消实验室预约")
    public R delete(@RequestBody Long[] ids){
        cancellaboratoryreservationService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
