package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ExperimentalequipmentDao;
import com.yb.entity.ExperimentalequipmentEntity;
import com.yb.service.ExperimentalequipmentService;
import com.yb.entity.vo.ExperimentalequipmentVO;
import com.yb.entity.view.ExperimentalequipmentView;

@Service("experimentalequipmentService")
public class ExperimentalequipmentServiceImpl extends ServiceImpl<ExperimentalequipmentDao, ExperimentalequipmentEntity> implements ExperimentalequipmentService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ExperimentalequipmentEntity> page = baseMapper.selectPage(new Query<ExperimentalequipmentEntity>(params).getPage(),new QueryWrapper<ExperimentalequipmentEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ExperimentalequipmentEntity> wrapper) {
        Page<ExperimentalequipmentEntity> page = baseMapper.selectPage(new Query<ExperimentalequipmentEntity>(params).getPage(),wrapper);
        Page<ExperimentalequipmentView> pageVo = (Page<ExperimentalequipmentView>)page.convert(ExperimentalequipmentView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ExperimentalequipmentVO> selectListVO(QueryWrapper<ExperimentalequipmentEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ExperimentalequipmentVO selectVO(QueryWrapper<ExperimentalequipmentEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ExperimentalequipmentView> selectListView(QueryWrapper<ExperimentalequipmentEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ExperimentalequipmentView selectView(QueryWrapper<ExperimentalequipmentEntity> wrapper) {
        ExperimentalequipmentEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ExperimentalequipmentView(entity);
        } else {
            return null;
        }
	}


}
