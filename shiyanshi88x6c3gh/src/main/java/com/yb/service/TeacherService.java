package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.TeacherEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.TeacherVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.TeacherView;


/**
 * 教师
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface TeacherService extends IService<TeacherEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<TeacherVO> selectListVO(QueryWrapper<TeacherEntity> wrapper);
   	
   	TeacherVO selectVO(@Param("ew") QueryWrapper<TeacherEntity> wrapper);
   	
   	List<TeacherView> selectListView(QueryWrapper<TeacherEntity> wrapper);
   	
   	TeacherView selectView(@Param("ew") QueryWrapper<TeacherEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<TeacherEntity> wrapper);

   	

}

