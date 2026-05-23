package com.yb.dao;

import com.yb.entity.EquipmentusagereportEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.EquipmentusagereportVO;
import com.yb.entity.view.EquipmentusagereportView;


/**
 * 设备使用报告
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface EquipmentusagereportDao extends BaseMapper<EquipmentusagereportEntity> {
	
	List<EquipmentusagereportVO> selectListVO(@Param("ew") QueryWrapper<EquipmentusagereportEntity> wrapper);
	
	EquipmentusagereportVO selectVO(@Param("ew") QueryWrapper<EquipmentusagereportEntity> wrapper);
	
	List<EquipmentusagereportView> selectListView(@Param("ew") QueryWrapper<EquipmentusagereportEntity> wrapper);

	List<EquipmentusagereportView> selectListView(Page page,@Param("ew") QueryWrapper<EquipmentusagereportEntity> wrapper);

	
	EquipmentusagereportView selectView(@Param("ew") QueryWrapper<EquipmentusagereportEntity> wrapper);
	

}
