package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.EquipmentreturnEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.EquipmentreturnVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.EquipmentreturnView;


/**
 * 设备归还
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface EquipmentreturnService extends IService<EquipmentreturnEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<EquipmentreturnVO> selectListVO(QueryWrapper<EquipmentreturnEntity> wrapper);
   	
   	EquipmentreturnVO selectVO(@Param("ew") QueryWrapper<EquipmentreturnEntity> wrapper);
   	
   	List<EquipmentreturnView> selectListView(QueryWrapper<EquipmentreturnEntity> wrapper);
   	
   	EquipmentreturnView selectView(@Param("ew") QueryWrapper<EquipmentreturnEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<EquipmentreturnEntity> wrapper);

   	

}

