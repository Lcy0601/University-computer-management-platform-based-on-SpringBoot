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
 * 隐患处理
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
@TableName("hiddendangerhandling")
@Data
public class HiddendangerhandlingEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public HiddendangerhandlingEntity() {
		
	}
	
	public HiddendangerhandlingEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 预约编号
	 */
	private String reservationnumber;
	
	/**
	 * 编号
	 */
	private String num;
	
	/**
	 * 实验室名称
	 */
	private String laboratoryname;
	
	/**
	 * 实验室类型
	 */
	private String laboratorytype;
	
	/**
	 * 院系
	 */
	private String department;
	
	/**
	 * 实验室位置
	 */
	private String laboratorylocation;
	
	/**
	 * 学生学号
	 */
	private String studentid;
	
	/**
	 * 学生姓名
	 */
	private String studentname;
	
	/**
	 * 手机号
	 */
	private String mobilephonenumber;
	
	/**
	 * 用途
	 */
	private String purpose;
	
	/**
	 * 预约日期
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
	private Date appointmentdate;
	
	/**
	 * 时间段
	 */
	private String timeperiod;
	
	/**
	 * 上报时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date reportingtime;
	
	/**
	 * 安全隐患
	 */
	private String potentialsafetyhazard;
	
	/**
	 * 实拍照片
	 */
	private String reallifephoto;
	
	/**
	 * 处理时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date processingtime;
	
	/**
	 * 隐患处理
	 */
	private String hiddendangerhandling;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
