package com.yb.dao;

import com.yb.entity.ExperimentalguideEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ExperimentalguideVO;
import com.yb.entity.view.ExperimentalguideView;


/**
 * 实验指导
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface ExperimentalguideDao extends BaseMapper<ExperimentalguideEntity> {
	
	List<ExperimentalguideVO> selectListVO(@Param("ew") QueryWrapper<ExperimentalguideEntity> wrapper);
	
	ExperimentalguideVO selectVO(@Param("ew") QueryWrapper<ExperimentalguideEntity> wrapper);
	
	List<ExperimentalguideView> selectListView(@Param("ew") QueryWrapper<ExperimentalguideEntity> wrapper);

	List<ExperimentalguideView> selectListView(Page page,@Param("ew") QueryWrapper<ExperimentalguideEntity> wrapper);

	
	ExperimentalguideView selectView(@Param("ew") QueryWrapper<ExperimentalguideEntity> wrapper);
	

}
