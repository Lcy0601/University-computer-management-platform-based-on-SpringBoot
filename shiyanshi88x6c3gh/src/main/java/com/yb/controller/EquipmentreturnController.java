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
import com.yb.entity.EquipmentreturnEntity;
import com.yb.entity.view.EquipmentreturnView;

import com.yb.service.EquipmentreturnService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 设备归还
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
@RestController
@RequestMapping("/equipmentreturn")
public class EquipmentreturnController {
    @Autowired
    private EquipmentreturnService equipmentreturnService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,EquipmentreturnEntity equipmentreturn,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("student")) {
			equipmentreturn.setStudentid((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<EquipmentreturnEntity> ew = new QueryWrapper<EquipmentreturnEntity>();


        //查询结果
		PageUtils page = equipmentreturnService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, equipmentreturn), params), params));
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
    public R list(@RequestParam Map<String, Object> params,EquipmentreturnEntity equipmentreturn,
                @RequestParam(required = false) Double quantitystart,
                @RequestParam(required = false) Double quantityend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date returntimestart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date returntimeend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<EquipmentreturnEntity> ew = new QueryWrapper<EquipmentreturnEntity>();
        if(quantitystart!=null) ew.ge("quantity", quantitystart);
        if(quantityend!=null) ew.le("quantity", quantityend);
        if(returntimestart!=null) ew.ge("returntime", returntimestart);
        if(returntimeend!=null) ew.le("returntime", returntimeend);

        //查询结果
		PageUtils page = equipmentreturnService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, equipmentreturn), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( EquipmentreturnEntity equipmentreturn){
       	QueryWrapper<EquipmentreturnEntity> ew = new QueryWrapper<EquipmentreturnEntity>();
      	ew.allEq(MPUtil.allEQMapPre( equipmentreturn, "equipmentreturn"));
        return R.ok().put("data", equipmentreturnService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(EquipmentreturnEntity equipmentreturn){
        QueryWrapper< EquipmentreturnEntity> ew = new QueryWrapper< EquipmentreturnEntity>();
 		ew.allEq(MPUtil.allEQMapPre( equipmentreturn, "equipmentreturn"));
		EquipmentreturnView equipmentreturnView =  equipmentreturnService.selectView(ew);
		return R.ok("查询设备归还成功").put("data", equipmentreturnView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        EquipmentreturnEntity equipmentreturn = equipmentreturnService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(equipmentreturn,deSens);
        return R.ok().put("data", equipmentreturn);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        EquipmentreturnEntity equipmentreturn = equipmentreturnService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(equipmentreturn,deSens);
        return R.ok().put("data", equipmentreturn);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增设备归还")
    public R save(@RequestBody EquipmentreturnEntity equipmentreturn, HttpServletRequest request){
        //ValidatorUtils.validateEntity(equipmentreturn);
        equipmentreturnService.save(equipmentreturn);
        return R.ok().put("data",equipmentreturn.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增设备归还")
    @RequestMapping("/add")
    public R add(@RequestBody EquipmentreturnEntity equipmentreturn, HttpServletRequest request){
        //ValidatorUtils.validateEntity(equipmentreturn);
        equipmentreturnService.save(equipmentreturn);
        return R.ok().put("data",equipmentreturn.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改设备归还")
    public R update(@RequestBody EquipmentreturnEntity equipmentreturn, HttpServletRequest request){
        //ValidatorUtils.validateEntity(equipmentreturn);
        //全部更新
        equipmentreturnService.updateById(equipmentreturn);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核设备归还")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<EquipmentreturnEntity> list = new ArrayList<EquipmentreturnEntity>();
        for(Long id : ids) {
            EquipmentreturnEntity equipmentreturn = equipmentreturnService.getById(id);
            equipmentreturn.setSfsh(sfsh);
            equipmentreturn.setShhf(shhf);
            list.add(equipmentreturn);
        }
        equipmentreturnService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除设备归还")
    public R delete(@RequestBody Long[] ids){
        equipmentreturnService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
