package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscussexperimentalguideEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscussexperimentalguideVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscussexperimentalguideView;


/**
 * 实验指导
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:19
 */
public interface DiscussexperimentalguideService extends IService<DiscussexperimentalguideEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussexperimentalguideVO> selectListVO(QueryWrapper<DiscussexperimentalguideEntity> wrapper);
   	
   	DiscussexperimentalguideVO selectVO(@Param("ew") QueryWrapper<DiscussexperimentalguideEntity> wrapper);
   	
   	List<DiscussexperimentalguideView> selectListView(QueryWrapper<DiscussexperimentalguideEntity> wrapper);
   	
   	DiscussexperimentalguideView selectView(@Param("ew") QueryWrapper<DiscussexperimentalguideEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussexperimentalguideEntity> wrapper);

   	

}

