package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.LaboratoryEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.LaboratoryVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.LaboratoryView;


/**
 * 实验室
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface LaboratoryService extends IService<LaboratoryEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LaboratoryVO> selectListVO(QueryWrapper<LaboratoryEntity> wrapper);
   	
   	LaboratoryVO selectVO(@Param("ew") QueryWrapper<LaboratoryEntity> wrapper);
   	
   	List<LaboratoryView> selectListView(QueryWrapper<LaboratoryEntity> wrapper);
   	
   	LaboratoryView selectView(@Param("ew") QueryWrapper<LaboratoryEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<LaboratoryEntity> wrapper);

   	

}

