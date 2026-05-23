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
import com.yb.entity.CanceldevicereservationEntity;
import com.yb.entity.view.CanceldevicereservationView;

import com.yb.service.CanceldevicereservationService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 取消设备预约
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
@RestController
@RequestMapping("/canceldevicereservation")
public class CanceldevicereservationController {
    @Autowired
    private CanceldevicereservationService canceldevicereservationService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CanceldevicereservationEntity canceldevicereservation,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			canceldevicereservation.setStudentid((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<CanceldevicereservationEntity> ew = new QueryWrapper<CanceldevicereservationEntity>();


        //查询结果
		PageUtils page = canceldevicereservationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, canceldevicereservation), params), params));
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
    public R list(@RequestParam Map<String, Object> params,CanceldevicereservationEntity canceldevicereservation,
                @RequestParam(required = false) Double quantitystart,
                @RequestParam(required = false) Double quantityend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date borrowtimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date borrowtimeend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<CanceldevicereservationEntity> ew = new QueryWrapper<CanceldevicereservationEntity>();
        if(quantitystart!=null) ew.ge("quantity", quantitystart);
        if(quantityend!=null) ew.le("quantity", quantityend);
        if(borrowtimestart!=null) ew.ge("borrowtime", borrowtimestart);
        if(borrowtimeend!=null) ew.le("borrowtime", borrowtimeend);

        //查询结果
		PageUtils page = canceldevicereservationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, canceldevicereservation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CanceldevicereservationEntity canceldevicereservation){
       	QueryWrapper<CanceldevicereservationEntity> ew = new QueryWrapper<CanceldevicereservationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( canceldevicereservation, "canceldevicereservation"));
        return R.ok().put("data", canceldevicereservationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CanceldevicereservationEntity canceldevicereservation){
        QueryWrapper< CanceldevicereservationEntity> ew = new QueryWrapper< CanceldevicereservationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( canceldevicereservation, "canceldevicereservation"));
		CanceldevicereservationView canceldevicereservationView =  canceldevicereservationService.selectView(ew);
		return R.ok("查询取消设备预约成功").put("data", canceldevicereservationView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CanceldevicereservationEntity canceldevicereservation = canceldevicereservationService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(canceldevicereservation,deSens);
        return R.ok().put("data", canceldevicereservation);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CanceldevicereservationEntity canceldevicereservation = canceldevicereservationService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(canceldevicereservation,deSens);
        return R.ok().put("data", canceldevicereservation);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增取消设备预约")
    public R save(@RequestBody CanceldevicereservationEntity canceldevicereservation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(canceldevicereservation);
        canceldevicereservationService.save(canceldevicereservation);
        return R.ok().put("data",canceldevicereservation.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增取消设备预约")
    @RequestMapping("/add")
    public R add(@RequestBody CanceldevicereservationEntity canceldevicereservation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(canceldevicereservation);
        canceldevicereservationService.save(canceldevicereservation);
        return R.ok().put("data",canceldevicereservation.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改取消设备预约")
    public R update(@RequestBody CanceldevicereservationEntity canceldevicereservation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(canceldevicereservation);
        //全部更新
        canceldevicereservationService.updateById(canceldevicereservation);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核取消设备预约")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<CanceldevicereservationEntity> list = new ArrayList<CanceldevicereservationEntity>();
        for(Long id : ids) {
            CanceldevicereservationEntity canceldevicereservation = canceldevicereservationService.getById(id);
            canceldevicereservation.setSfsh(sfsh);
            canceldevicereservation.setShhf(shhf);
            list.add(canceldevicereservation);
        }
        canceldevicereservationService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除取消设备预约")
    public R delete(@RequestBody Long[] ids){
        canceldevicereservationService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
