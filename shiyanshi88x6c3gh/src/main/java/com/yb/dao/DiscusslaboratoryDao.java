package com.yb.dao;

import com.yb.entity.DiscusslaboratoryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscusslaboratoryVO;
import com.yb.entity.view.DiscusslaboratoryView;


/**
 * 实验室
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:19
 */
public interface DiscusslaboratoryDao extends BaseMapper<DiscusslaboratoryEntity> {
	
	List<DiscusslaboratoryVO> selectListVO(@Param("ew") QueryWrapper<DiscusslaboratoryEntity> wrapper);
	
	DiscusslaboratoryVO selectVO(@Param("ew") QueryWrapper<DiscusslaboratoryEntity> wrapper);
	
	List<DiscusslaboratoryView> selectListView(@Param("ew") QueryWrapper<DiscusslaboratoryEntity> wrapper);

	List<DiscusslaboratoryView> selectListView(Page page,@Param("ew") QueryWrapper<DiscusslaboratoryEntity> wrapper);

	
	DiscusslaboratoryView selectView(@Param("ew") QueryWrapper<DiscusslaboratoryEntity> wrapper);
	

}
