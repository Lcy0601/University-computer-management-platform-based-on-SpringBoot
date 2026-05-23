package com.yb.entity.model;

import com.yb.entity.CancellaboratoryreservationEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 取消实验室预约
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public class CancellaboratoryreservationModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 预约编号
	 */
	
	private String reservationnumber;
		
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
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date appointmentdate;
		
	/**
	 * 时间段
	 */
	
	private String timeperiod;
		
	/**
	 * 取消时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date canceltime;
		
	/**
	 * 取消备注
	 */
	
	private String cancelremarks;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
	/**
	 * 设置：预约编号
	 */
	 
	public void setReservationnumber(String reservationnumber) {
		this.reservationnumber = reservationnumber;
	}
	
	/**
	 * 获取：预约编号
	 */
	public String getReservationnumber() {
		return reservationnumber;
	}
				
	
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
	 * 设置：用途
	 */
	 
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	
	/**
	 * 获取：用途
	 */
	public String getPurpose() {
		return purpose;
	}
				
	
	/**
	 * 设置：预约日期
	 */
	 
	public void setAppointmentdate(Date appointmentdate) {
		this.appointmentdate = appointmentdate;
	}
	
	/**
	 * 获取：预约日期
	 */
	public Date getAppointmentdate() {
		return appointmentdate;
	}
				
	
	/**
	 * 设置：时间段
	 */
	 
	public void setTimeperiod(String timeperiod) {
		this.timeperiod = timeperiod;
	}
	
	/**
	 * 获取：时间段
	 */
	public String getTimeperiod() {
		return timeperiod;
	}
				
	
	/**
	 * 设置：取消时间
	 */
	 
	public void setCanceltime(Date canceltime) {
		this.canceltime = canceltime;
	}
	
	/**
	 * 获取：取消时间
	 */
	public Date getCanceltime() {
		return canceltime;
	}
				
	
	/**
	 * 设置：取消备注
	 */
	 
	public void setCancelremarks(String cancelremarks) {
		this.cancelremarks = cancelremarks;
	}
	
	/**
	 * 获取：取消备注
	 */
	public String getCancelremarks() {
		return cancelremarks;
	}
				
	
	/**
	 * 设置：是否审核
	 */
	 
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
				
	
	/**
	 * 设置：审核回复
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}
			
}
