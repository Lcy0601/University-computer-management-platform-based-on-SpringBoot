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
 * 实验室
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
@TableName("laboratory")
@Data
public class LaboratoryEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public LaboratoryEntity() {
		
	}
	
	public LaboratoryEntity(T t) {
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
	 * 图片
	 */
	private String picture;
	
	/**
	 * 实验室位置
	 */
	private String laboratorylocation;
	
	/**
	 * 仪器配置
	 */
	private String instrumentconfiguration;
	
	/**
	 * 容量
	 */
	private String capacity;
	
	/**
	 * 可预约次数
	 */
	private Integer reduciblenum;
	
	/**
	 * 开放时间
	 */
	private String openinghours;
	
	/**
	 * 预约规则
	 */
	private String appointmentrules;
	
	/**
	 * 环境介绍
	 */
	private String environmentintroduction;
	
	/**
	 * 评论数
	 */
	private Integer discussnum;
	
	/**
	 * 评分
	 */
	private Double totalscore;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
