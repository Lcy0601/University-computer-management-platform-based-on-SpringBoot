package com.yb.dao;

import com.yb.entity.ExperimentalequipmentEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ExperimentalequipmentVO;
import com.yb.entity.view.ExperimentalequipmentView;


/**
 * 实验设备
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface ExperimentalequipmentDao extends BaseMapper<ExperimentalequipmentEntity> {
	
	List<ExperimentalequipmentVO> selectListVO(@Param("ew") QueryWrapper<ExperimentalequipmentEntity> wrapper);
	
	ExperimentalequipmentVO selectVO(@Param("ew") QueryWrapper<ExperimentalequipmentEntity> wrapper);
	
	List<ExperimentalequipmentView> selectListView(@Param("ew") QueryWrapper<ExperimentalequipmentEntity> wrapper);

	List<ExperimentalequipmentView> selectListView(Page page,@Param("ew") QueryWrapper<ExperimentalequipmentEntity> wrapper);

	
	ExperimentalequipmentView selectView(@Param("ew") QueryWrapper<ExperimentalequipmentEntity> wrapper);
	

}
