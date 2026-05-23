package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.EquipmentclassificationEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.EquipmentclassificationVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.EquipmentclassificationView;


/**
 * 设备分类
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface EquipmentclassificationService extends IService<EquipmentclassificationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<EquipmentclassificationVO> selectListVO(QueryWrapper<EquipmentclassificationEntity> wrapper);
   	
   	EquipmentclassificationVO selectVO(@Param("ew") QueryWrapper<EquipmentclassificationEntity> wrapper);
   	
   	List<EquipmentclassificationView> selectListView(QueryWrapper<EquipmentclassificationEntity> wrapper);
   	
   	EquipmentclassificationView selectView(@Param("ew") QueryWrapper<EquipmentclassificationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<EquipmentclassificationEntity> wrapper);

   	

}

