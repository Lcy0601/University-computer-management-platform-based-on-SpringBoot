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
import com.yb.entity.InspectionrecordEntity;
import com.yb.entity.view.InspectionrecordView;

import com.yb.service.InspectionrecordService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 巡查记录
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
@RestController
@RequestMapping("/inspectionrecord")
public class InspectionrecordController {
    @Autowired
    private InspectionrecordService inspectionrecordService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,InspectionrecordEntity inspectionrecord,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<InspectionrecordEntity> ew = new QueryWrapper<InspectionrecordEntity>();


        //查询结果
		PageUtils page = inspectionrecordService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, inspectionrecord), params), params));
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
    public R list(@RequestParam Map<String, Object> params,InspectionrecordEntity inspectionrecord,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date inspectiontimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date inspectiontimeend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<InspectionrecordEntity> ew = new QueryWrapper<InspectionrecordEntity>();
        if(inspectiontimestart!=null) ew.ge("inspectiontime", inspectiontimestart);
        if(inspectiontimeend!=null) ew.le("inspectiontime", inspectiontimeend);

        //查询结果
		PageUtils page = inspectionrecordService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, inspectionrecord), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( InspectionrecordEntity inspectionrecord){
       	QueryWrapper<InspectionrecordEntity> ew = new QueryWrapper<InspectionrecordEntity>();
      	ew.allEq(MPUtil.allEQMapPre( inspectionrecord, "inspectionrecord"));
        return R.ok().put("data", inspectionrecordService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(InspectionrecordEntity inspectionrecord){
        QueryWrapper< InspectionrecordEntity> ew = new QueryWrapper< InspectionrecordEntity>();
 		ew.allEq(MPUtil.allEQMapPre( inspectionrecord, "inspectionrecord"));
		InspectionrecordView inspectionrecordView =  inspectionrecordService.selectView(ew);
		return R.ok("查询巡查记录成功").put("data", inspectionrecordView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        InspectionrecordEntity inspectionrecord = inspectionrecordService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(inspectionrecord,deSens);
        return R.ok().put("data", inspectionrecord);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        InspectionrecordEntity inspectionrecord = inspectionrecordService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(inspectionrecord,deSens);
        return R.ok().put("data", inspectionrecord);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增巡查记录")
    public R save(@RequestBody InspectionrecordEntity inspectionrecord, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(inspectionrecordService.count(new QueryWrapper<InspectionrecordEntity>().eq("num", inspectionrecord.getNum()))>0) {
            return R.error("编号已存在");
        }
        //ValidatorUtils.validateEntity(inspectionrecord);
        inspectionrecordService.save(inspectionrecord);
        return R.ok().put("data",inspectionrecord.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增巡查记录")
    @RequestMapping("/add")
    public R add(@RequestBody InspectionrecordEntity inspectionrecord, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(inspectionrecordService.count(new QueryWrapper<InspectionrecordEntity>().eq("num", inspectionrecord.getNum()))>0) {
            return R.error("编号已存在");
        }
        //ValidatorUtils.validateEntity(inspectionrecord);
        inspectionrecordService.save(inspectionrecord);
        return R.ok().put("data",inspectionrecord.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改巡查记录")
    public R update(@RequestBody InspectionrecordEntity inspectionrecord, HttpServletRequest request){
        //ValidatorUtils.validateEntity(inspectionrecord);
        //验证字段唯一性，否则返回错误信息
        if(inspectionrecordService.count(new QueryWrapper<InspectionrecordEntity>().ne("id", inspectionrecord.getId()).eq("num", inspectionrecord.getNum()))>0) {
            return R.error("编号已存在");
        }
        //全部更新
        inspectionrecordService.updateById(inspectionrecord);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除巡查记录")
    public R delete(@RequestBody Long[] ids){
        inspectionrecordService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否



    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,InspectionrecordEntity inspectionrecord, HttpServletRequest request){
        QueryWrapper<InspectionrecordEntity> ew = new QueryWrapper<InspectionrecordEntity>();
        long count = inspectionrecordService.count(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, inspectionrecord), params), params));
        return R.ok().put("data", count);
    }

}
