package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ExperimentalequipmentEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ExperimentalequipmentVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ExperimentalequipmentView;


/**
 * 实验设备
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface ExperimentalequipmentService extends IService<ExperimentalequipmentEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ExperimentalequipmentVO> selectListVO(QueryWrapper<ExperimentalequipmentEntity> wrapper);
   	
   	ExperimentalequipmentVO selectVO(@Param("ew") QueryWrapper<ExperimentalequipmentEntity> wrapper);
   	
   	List<ExperimentalequipmentView> selectListView(QueryWrapper<ExperimentalequipmentEntity> wrapper);
   	
   	ExperimentalequipmentView selectView(@Param("ew") QueryWrapper<ExperimentalequipmentEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ExperimentalequipmentEntity> wrapper);

   	

}

