package com.yb.entity.model;

import com.yb.entity.LaboratoryEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 实验室
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public class LaboratoryModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
				
	
	/**
	 * 设置：实验室名称
	 */
	 
	public void setLaboratoryname(String laboratoryname) {
		this.laboratoryname = laboratoryname;
	}
	
	/**
	 * 获取：实验室名称
	 */
	public String getLaboratoryname() {
		return laboratoryname;
	}
				
	
	/**
	 * 设置：实验室类型
	 */
	 
	public void setLaboratorytype(String laboratorytype) {
		this.laboratorytype = laboratorytype;
	}
	
	/**
	 * 获取：实验室类型
	 */
	public String getLaboratorytype() {
		return laboratorytype;
	}
				
	
	/**
	 * 设置：图片
	 */
	 
	public void setPicture(String picture) {
		this.picture = picture;
	}
	
	/**
	 * 获取：图片
	 */
	public String getPicture() {
		return picture;
	}
				
	
	/**
	 * 设置：实验室位置
	 */
	 
	public void setLaboratorylocation(String laboratorylocation) {
		this.laboratorylocation = laboratorylocation;
	}
	
	/**
	 * 获取：实验室位置
	 */
	public String getLaboratorylocation() {
		return laboratorylocation;
	}
				
	
	/**
	 * 设置：仪器配置
	 */
	 
	public void setInstrumentconfiguration(String instrumentconfiguration) {
		this.instrumentconfiguration = instrumentconfiguration;
	}
	
	/**
	 * 获取：仪器配置
	 */
	public String getInstrumentconfiguration() {
		return instrumentconfiguration;
	}
				
	
	/**
	 * 设置：容量
	 */
	 
	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}
	
	/**
	 * 获取：容量
	 */
	public String getCapacity() {
		return capacity;
	}
				
	
	/**
	 * 设置：可预约次数
	 */
	 
	public void setReduciblenum(Integer reduciblenum) {
		this.reduciblenum = reduciblenum;
	}
	
	/**
	 * 获取：可预约次数
	 */
	public Integer getReduciblenum() {
		return reduciblenum;
	}
				
	
	/**
	 * 设置：开放时间
	 */
	 
	public void setOpeninghours(String openinghours) {
		this.openinghours = openinghours;
	}
	
	/**
	 * 获取：开放时间
	 */
	public String getOpeninghours() {
		return openinghours;
	}
				
	
	/**
	 * 设置：预约规则
	 */
	 
	public void setAppointmentrules(String appointmentrules) {
		this.appointmentrules = appointmentrules;
	}
	
	/**
	 * 获取：预约规则
	 */
	public String getAppointmentrules() {
		return appointmentrules;
	}
				
	
	/**
	 * 设置：环境介绍
	 */
	 
	public void setEnvironmentintroduction(String environmentintroduction) {
		this.environmentintroduction = environmentintroduction;
	}
	
	/**
	 * 获取：环境介绍
	 */
	public String getEnvironmentintroduction() {
		return environmentintroduction;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：评分
	 */
	 
	public void setTotalscore(Double totalscore) {
		this.totalscore = totalscore;
	}
	
	/**
	 * 获取：评分
	 */
	public Double getTotalscore() {
		return totalscore;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
