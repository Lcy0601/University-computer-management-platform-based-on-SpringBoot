package com.yb.dao;

import com.yb.entity.EquipmentreservationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.EquipmentreservationVO;
import com.yb.entity.view.EquipmentreservationView;


/**
 * 设备预约
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface EquipmentreservationDao extends BaseMapper<EquipmentreservationEntity> {
	
	List<EquipmentreservationVO> selectListVO(@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);
	
	EquipmentreservationVO selectVO(@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);
	
	List<EquipmentreservationView> selectListView(@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);

	List<EquipmentreservationView> selectListView(Page page,@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);

	
	EquipmentreservationView selectView(@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);



}
