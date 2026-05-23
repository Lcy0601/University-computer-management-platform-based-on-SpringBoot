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
import com.yb.entity.ExperimentalguideEntity;
import com.yb.entity.view.ExperimentalguideView;

import com.yb.service.ExperimentalguideService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.StoreupService;
import com.yb.entity.StoreupEntity;

/**
 * 实验指导
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
@RestController
@RequestMapping("/experimentalguide")
public class ExperimentalguideController {
    @Autowired
    private ExperimentalguideService experimentalguideService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ExperimentalguideEntity experimentalguide,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("teacher")) {
			experimentalguide.setTeacheraccount((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ExperimentalguideEntity> ew = new QueryWrapper<ExperimentalguideEntity>();


        //查询结果
		PageUtils page = experimentalguideService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, experimentalguide), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ExperimentalguideEntity experimentalguide,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double clicknumstart,
                @RequestParam(required = false) Double clicknumend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ExperimentalguideEntity> ew = new QueryWrapper<ExperimentalguideEntity>();
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(clicknumstart!=null) ew.ge("clicknum", clicknumstart);
        if(clicknumend!=null) ew.le("clicknum", clicknumend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = experimentalguideService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, experimentalguide), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ExperimentalguideEntity experimentalguide){
       	QueryWrapper<ExperimentalguideEntity> ew = new QueryWrapper<ExperimentalguideEntity>();
      	ew.allEq(MPUtil.allEQMapPre( experimentalguide, "experimentalguide"));
        return R.ok().put("data", experimentalguideService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ExperimentalguideEntity experimentalguide){
        QueryWrapper< ExperimentalguideEntity> ew = new QueryWrapper< ExperimentalguideEntity>();
 		ew.allEq(MPUtil.allEQMapPre( experimentalguide, "experimentalguide"));
		ExperimentalguideView experimentalguideView =  experimentalguideService.selectView(ew);
		return R.ok("查询实验指导成功").put("data", experimentalguideView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ExperimentalguideEntity experimentalguide = experimentalguideService.getById(id);
        if(null==experimentalguide.getClicknum()){
            experimentalguide.setClicknum(0);
        }
		experimentalguide.setClicknum(experimentalguide.getClicknum()+1);
		experimentalguideService.updateById(experimentalguide);
        experimentalguide = experimentalguideService.selectView(new QueryWrapper<ExperimentalguideEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(experimentalguide,deSens);
        return R.ok().put("data", experimentalguide);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ExperimentalguideEntity experimentalguide = experimentalguideService.getById(id);
        if(null==experimentalguide.getClicknum()){
            experimentalguide.setClicknum(0);
        }
		experimentalguide.setClicknum(experimentalguide.getClicknum()+1);
		experimentalguideService.updateById(experimentalguide);
        experimentalguide = experimentalguideService.selectView(new QueryWrapper<ExperimentalguideEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(experimentalguide,deSens);
        return R.ok().put("data", experimentalguide);
    }



    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        ExperimentalguideEntity experimentalguide = experimentalguideService.getById(id);
        if(type.equals("1")) {
        	experimentalguide.setThumbsupnum(experimentalguide.getThumbsupnum()+1);
        } else {
        	experimentalguide.setCrazilynum(experimentalguide.getCrazilynum()+1);
        }
        experimentalguideService.updateById(experimentalguide);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增实验指导")
    public R save(@RequestBody ExperimentalguideEntity experimentalguide, HttpServletRequest request){
        //ValidatorUtils.validateEntity(experimentalguide);
        experimentalguideService.save(experimentalguide);
        return R.ok().put("data",experimentalguide.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增实验指导")
    @RequestMapping("/add")
    public R add(@RequestBody ExperimentalguideEntity experimentalguide, HttpServletRequest request){
        //ValidatorUtils.validateEntity(experimentalguide);
        experimentalguideService.save(experimentalguide);
        return R.ok().put("data",experimentalguide.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改实验指导")
    public R update(@RequestBody ExperimentalguideEntity experimentalguide, HttpServletRequest request){
        //ValidatorUtils.validateEntity(experimentalguide);
        //全部更新
        experimentalguideService.updateById(experimentalguide);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除实验指导")
    public R delete(@RequestBody Long[] ids){
        experimentalguideService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
