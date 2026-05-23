package com.yb.entity.model;

import com.yb.entity.EquipmentusagereportEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 设备使用报告
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public class EquipmentusagereportModel  implements Serializable {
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
	 * 院系
	 */
	
	private String department;
		
	/**
	 * 封面
	 */
	
	private String cover;
		
	/**
	 * 型号
	 */
	
	private String model;
		
	/**
	 * 上报时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date reportingtime;
		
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
	 * 使用情况
	 */
	
	private String usag;
		
	/**
	 * 耗损反馈
	 */
	
	private String wearandtearfeedback;
				
	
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
	 * 设置：院系
	 */
	 
	public void setDepartment(String department) {
		this.department = department;
	}
	
	/**
	 * 获取：院系
	 */
	public String getDepartment() {
		return department;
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
	 * 设置：上报时间
	 */
	 
	public void setReportingtime(Date reportingtime) {
		this.reportingtime = reportingtime;
	}
	
	/**
	 * 获取：上报时间
	 */
	public Date getReportingtime() {
		return reportingtime;
	}
				
	
	/**
	 * 设置：学生学号
	 */
	 
	public void setStudentid(String studentid) {
		this.studentid = studentid;
	}
	
	/**
	 * 获取：学生学号
	 */
	public String getStudentid() {
		return studentid;
	}
				
	
	/**
	 * 设置：学生姓名
	 */
	 
	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}
	
	/**
	 * 获取：学生姓名
	 */
	public String getStudentname() {
		return studentname;
	}
				
	
	/**
	 * 设置：手机号
	 */
	 
	public void setMobilephonenumber(String mobilephonenumber) {
		this.mobilephonenumber = mobilephonenumber;
	}
	
	/**
	 * 获取：手机号
	 */
	public String getMobilephonenumber() {
		return mobilephonenumber;
	}
				
	
	/**
	 * 设置：使用情况
	 */
	 
	public void setUsag(String usag) {
		this.usag = usag;
	}
	
	/**
	 * 获取：使用情况
	 */
	public String getUsag() {
		return usag;
	}
				
	
	/**
	 * 设置：耗损反馈
	 */
	 
	public void setWearandtearfeedback(String wearandtearfeedback) {
		this.wearandtearfeedback = wearandtearfeedback;
	}
	
	/**
	 * 获取：耗损反馈
	 */
	public String getWearandtearfeedback() {
		return wearandtearfeedback;
	}
			
}
