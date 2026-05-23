package com.yb.entity.model;

import com.yb.entity.StudentEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 学生
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public class StudentModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 学生姓名
	 */
	
	private String studentname;
		
	/**
	 * 密码
	 */
	
	private String password;
		
	/**
	 * 性别
	 */
	
	private String gender;
		
	/**
	 * 手机号
	 */
	
	private String mobilephonenumber;
		
	/**
	 * 头像
	 */
	
	private String headportrait;
		
	/**
	 * 院系
	 */
	
	private String department;
				
	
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
			
}
