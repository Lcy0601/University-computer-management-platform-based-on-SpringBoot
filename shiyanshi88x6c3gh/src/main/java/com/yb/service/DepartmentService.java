package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DepartmentEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DepartmentVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DepartmentView;


/**
 * 院系
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface DepartmentService extends IService<DepartmentEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DepartmentVO> selectListVO(QueryWrapper<DepartmentEntity> wrapper);
   	
   	DepartmentVO selectVO(@Param("ew") QueryWrapper<DepartmentEntity> wrapper);
   	
   	List<DepartmentView> selectListView(QueryWrapper<DepartmentEntity> wrapper);
   	
   	DepartmentView selectView(@Param("ew") QueryWrapper<DepartmentEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DepartmentEntity> wrapper);

   	

}

