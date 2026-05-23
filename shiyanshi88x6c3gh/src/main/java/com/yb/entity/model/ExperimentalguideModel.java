package com.yb.entity.model;

import com.yb.entity.ExperimentalguideEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 实验指导
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public class ExperimentalguideModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 知识类型
	 */
	
	private String knowledgetype;
		
	/**
	 * 封面
	 */
	
	private String cover;
		
	/**
	 * 知识点要求
	 */
	
	private String knowledgerequirements;
		
	/**
	 * 注意事项
	 */
	
	private String precautions;
		
	/**
	 * 详情
	 */
	
	private String details;
		
	/**
	 * 教师账号
	 */
	
	private String teacheraccount;
		
	/**
	 * 教师姓名
	 */
	
	private String teachersname;
		
	/**
	 * 操作视频
	 */
	
	private String operationvideo;
		
	/**
	 * 赞
	 */
	
	private Integer thumbsupnum;
		
	/**
	 * 踩
	 */
	
	private Integer crazilynum;
		
	/**
	 * 点击次数
	 */
	
	private Integer clicknum;
		
	/**
	 * 评论数
	 */
	
	private Integer discussnum;
		
	/**
	 * 收藏数
	 */
	
	private Integer storeupnum;
				
	
	/**
	 * 设置：知识类型
	 */
	 
	public void setKnowledgetype(String knowledgetype) {
		this.knowledgetype = knowledgetype;
	}
	
	/**
	 * 获取：知识类型
	 */
	public String getKnowledgetype() {
		return knowledgetype;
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
	 * 设置：知识点要求
	 */
	 
	public void setKnowledgerequirements(String knowledgerequirements) {
		this.knowledgerequirements = knowledgerequirements;
	}
	
	/**
	 * 获取：知识点要求
	 */
	public String getKnowledgerequirements() {
		return knowledgerequirements;
	}
				
	
	/**
	 * 设置：注意事项
	 */
	 
	public void setPrecautions(String precautions) {
		this.precautions = precautions;
	}
	
	/**
	 * 获取：注意事项
	 */
	public String getPrecautions() {
		return precautions;
	}
				
	
	/**
	 * 设置：详情
	 */
	 
	public void setDetails(String details) {
		this.details = details;
	}
	
	/**
	 * 获取：详情
	 */
	public String getDetails() {
		return details;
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
	 * 设置：操作视频
	 */
	 
	public void setOperationvideo(String operationvideo) {
		this.operationvideo = operationvideo;
	}
	
	/**
	 * 获取：操作视频
	 */
	public String getOperationvideo() {
		return operationvideo;
	}
				
	
	/**
	 * 设置：赞
	 */
	 
	public void setThumbsupnum(Integer thumbsupnum) {
		this.thumbsupnum = thumbsupnum;
	}
	
	/**
	 * 获取：赞
	 */
	public Integer getThumbsupnum() {
		return thumbsupnum;
	}
				
	
	/**
	 * 设置：踩
	 */
	 
	public void setCrazilynum(Integer crazilynum) {
		this.crazilynum = crazilynum;
	}
	
	/**
	 * 获取：踩
	 */
	public Integer getCrazilynum() {
		return crazilynum;
	}
				
	
	/**
	 * 设置：点击次数
	 */
	 
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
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
