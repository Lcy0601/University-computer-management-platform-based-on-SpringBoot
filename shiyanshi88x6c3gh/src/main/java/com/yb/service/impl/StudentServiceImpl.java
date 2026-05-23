package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.StudentDao;
import com.yb.entity.StudentEntity;
import com.yb.service.StudentService;
import com.yb.entity.vo.StudentVO;
import com.yb.entity.view.StudentView;

@Service("studentService")
public class StudentServiceImpl extends ServiceImpl<StudentDao, StudentEntity> implements StudentService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<StudentEntity> page = baseMapper.selectPage(new Query<StudentEntity>(params).getPage(),new QueryWrapper<StudentEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<StudentEntity> wrapper) {
        Page<StudentEntity> page = baseMapper.selectPage(new Query<StudentEntity>(params).getPage(),wrapper);
        Page<StudentView> pageVo = (Page<StudentView>)page.convert(StudentView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<StudentVO> selectListVO(QueryWrapper<StudentEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public StudentVO selectVO(QueryWrapper<StudentEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<StudentView> selectListView(QueryWrapper<StudentEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public StudentView selectView(QueryWrapper<StudentEntity> wrapper) {
        StudentEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new StudentView(entity);
        } else {
            return null;
        }
	}


}
