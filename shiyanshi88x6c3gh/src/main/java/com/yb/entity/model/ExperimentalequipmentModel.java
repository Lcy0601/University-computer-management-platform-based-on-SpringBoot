package com.yb.entity.model;

import com.yb.entity.ExperimentalequipmentEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 实验设备
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public class ExperimentalequipmentModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
				
	
	/**
	 * 设置：设备名称
	 */
	 
	public void setDevicename(String devicename) {
		this.devicename = devicename;
	}
	
	/**
	 * 获取：设备名称
	 */
	public String getDevicename() {
		return devicename;
	}
				
	
	/**
	 * 设置：设备分类
	 */
	 
	public void setEquipmentclassification(String equipmentclassification) {
		this.equipmentclassification = equipmentclassification;
	}
	
	/**
	 * 获取：设备分类
	 */
	public String getEquipmentclassification() {
		return equipmentclassification;
	}
				
	
	/**
	 * 设置：数量
	 */
	 
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
	/**
	 * 获取：数量
	 */
	public Integer getQuantity() {
		return quantity;
	}
				
	
	/**
	 * 设置：封面
	 */
	 
	public void setCover(String cover) {
		this.cover = cover;
	}
	
	/**
	 * 获取：封面
	 */
	public String getCover() {
		return cover;
	}
				
	
	/**
	 * 设置：存放地点
	 */
	 
	public void setStoragelocation(String storagelocation) {
		this.storagelocation = storagelocation;
	}
	
	/**
	 * 获取：存放地点
	 */
	public String getStoragelocation() {
		return storagelocation;
	}
				
	
	/**
	 * 设置：型号
	 */
	 
	public void setModel(String model) {
		this.model = model;
	}
	
	/**
	 * 获取：型号
	 */
	public String getModel() {
		return model;
	}
				
	
	/**
	 * 设置：适合实验
	 */
	 
	public void setSuitableforexperimentation(String suitableforexperimentation) {
		this.suitableforexperimentation = suitableforexperimentation;
	}
	
	/**
	 * 获取：适合实验
	 */
	public String getSuitableforexperimentation() {
		return suitableforexperimentation;
	}
				
	
	/**
	 * 设置：使用说明
	 */
	 
	public void setInstructionsforuse(String instructionsforuse) {
		this.instructionsforuse = instructionsforuse;
	}
	
	/**
	 * 获取：使用说明
	 */
	public String getInstructionsforuse() {
		return instructionsforuse;
	}
				
	
	/**
	 * 设置：简介
	 */
	 
	public void setIntroduction(String introduction) {
		this.introduction = introduction;
	}
	
	/**
	 * 获取：简介
	 */
	public String getIntroduction() {
		return introduction;
	}
				
	
	/**
	 * 设置：上下架
	 */
	 
	public void setOnshelves(Integer onshelves) {
		this.onshelves = onshelves;
	}
	
	/**
	 * 获取：上下架
	 */
	public Integer getOnshelves() {
		return onshelves;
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
