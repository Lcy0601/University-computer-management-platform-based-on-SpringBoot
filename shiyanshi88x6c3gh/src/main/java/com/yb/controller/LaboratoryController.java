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
import com.yb.entity.LaboratoryEntity;
import com.yb.entity.view.LaboratoryView;

import com.yb.service.LaboratoryService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.StoreupService;
import com.yb.entity.StoreupEntity;

/**
 * 实验室
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
@RestController
@RequestMapping("/laboratory")
public class LaboratoryController {
    @Autowired
    private LaboratoryService laboratoryService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LaboratoryEntity laboratory,
                @RequestParam(required = false) Double reduciblenumstart,
                @RequestParam(required = false) Double reduciblenumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<LaboratoryEntity> ew = new QueryWrapper<LaboratoryEntity>();
        if(reduciblenumstart!=null) ew.ge("reduciblenum", reduciblenumstart);
        if(reduciblenumend!=null) ew.le("reduciblenum", reduciblenumend);


        //查询结果
		PageUtils page = laboratoryService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, laboratory), params), params));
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
    public R list(@RequestParam Map<String, Object> params,LaboratoryEntity laboratory,
                @RequestParam(required = false) Double reduciblenumstart,
                @RequestParam(required = false) Double reduciblenumend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double totalscorestart,
                @RequestParam(required = false) Double totalscoreend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<LaboratoryEntity> ew = new QueryWrapper<LaboratoryEntity>();
        if(reduciblenumstart!=null) ew.ge("reduciblenum", reduciblenumstart);
        if(reduciblenumend!=null) ew.le("reduciblenum", reduciblenumend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(totalscorestart!=null) ew.ge("totalscore", totalscorestart);
        if(totalscoreend!=null) ew.le("totalscore", totalscoreend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = laboratoryService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, laboratory), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LaboratoryEntity laboratory){
       	QueryWrapper<LaboratoryEntity> ew = new QueryWrapper<LaboratoryEntity>();
      	ew.allEq(MPUtil.allEQMapPre( laboratory, "laboratory"));
        return R.ok().put("data", laboratoryService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LaboratoryEntity laboratory){
        QueryWrapper< LaboratoryEntity> ew = new QueryWrapper< LaboratoryEntity>();
 		ew.allEq(MPUtil.allEQMapPre( laboratory, "laboratory"));
		LaboratoryView laboratoryView =  laboratoryService.selectView(ew);
		return R.ok("查询实验室成功").put("data", laboratoryView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LaboratoryEntity laboratory = laboratoryService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(laboratory,deSens);
        return R.ok().put("data", laboratory);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LaboratoryEntity laboratory = laboratoryService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(laboratory,deSens);
        return R.ok().put("data", laboratory);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增实验室")
    public R save(@RequestBody LaboratoryEntity laboratory, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(laboratoryService.count(new QueryWrapper<LaboratoryEntity>().eq("num", laboratory.getNum()))>0) {
            return R.error("编号已存在");
        }
        //ValidatorUtils.validateEntity(laboratory);
        laboratoryService.save(laboratory);
        return R.ok().put("data",laboratory.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增实验室")
    @RequestMapping("/add")
    public R add(@RequestBody LaboratoryEntity laboratory, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(laboratoryService.count(new QueryWrapper<LaboratoryEntity>().eq("num", laboratory.getNum()))>0) {
            return R.error("编号已存在");
        }
        //ValidatorUtils.validateEntity(laboratory);
        laboratoryService.save(laboratory);
        return R.ok().put("data",laboratory.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改实验室")
    public R update(@RequestBody LaboratoryEntity laboratory, HttpServletRequest request){
        //ValidatorUtils.validateEntity(laboratory);
        //验证字段唯一性，否则返回错误信息
        if(laboratoryService.count(new QueryWrapper<LaboratoryEntity>().ne("id", laboratory.getId()).eq("num", laboratory.getNum()))>0) {
            return R.error("编号已存在");
        }
        //全部更新
        laboratoryService.updateById(laboratory);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除实验室")
    public R delete(@RequestBody Long[] ids){
        laboratoryService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
