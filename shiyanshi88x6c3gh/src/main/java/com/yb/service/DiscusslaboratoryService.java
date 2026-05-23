package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscusslaboratoryEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscusslaboratoryVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscusslaboratoryView;


/**
 * 实验室
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:19
 */
public interface DiscusslaboratoryService extends IService<DiscusslaboratoryEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusslaboratoryVO> selectListVO(QueryWrapper<DiscusslaboratoryEntity> wrapper);
   	
   	DiscusslaboratoryVO selectVO(@Param("ew") QueryWrapper<DiscusslaboratoryEntity> wrapper);
   	
   	List<DiscusslaboratoryView> selectListView(QueryWrapper<DiscusslaboratoryEntity> wrapper);
   	
   	DiscusslaboratoryView selectView(@Param("ew") QueryWrapper<DiscusslaboratoryEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscusslaboratoryEntity> wrapper);

   	

}

