package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DepartmentDao;
import com.yb.entity.DepartmentEntity;
import com.yb.service.DepartmentService;
import com.yb.entity.vo.DepartmentVO;
import com.yb.entity.view.DepartmentView;

@Service("departmentService")
public class DepartmentServiceImpl extends ServiceImpl<DepartmentDao, DepartmentEntity> implements DepartmentService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DepartmentEntity> page = baseMapper.selectPage(new Query<DepartmentEntity>(params).getPage(),new QueryWrapper<DepartmentEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DepartmentEntity> wrapper) {
        Page<DepartmentEntity> page = baseMapper.selectPage(new Query<DepartmentEntity>(params).getPage(),wrapper);
        Page<DepartmentView> pageVo = (Page<DepartmentView>)page.convert(DepartmentView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DepartmentVO> selectListVO(QueryWrapper<DepartmentEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DepartmentVO selectVO(QueryWrapper<DepartmentEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DepartmentView> selectListView(QueryWrapper<DepartmentEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DepartmentView selectView(QueryWrapper<DepartmentEntity> wrapper) {
        DepartmentEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DepartmentView(entity);
        } else {
            return null;
        }
	}


}
