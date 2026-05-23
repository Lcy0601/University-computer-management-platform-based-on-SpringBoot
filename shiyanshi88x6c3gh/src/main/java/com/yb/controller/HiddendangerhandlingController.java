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
import com.yb.entity.HiddendangerhandlingEntity;
import com.yb.entity.view.HiddendangerhandlingView;

import com.yb.service.HiddendangerhandlingService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 隐患处理
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
@RestController
@RequestMapping("/hiddendangerhandling")
public class HiddendangerhandlingController {
    @Autowired
    private HiddendangerhandlingService hiddendangerhandlingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HiddendangerhandlingEntity hiddendangerhandling,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			hiddendangerhandling.setStudentid((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<HiddendangerhandlingEntity> ew = new QueryWrapper<HiddendangerhandlingEntity>();


        //查询结果
		PageUtils page = hiddendangerhandlingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, hiddendangerhandling), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HiddendangerhandlingEntity hiddendangerhandling,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date appointmentdatestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date appointmentdateend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date reportingtimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date reportingtimeend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date processingtimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date processingtimeend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<HiddendangerhandlingEntity> ew = new QueryWrapper<HiddendangerhandlingEntity>();
        if(appointmentdatestart!=null) ew.ge("appointmentdate", appointmentdatestart);
        if(appointmentdateend!=null) ew.le("appointmentdate", appointmentdateend);
        if(reportingtimestart!=null) ew.ge("reportingtime", reportingtimestart);
        if(reportingtimeend!=null) ew.le("reportingtime", reportingtimeend);
        if(processingtimestart!=null) ew.ge("processingtime", processingtimestart);
        if(processingtimeend!=null) ew.le("processingtime", processingtimeend);

        //查询结果
		PageUtils page = hiddendangerhandlingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, hiddendangerhandling), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HiddendangerhandlingEntity hiddendangerhandling){
       	QueryWrapper<HiddendangerhandlingEntity> ew = new QueryWrapper<HiddendangerhandlingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( hiddendangerhandling, "hiddendangerhandling"));
        return R.ok().put("data", hiddendangerhandlingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HiddendangerhandlingEntity hiddendangerhandling){
        QueryWrapper< HiddendangerhandlingEntity> ew = new QueryWrapper< HiddendangerhandlingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( hiddendangerhandling, "hiddendangerhandling"));
		HiddendangerhandlingView hiddendangerhandlingView =  hiddendangerhandlingService.selectView(ew);
		return R.ok("查询隐患处理成功").put("data", hiddendangerhandlingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HiddendangerhandlingEntity hiddendangerhandling = hiddendangerhandlingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(hiddendangerhandling,deSens);
        return R.ok().put("data", hiddendangerhandling);
    }

    /**
     * 前台详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HiddendangerhandlingEntity hiddendangerhandling = hiddendangerhandlingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(hiddendangerhandling,deSens);
        return R.ok().put("data", hiddendangerhandling);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增隐患处理")
    public R save(@RequestBody HiddendangerhandlingEntity hiddendangerhandling, HttpServletRequest request){
        //ValidatorUtils.validateEntity(hiddendangerhandling);
        hiddendangerhandlingService.save(hiddendangerhandling);
        return R.ok().put("data",hiddendangerhandling.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增隐患处理")
    @RequestMapping("/add")
    public R add(@RequestBody HiddendangerhandlingEntity hiddendangerhandling, HttpServletRequest request){
        //ValidatorUtils.validateEntity(hiddendangerhandling);
        hiddendangerhandlingService.save(hiddendangerhandling);
        return R.ok().put("data",hiddendangerhandling.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改隐患处理")
    public R update(@RequestBody HiddendangerhandlingEntity hiddendangerhandling, HttpServletRequest request){
        //ValidatorUtils.validateEntity(hiddendangerhandling);
        //全部更新
        hiddendangerhandlingService.updateById(hiddendangerhandling);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除隐患处理")
    public R delete(@RequestBody Long[] ids){
        hiddendangerhandlingService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否



    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,HiddendangerhandlingEntity hiddendangerhandling, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("student")) {
            hiddendangerhandling.setStudentid((String)request.getSession().getAttribute("username"));
        }
        QueryWrapper<HiddendangerhandlingEntity> ew = new QueryWrapper<HiddendangerhandlingEntity>();
        long count = hiddendangerhandlingService.count(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, hiddendangerhandling), params), params));
        return R.ok().put("data", count);
    }

}
