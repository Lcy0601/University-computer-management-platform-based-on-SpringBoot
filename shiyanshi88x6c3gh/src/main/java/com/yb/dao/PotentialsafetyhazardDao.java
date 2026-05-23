package com.yb.dao;

import com.yb.entity.PotentialsafetyhazardEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.PotentialsafetyhazardVO;
import com.yb.entity.view.PotentialsafetyhazardView;


/**
 * 安全隐患
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface PotentialsafetyhazardDao extends BaseMapper<PotentialsafetyhazardEntity> {
	
	List<PotentialsafetyhazardVO> selectListVO(@Param("ew") QueryWrapper<PotentialsafetyhazardEntity> wrapper);
	
	PotentialsafetyhazardVO selectVO(@Param("ew") QueryWrapper<PotentialsafetyhazardEntity> wrapper);
	
	List<PotentialsafetyhazardView> selectListView(@Param("ew") QueryWrapper<PotentialsafetyhazardEntity> wrapper);

	List<PotentialsafetyhazardView> selectListView(Page page,@Param("ew") QueryWrapper<PotentialsafetyhazardEntity> wrapper);

	
	PotentialsafetyhazardView selectView(@Param("ew") QueryWrapper<PotentialsafetyhazardEntity> wrapper);
	

}
