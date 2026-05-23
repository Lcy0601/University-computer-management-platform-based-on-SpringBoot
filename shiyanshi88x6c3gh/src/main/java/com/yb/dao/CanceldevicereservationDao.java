package com.yb.dao;

import com.yb.entity.CanceldevicereservationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.CanceldevicereservationVO;
import com.yb.entity.view.CanceldevicereservationView;


/**
 * 取消设备预约
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface CanceldevicereservationDao extends BaseMapper<CanceldevicereservationEntity> {
	
	List<CanceldevicereservationVO> selectListVO(@Param("ew") QueryWrapper<CanceldevicereservationEntity> wrapper);
	
	CanceldevicereservationVO selectVO(@Param("ew") QueryWrapper<CanceldevicereservationEntity> wrapper);
	
	List<CanceldevicereservationView> selectListView(@Param("ew") QueryWrapper<CanceldevicereservationEntity> wrapper);

	List<CanceldevicereservationView> selectListView(Page page,@Param("ew") QueryWrapper<CanceldevicereservationEntity> wrapper);

	
	CanceldevicereservationView selectView(@Param("ew") QueryWrapper<CanceldevicereservationEntity> wrapper);
	

}
