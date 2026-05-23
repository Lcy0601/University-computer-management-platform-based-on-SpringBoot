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
 * 设备归还
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
@TableName("equipmentreturn")
@Data
public class EquipmentreturnEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public EquipmentreturnEntity() {
		
	}
	
	public EquipmentreturnEntity(T t) {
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
	 * 设备编号
	 */
	private String equipmentnumber;
	
	/**
	 * 设备名称
	 */
	private String devicename;
	
	/**
	 * 设备分类
	 */
	private String equipmentclassification;
	
	/**
	 * 院系
	 */
	private String department;
	
	/**
	 * 归还数量
	 */
	private Integer quantity;
	
	/**
	 * 封面
	 */
	private String cover;
	
	/**
	 * 型号
	 */
	private String model;
	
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
	 * 归还时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date returntime;
	
	/**
	 * 是否审核
	 */
	private String sfsh;
	
	/**
	 * 审核回复
	 */
	private String shhf;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
