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
import com.yb.service.TokenService;
import com.yb.entity.TokenEntity;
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
import com.yb.entity.TeacherEntity;
import com.yb.entity.view.TeacherView;

import com.yb.service.TeacherService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 教师
 * 后端接口
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
@RestController
@RequestMapping("/teacher")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;







	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        TeacherEntity u = teacherService.getOne(new QueryWrapper<TeacherEntity>().eq("teacheraccount", username));
        if(u==null || !u.getPassword().equals(password)) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
        // 获取登录token
		String token = tokenService.generateToken(u.getId(), username,"teacher",  "管理员" );
        //返回token
		return R.ok().put("token", token);
	}



	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody TeacherEntity teacher){
    	//ValidatorUtils.validateEntity(teacher);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	TeacherEntity u = teacherService.getOne(new QueryWrapper<TeacherEntity>().eq("teacheraccount", teacher.getTeacheraccount()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        //判断是否存在相同教师账号，否则返回错误信息
        if(teacherService.count(new QueryWrapper<TeacherEntity>().eq("teacheraccount", teacher.getTeacheraccount()))>0) {
            return R.error("教师账号已存在");
        }
		Long uId = new Date().getTime();
		teacher.setId(uId);
        //保存用户
        teacherService.save(teacher);
        return R.ok();
    }



	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}

	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        TeacherEntity u = teacherService.getById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        TeacherEntity u = teacherService.getOne(new QueryWrapper<TeacherEntity>().eq("teacheraccount", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456
        u.setPassword("123456");
        teacherService.updateById(u);
        return R.ok("密码已重置为：123456");
    }

    /**
     * 获取账号列表
     */
    @RequestMapping("/accountList")
    public R getAccountList(@RequestParam Map<String, Object> params,TeacherEntity teacher){
        QueryWrapper<TeacherEntity> ew = new QueryWrapper<TeacherEntity>();
        QueryWrapper<TeacherEntity> wrapper =MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, teacher), params), params);
        List<Map> list = teacherService.list(wrapper).stream().map(v -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", v.getId());
            map.put("account", v.getTeacheraccount());
            return map;
        }).collect(Collectors.toList());
        return R.ok().put("data", list);
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,TeacherEntity teacher,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<TeacherEntity> ew = new QueryWrapper<TeacherEntity>();


        //查询结果
		PageUtils page = teacherService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, teacher), params), params));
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
    public R list(@RequestParam Map<String, Object> params,TeacherEntity teacher,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<TeacherEntity> ew = new QueryWrapper<TeacherEntity>();

        //查询结果
		PageUtils page = teacherService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, teacher), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( TeacherEntity teacher){
       	QueryWrapper<TeacherEntity> ew = new QueryWrapper<TeacherEntity>();
      	ew.allEq(MPUtil.allEQMapPre( teacher, "teacher"));
        return R.ok().put("data", teacherService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(TeacherEntity teacher){
        QueryWrapper< TeacherEntity> ew = new QueryWrapper< TeacherEntity>();
 		ew.allEq(MPUtil.allEQMapPre( teacher, "teacher"));
		TeacherView teacherView =  teacherService.selectView(ew);
		return R.ok("查询教师成功").put("data", teacherView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        TeacherEntity teacher = teacherService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(teacher,deSens);
        return R.ok().put("data", teacher);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        TeacherEntity teacher = teacherService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(teacher,deSens);
        return R.ok().put("data", teacher);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增教师")
    public R save(@RequestBody TeacherEntity teacher, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(teacherService.count(new QueryWrapper<TeacherEntity>().eq("teacheraccount", teacher.getTeacheraccount()))>0) {
            return R.error("教师账号已存在");
        }
        //ValidatorUtils.validateEntity(teacher);
        //验证账号唯一性，否则返回错误信息
        TeacherEntity u = teacherService.getOne(new QueryWrapper<TeacherEntity>().eq("teacheraccount", teacher.getTeacheraccount()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	teacher.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		teacher.setId(new Date().getTime());
        teacherService.save(teacher);
        return R.ok().put("data",teacher.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增教师")
    @RequestMapping("/add")
    public R add(@RequestBody TeacherEntity teacher, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(teacherService.count(new QueryWrapper<TeacherEntity>().eq("teacheraccount", teacher.getTeacheraccount()))>0) {
            return R.error("教师账号已存在");
        }
        //ValidatorUtils.validateEntity(teacher);
        //验证账号唯一性，否则返回错误信息
        TeacherEntity u = teacherService.getOne(new QueryWrapper<TeacherEntity>().eq("teacheraccount", teacher.getTeacheraccount()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	teacher.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		teacher.setId(new Date().getTime());
        teacherService.save(teacher);
        return R.ok().put("data",teacher.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改教师")
    public R update(@RequestBody TeacherEntity teacher, HttpServletRequest request){
        //ValidatorUtils.validateEntity(teacher);
        //验证字段唯一性，否则返回错误信息
        if(teacherService.count(new QueryWrapper<TeacherEntity>().ne("id", teacher.getId()).eq("teacheraccount", teacher.getTeacheraccount()))>0) {
            return R.error("教师账号已存在");
        }
        //全部更新
        teacherService.updateById(teacher);
        if(null!=teacher.getTeacheraccount())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(teacher.getTeacheraccount());
            tokenService.update(tokenEntity, new UpdateWrapper<TokenEntity>().eq("userid", teacher.getId()));
        }
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除教师")
    public R delete(@RequestBody Long[] ids){
        teacherService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
