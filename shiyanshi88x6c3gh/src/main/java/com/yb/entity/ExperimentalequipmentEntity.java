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
 * 实验设备
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
@TableName("experimentalequipment")
@Data
public class ExperimentalequipmentEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ExperimentalequipmentEntity() {
		
	}
	
	public ExperimentalequipmentEntity(T t) {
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
	 * 数量
	 */
	private Integer quantity;
	
	/**
	 * 封面
	 */
	private String cover;
	
	/**
	 * 存放地点
	 */
	private String storagelocation;
	
	/**
	 * 型号
	 */
	private String model;
	
	/**
	 * 适合实验
	 */
	private String suitableforexperimentation;
	
	/**
	 * 使用说明
	 */
	private String instructionsforuse;
	
	/**
	 * 简介
	 */
	private String introduction;
	
	/**
	 * 上下架
	 */
	private Integer onshelves;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
