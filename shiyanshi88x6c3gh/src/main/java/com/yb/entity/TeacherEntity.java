package com.yb.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;


/**
 * 教师
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
@TableName("teacher")
@Data
public class TeacherEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public TeacherEntity() {
		
	}
	
	public TeacherEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId
	private Long id;
	/**
	 * 教师账号
	 */
	private String teacheraccount;
	
	/**
	 * 教师姓名
	 */
	private String teachersname;
	
	/**
	 * 密码
	 */
	private String password;
	
	/**
	 * 性别
	 */
	private String gender;
	
	/**
	 * 联系电话
	 */
	private String contactnumber;
	
	/**
	 * 头像
	 */
	private String headportrait;
	
	/**
	 * 院系
	 */
	private String department;
	
	/**
	 * 专业方向
	 */
	private String specialization;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
