package com.yb.dao;

import com.yb.entity.CancellaboratoryreservationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.CancellaboratoryreservationVO;
import com.yb.entity.view.CancellaboratoryreservationView;


/**
 * 取消实验室预约
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface CancellaboratoryreservationDao extends BaseMapper<CancellaboratoryreservationEntity> {
	
	List<CancellaboratoryreservationVO> selectListVO(@Param("ew") QueryWrapper<CancellaboratoryreservationEntity> wrapper);
	
	CancellaboratoryreservationVO selectVO(@Param("ew") QueryWrapper<CancellaboratoryreservationEntity> wrapper);
	
	List<CancellaboratoryreservationView> selectListView(@Param("ew") QueryWrapper<CancellaboratoryreservationEntity> wrapper);

	List<CancellaboratoryreservationView> selectListView(Page page,@Param("ew") QueryWrapper<CancellaboratoryreservationEntity> wrapper);

	
	CancellaboratoryreservationView selectView(@Param("ew") QueryWrapper<CancellaboratoryreservationEntity> wrapper);
	

}
