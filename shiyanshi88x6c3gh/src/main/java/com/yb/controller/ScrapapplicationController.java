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
import com.yb.entity.ScrapapplicationEntity;
import com.yb.entity.view.ScrapapplicationView;

import com.yb.service.ScrapapplicationService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 报废申请
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
@RestController
@RequestMapping("/scrapapplication")
public class ScrapapplicationController {
    @Autowired
    private ScrapapplicationService scrapapplicationService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ScrapapplicationEntity scrapapplication,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("teacher")) {
			scrapapplication.setTeacheraccount((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("student")) {
			scrapapplication.setStudentid((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ScrapapplicationEntity> ew = new QueryWrapper<ScrapapplicationEntity>();


        //查询结果
		PageUtils page = scrapapplicationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, scrapapplication), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ScrapapplicationEntity scrapapplication,
                @RequestParam(required = false) Double quantitystart,
                @RequestParam(required = false) Double quantityend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date scraptimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date scraptimeend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ScrapapplicationEntity> ew = new QueryWrapper<ScrapapplicationEntity>();
        if(quantitystart!=null) ew.ge("quantity", quantitystart);
        if(quantityend!=null) ew.le("quantity", quantityend);
        if(scraptimestart!=null) ew.ge("scraptime", scraptimestart);
        if(scraptimeend!=null) ew.le("scraptime", scraptimeend);

        //查询结果
		PageUtils page = scrapapplicationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, scrapapplication), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ScrapapplicationEntity scrapapplication){
       	QueryWrapper<ScrapapplicationEntity> ew = new QueryWrapper<ScrapapplicationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( scrapapplication, "scrapapplication"));
        return R.ok().put("data", scrapapplicationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ScrapapplicationEntity scrapapplication){
        QueryWrapper< ScrapapplicationEntity> ew = new QueryWrapper< ScrapapplicationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( scrapapplication, "scrapapplication"));
		ScrapapplicationView scrapapplicationView =  scrapapplicationService.selectView(ew);
		return R.ok("查询报废申请成功").put("data", scrapapplicationView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ScrapapplicationEntity scrapapplication = scrapapplicationService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(scrapapplication,deSens);
        return R.ok().put("data", scrapapplication);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ScrapapplicationEntity scrapapplication = scrapapplicationService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(scrapapplication,deSens);
        return R.ok().put("data", scrapapplication);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增报废申请")
    public R save(@RequestBody ScrapapplicationEntity scrapapplication, HttpServletRequest request){
        //ValidatorUtils.validateEntity(scrapapplication);
        scrapapplicationService.save(scrapapplication);
        return R.ok().put("data",scrapapplication.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增报废申请")
    @RequestMapping("/add")
    public R add(@RequestBody ScrapapplicationEntity scrapapplication, HttpServletRequest request){
        //ValidatorUtils.validateEntity(scrapapplication);
        scrapapplicationService.save(scrapapplication);
        return R.ok().put("data",scrapapplication.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改报废申请")
    public R update(@RequestBody ScrapapplicationEntity scrapapplication, HttpServletRequest request){
        //ValidatorUtils.validateEntity(scrapapplication);
        //全部更新
        scrapapplicationService.updateById(scrapapplication);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核报废申请")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ScrapapplicationEntity> list = new ArrayList<ScrapapplicationEntity>();
        for(Long id : ids) {
            ScrapapplicationEntity scrapapplication = scrapapplicationService.getById(id);
            scrapapplication.setSfsh(sfsh);
            scrapapplication.setShhf(shhf);
            list.add(scrapapplication);
        }
        scrapapplicationService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除报废申请")
    public R delete(@RequestBody Long[] ids){
        scrapapplicationService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否



    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,ScrapapplicationEntity scrapapplication, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("teacher")) {
            scrapapplication.setTeacheraccount((String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("student")) {
            scrapapplication.setStudentid((String)request.getSession().getAttribute("username"));
        }
        QueryWrapper<ScrapapplicationEntity> ew = new QueryWrapper<ScrapapplicationEntity>();
        long count = scrapapplicationService.count(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, scrapapplication), params), params));
        return R.ok().put("data", count);
    }

}
