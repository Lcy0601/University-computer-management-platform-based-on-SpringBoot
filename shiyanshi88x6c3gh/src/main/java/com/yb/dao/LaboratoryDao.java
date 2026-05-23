package com.yb.dao;

import com.yb.entity.LaboratoryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.LaboratoryVO;
import com.yb.entity.view.LaboratoryView;


/**
 * 实验室
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface LaboratoryDao extends BaseMapper<LaboratoryEntity> {
	
	List<LaboratoryVO> selectListVO(@Param("ew") QueryWrapper<LaboratoryEntity> wrapper);
	
	LaboratoryVO selectVO(@Param("ew") QueryWrapper<LaboratoryEntity> wrapper);
	
	List<LaboratoryView> selectListView(@Param("ew") QueryWrapper<LaboratoryEntity> wrapper);

	List<LaboratoryView> selectListView(Page page,@Param("ew") QueryWrapper<LaboratoryEntity> wrapper);

	
	LaboratoryView selectView(@Param("ew") QueryWrapper<LaboratoryEntity> wrapper);
	

}
