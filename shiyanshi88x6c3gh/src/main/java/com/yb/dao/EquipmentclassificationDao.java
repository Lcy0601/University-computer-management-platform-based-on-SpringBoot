package com.yb.dao;

import com.yb.entity.EquipmentclassificationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.EquipmentclassificationVO;
import com.yb.entity.view.EquipmentclassificationView;


/**
 * 设备分类
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface EquipmentclassificationDao extends BaseMapper<EquipmentclassificationEntity> {
	
	List<EquipmentclassificationVO> selectListVO(@Param("ew") QueryWrapper<EquipmentclassificationEntity> wrapper);
	
	EquipmentclassificationVO selectVO(@Param("ew") QueryWrapper<EquipmentclassificationEntity> wrapper);
	
	List<EquipmentclassificationView> selectListView(@Param("ew") QueryWrapper<EquipmentclassificationEntity> wrapper);

	List<EquipmentclassificationView> selectListView(Page page,@Param("ew") QueryWrapper<EquipmentclassificationEntity> wrapper);

	
	EquipmentclassificationView selectView(@Param("ew") QueryWrapper<EquipmentclassificationEntity> wrapper);
	

}
