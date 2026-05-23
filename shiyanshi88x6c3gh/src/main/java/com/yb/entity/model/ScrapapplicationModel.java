package com.yb.entity.model;

import com.yb.entity.ScrapapplicationEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 报废申请
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public class ScrapapplicationModel  implements Serializable {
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
	 * 报废数量
	 */
	
	private Integer quantity;
		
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
	 * 报废时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date scraptime;
		
	/**
	 * 报废说明
	 */
	
	private String scrapdescription;
		
	/**
	 * 教师账号
	 */
	
	private String teacheraccount;
		
	/**
	 * 学生学号
	 */
	
	private String studentid;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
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
	 * 设置：报废数量
	 */
	 
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
	/**
	 * 获取：报废数量
	 */
	public Integer getQuantity() {
		return quantity;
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
	 * 设置：报废时间
	 */
	 
	public void setScraptime(Date scraptime) {
		this.scraptime = scraptime;
	}
	
	/**
	 * 获取：报废时间
	 */
	public Date getScraptime() {
		return scraptime;
	}
				
	
	/**
	 * 设置：报废说明
	 */
	 
	public void setScrapdescription(String scrapdescription) {
		this.scrapdescription = scrapdescription;
	}
	
	/**
	 * 获取：报废说明
	 */
	public String getScrapdescription() {
		return scrapdescription;
	}
				
	
	/**
	 * 设置：教师账号
	 */
	 
	public void setTeacheraccount(String teacheraccount) {
		this.teacheraccount = teacheraccount;
	}
	
	/**
	 * 获取：教师账号
	 */
	public String getTeacheraccount() {
		return teacheraccount;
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
