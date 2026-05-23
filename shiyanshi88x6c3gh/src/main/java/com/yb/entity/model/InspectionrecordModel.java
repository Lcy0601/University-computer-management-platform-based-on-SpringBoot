package com.yb.entity.model;

import com.yb.entity.InspectionrecordEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 巡查记录
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public class InspectionrecordModel  implements Serializable {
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
	 * 院系
	 */
	
	private String department;
		
	/**
	 * 实验室位置
	 */
	
	private String laboratorylocation;
		
	/**
	 * 仪器配置
	 */
	
	private String instrumentconfiguration;
		
	/**
	 * 现场照片
	 */
	
	private String onsitephotos;
		
	/**
	 * 巡查项目
	 */
	
	private String inspectionproject;
		
	/**
	 * 巡查时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date inspectiontime;
		
	/**
	 * 巡查记录
	 */
	
	private String inspectionrecord;
				
	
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
	 * 设置：现场照片
	 */
	 
	public void setOnsitephotos(String onsitephotos) {
		this.onsitephotos = onsitephotos;
	}
	
	/**
	 * 获取：现场照片
	 */
	public String getOnsitephotos() {
		return onsitephotos;
	}
				
	
	/**
	 * 设置：巡查项目
	 */
	 
	public void setInspectionproject(String inspectionproject) {
		this.inspectionproject = inspectionproject;
	}
	
	/**
	 * 获取：巡查项目
	 */
	public String getInspectionproject() {
		return inspectionproject;
	}
				
	
	/**
	 * 设置：巡查时间
	 */
	 
	public void setInspectiontime(Date inspectiontime) {
		this.inspectiontime = inspectiontime;
	}
	
	/**
	 * 获取：巡查时间
	 */
	public Date getInspectiontime() {
		return inspectiontime;
	}
				
	
	/**
	 * 设置：巡查记录
	 */
	 
	public void setInspectionrecord(String inspectionrecord) {
		this.inspectionrecord = inspectionrecord;
	}
	
	/**
	 * 获取：巡查记录
	 */
	public String getInspectionrecord() {
		return inspectionrecord;
	}
			
}
