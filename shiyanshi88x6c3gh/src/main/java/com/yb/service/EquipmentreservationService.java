package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.EquipmentreservationEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.EquipmentreservationVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.EquipmentreservationView;


/**
 * 设备预约
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface EquipmentreservationService extends IService<EquipmentreservationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<EquipmentreservationVO> selectListVO(QueryWrapper<EquipmentreservationEntity> wrapper);
   	
   	EquipmentreservationVO selectVO(@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);
   	
   	List<EquipmentreservationView> selectListView(QueryWrapper<EquipmentreservationEntity> wrapper);
   	
   	EquipmentreservationView selectView(@Param("ew") QueryWrapper<EquipmentreservationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<EquipmentreservationEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<EquipmentreservationEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<EquipmentreservationEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<EquipmentreservationEntity> wrapper);



}

