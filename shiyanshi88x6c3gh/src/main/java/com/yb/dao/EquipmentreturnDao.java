package com.yb.dao;

import com.yb.entity.EquipmentreturnEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.EquipmentreturnVO;
import com.yb.entity.view.EquipmentreturnView;


/**
 * 设备归还
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface EquipmentreturnDao extends BaseMapper<EquipmentreturnEntity> {
	
	List<EquipmentreturnVO> selectListVO(@Param("ew") QueryWrapper<EquipmentreturnEntity> wrapper);
	
	EquipmentreturnVO selectVO(@Param("ew") QueryWrapper<EquipmentreturnEntity> wrapper);
	
	List<EquipmentreturnView> selectListView(@Param("ew") QueryWrapper<EquipmentreturnEntity> wrapper);

	List<EquipmentreturnView> selectListView(Page page,@Param("ew") QueryWrapper<EquipmentreturnEntity> wrapper);

	
	EquipmentreturnView selectView(@Param("ew") QueryWrapper<EquipmentreturnEntity> wrapper);
	

}
