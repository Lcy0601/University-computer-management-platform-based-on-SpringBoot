package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.LaboratorysigninEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.LaboratorysigninVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.LaboratorysigninView;


/**
 * 实验室签到
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface LaboratorysigninService extends IService<LaboratorysigninEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LaboratorysigninVO> selectListVO(QueryWrapper<LaboratorysigninEntity> wrapper);
   	
   	LaboratorysigninVO selectVO(@Param("ew") QueryWrapper<LaboratorysigninEntity> wrapper);
   	
   	List<LaboratorysigninView> selectListView(QueryWrapper<LaboratorysigninEntity> wrapper);
   	
   	LaboratorysigninView selectView(@Param("ew") QueryWrapper<LaboratorysigninEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<LaboratorysigninEntity> wrapper);

   	

}

