package com.yb.entity.view;

import com.yb.entity.InspectionrecordEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 巡查记录
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
@TableName("inspectionrecord")
public class InspectionrecordView  extends InspectionrecordEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public InspectionrecordView(){
	}
 
 	public InspectionrecordView(InspectionrecordEntity inspectionrecordEntity){
 	try {
			BeanUtils.copyProperties(inspectionrecordEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
