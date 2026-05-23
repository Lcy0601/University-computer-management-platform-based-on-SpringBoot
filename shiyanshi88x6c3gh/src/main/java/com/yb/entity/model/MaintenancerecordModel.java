package com.yb.entity.model;

import com.yb.entity.MaintenancerecordEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 维护记录
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public class MaintenancerecordModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
	 * 型号
	 */
	
	private String model;
		
	/**
	 * 封面
	 */
	
	private String cover;
		
	/**
	 * 维护时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date maintenancetime;
		
	/**
	 * 维护记录
	 */
	
	private String maintenancerecord;
				
	
	/**
	 * 设置：设备编号
	 */
	 
	public void setEquipmentnumber(String equipmentnumber) {
		this.equipmentnumber = equipmentnumber;
	}
	
	/**
	 * 获取：设备编号
	 */
	public String getEquipmentnumber() {
		return equipmentnumber;
	}
				
	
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
	 * 设置：维护时间
	 */
	 
	public void setMaintenancetime(Date maintenancetime) {
		this.maintenancetime = maintenancetime;
	}
	
	/**
	 * 获取：维护时间
	 */
	public Date getMaintenancetime() {
		return maintenancetime;
	}
				
	
	/**
	 * 设置：维护记录
	 */
	 
	public void setMaintenancerecord(String maintenancerecord) {
		this.maintenancerecord = maintenancerecord;
	}
	
	/**
	 * 获取：维护记录
	 */
	public String getMaintenancerecord() {
		return maintenancerecord;
	}
			
}
