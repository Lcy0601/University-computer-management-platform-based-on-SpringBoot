package com.yb.entity.view;

import com.yb.entity.CancellaboratoryreservationEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 取消实验室预约
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
@TableName("cancellaboratoryreservation")
public class CancellaboratoryreservationView  extends CancellaboratoryreservationEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CancellaboratoryreservationView(){
	}
 
 	public CancellaboratoryreservationView(CancellaboratoryreservationEntity cancellaboratoryreservationEntity){
 	try {
			BeanUtils.copyProperties(cancellaboratoryreservationEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
