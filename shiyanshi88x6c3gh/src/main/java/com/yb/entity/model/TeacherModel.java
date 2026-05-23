package com.yb.entity.model;

import com.yb.entity.TeacherEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 教师
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public class TeacherModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 教师姓名
	 */
	
	private String teachersname;
		
	/**
	 * 密码
	 */
	
	private String password;
		
	/**
	 * 性别
	 */
	
	private String gender;
		
	/**
	 * 联系电话
	 */
	
	private String contactnumber;
		
	/**
	 * 头像
	 */
	
	private String headportrait;
		
	/**
	 * 院系
	 */
	
	private String department;
		
	/**
	 * 专业方向
	 */
	
	private String specialization;
				
	
	/**
	 * 设置：教师姓名
	 */
	 
	public void setTeachersname(String teachersname) {
		this.teachersname = teachersname;
	}
	
	/**
	 * 获取：教师姓名
	 */
	public String getTeachersname() {
		return teachersname;
	}
				
	
	/**
	 * 设置：密码
	 */
	 
	public void setPassword(String password) {
		this.password = password;
	}
	
	/**
	 * 获取：密码
	 */
	public String getPassword() {
		return password;
	}
				
	
	/**
	 * 设置：性别
	 */
	 
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	/**
	 * 获取：性别
	 */
	public String getGender() {
		return gender;
	}
				
	
	/**
	 * 设置：联系电话
	 */
	 
	public void setContactnumber(String contactnumber) {
		this.contactnumber = contactnumber;
	}
	
	/**
	 * 获取：联系电话
	 */
	public String getContactnumber() {
		return contactnumber;
	}
				
	
	/**
	 * 设置：头像
	 */
	 
	public void setHeadportrait(String headportrait) {
		this.headportrait = headportrait;
	}
	
	/**
	 * 获取：头像
	 */
	public String getHeadportrait() {
		return headportrait;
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
	 * 设置：专业方向
	 */
	 
	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}
	
	/**
	 * 获取：专业方向
	 */
	public String getSpecialization() {
		return specialization;
	}
			
}
