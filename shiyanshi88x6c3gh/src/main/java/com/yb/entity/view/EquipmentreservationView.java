package com.yb.entity.view;

import com.yb.entity.EquipmentreservationEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 设备预约
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
@TableName("equipmentreservation")
public class EquipmentreservationView  extends EquipmentreservationEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public EquipmentreservationView(){
	}
 
 	public EquipmentreservationView(EquipmentreservationEntity equipmentreservationEntity){
 	try {
			BeanUtils.copyProperties(equipmentreservationEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
