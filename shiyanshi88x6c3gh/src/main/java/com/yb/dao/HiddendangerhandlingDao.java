package com.yb.dao;

import com.yb.entity.HiddendangerhandlingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.HiddendangerhandlingVO;
import com.yb.entity.view.HiddendangerhandlingView;


/**
 * 隐患处理
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface HiddendangerhandlingDao extends BaseMapper<HiddendangerhandlingEntity> {
	
	List<HiddendangerhandlingVO> selectListVO(@Param("ew") QueryWrapper<HiddendangerhandlingEntity> wrapper);
	
	HiddendangerhandlingVO selectVO(@Param("ew") QueryWrapper<HiddendangerhandlingEntity> wrapper);
	
	List<HiddendangerhandlingView> selectListView(@Param("ew") QueryWrapper<HiddendangerhandlingEntity> wrapper);

	List<HiddendangerhandlingView> selectListView(Page page,@Param("ew") QueryWrapper<HiddendangerhandlingEntity> wrapper);

	
	HiddendangerhandlingView selectView(@Param("ew") QueryWrapper<HiddendangerhandlingEntity> wrapper);
	

}
