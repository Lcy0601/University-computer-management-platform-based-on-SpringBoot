package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.TeacherDao;
import com.yb.entity.TeacherEntity;
import com.yb.service.TeacherService;
import com.yb.entity.vo.TeacherVO;
import com.yb.entity.view.TeacherView;

@Service("teacherService")
public class TeacherServiceImpl extends ServiceImpl<TeacherDao, TeacherEntity> implements TeacherService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<TeacherEntity> page = baseMapper.selectPage(new Query<TeacherEntity>(params).getPage(),new QueryWrapper<TeacherEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<TeacherEntity> wrapper) {
        Page<TeacherEntity> page = baseMapper.selectPage(new Query<TeacherEntity>(params).getPage(),wrapper);
        Page<TeacherView> pageVo = (Page<TeacherView>)page.convert(TeacherView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<TeacherVO> selectListVO(QueryWrapper<TeacherEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public TeacherVO selectVO(QueryWrapper<TeacherEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<TeacherView> selectListView(QueryWrapper<TeacherEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public TeacherView selectView(QueryWrapper<TeacherEntity> wrapper) {
        TeacherEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new TeacherView(entity);
        } else {
            return null;
        }
	}


}
