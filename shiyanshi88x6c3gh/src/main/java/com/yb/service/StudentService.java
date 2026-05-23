package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.StudentEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.StudentVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.StudentView;


/**
 * 学生
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface StudentService extends IService<StudentEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<StudentVO> selectListVO(QueryWrapper<StudentEntity> wrapper);
   	
   	StudentVO selectVO(@Param("ew") QueryWrapper<StudentEntity> wrapper);
   	
   	List<StudentView> selectListView(QueryWrapper<StudentEntity> wrapper);
   	
   	StudentView selectView(@Param("ew") QueryWrapper<StudentEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<StudentEntity> wrapper);

   	

}

