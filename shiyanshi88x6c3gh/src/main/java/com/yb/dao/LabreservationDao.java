package com.yb.dao;

import com.yb.entity.LabreservationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.LabreservationVO;
import com.yb.entity.view.LabreservationView;


/**
 * 实验室预约
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface LabreservationDao extends BaseMapper<LabreservationEntity> {
	
	List<LabreservationVO> selectListVO(@Param("ew") QueryWrapper<LabreservationEntity> wrapper);
	
	LabreservationVO selectVO(@Param("ew") QueryWrapper<LabreservationEntity> wrapper);
	
	List<LabreservationView> selectListView(@Param("ew") QueryWrapper<LabreservationEntity> wrapper);

	List<LabreservationView> selectListView(Page page,@Param("ew") QueryWrapper<LabreservationEntity> wrapper);

	
	LabreservationView selectView(@Param("ew") QueryWrapper<LabreservationEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<LabreservationEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<LabreservationEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<LabreservationEntity> wrapper);



}
