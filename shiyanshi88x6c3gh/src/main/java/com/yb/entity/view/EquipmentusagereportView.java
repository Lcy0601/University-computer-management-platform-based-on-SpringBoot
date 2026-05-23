package com.yb.entity.view;

import com.yb.entity.EquipmentusagereportEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 设备使用报告
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
@TableName("equipmentusagereport")
public class EquipmentusagereportView  extends EquipmentusagereportEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public EquipmentusagereportView(){
	}
 
 	public EquipmentusagereportView(EquipmentusagereportEntity equipmentusagereportEntity){
 	try {
			BeanUtils.copyProperties(equipmentusagereportEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
