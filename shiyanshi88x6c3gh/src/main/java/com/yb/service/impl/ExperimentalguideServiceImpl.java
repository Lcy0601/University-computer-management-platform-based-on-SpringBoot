package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ExperimentalguideDao;
import com.yb.entity.ExperimentalguideEntity;
import com.yb.service.ExperimentalguideService;
import com.yb.entity.vo.ExperimentalguideVO;
import com.yb.entity.view.ExperimentalguideView;

@Service("experimentalguideService")
public class ExperimentalguideServiceImpl extends ServiceImpl<ExperimentalguideDao, ExperimentalguideEntity> implements ExperimentalguideService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ExperimentalguideEntity> page = baseMapper.selectPage(new Query<ExperimentalguideEntity>(params).getPage(),new QueryWrapper<ExperimentalguideEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ExperimentalguideEntity> wrapper) {
        Page<ExperimentalguideEntity> page = baseMapper.selectPage(new Query<ExperimentalguideEntity>(params).getPage(),wrapper);
        Page<ExperimentalguideView> pageVo = (Page<ExperimentalguideView>)page.convert(ExperimentalguideView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ExperimentalguideVO> selectListVO(QueryWrapper<ExperimentalguideEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ExperimentalguideVO selectVO(QueryWrapper<ExperimentalguideEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ExperimentalguideView> selectListView(QueryWrapper<ExperimentalguideEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ExperimentalguideView selectView(QueryWrapper<ExperimentalguideEntity> wrapper) {
        ExperimentalguideEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ExperimentalguideView(entity);
        } else {
            return null;
        }
	}


}
