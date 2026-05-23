package com.yb.dao;

import com.yb.entity.DiscussexperimentalguideEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscussexperimentalguideVO;
import com.yb.entity.view.DiscussexperimentalguideView;


/**
 * 实验指导
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:19
 */
public interface DiscussexperimentalguideDao extends BaseMapper<DiscussexperimentalguideEntity> {
	
	List<DiscussexperimentalguideVO> selectListVO(@Param("ew") QueryWrapper<DiscussexperimentalguideEntity> wrapper);
	
	DiscussexperimentalguideVO selectVO(@Param("ew") QueryWrapper<DiscussexperimentalguideEntity> wrapper);
	
	List<DiscussexperimentalguideView> selectListView(@Param("ew") QueryWrapper<DiscussexperimentalguideEntity> wrapper);

	List<DiscussexperimentalguideView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussexperimentalguideEntity> wrapper);

	
	DiscussexperimentalguideView selectView(@Param("ew") QueryWrapper<DiscussexperimentalguideEntity> wrapper);
	

}
