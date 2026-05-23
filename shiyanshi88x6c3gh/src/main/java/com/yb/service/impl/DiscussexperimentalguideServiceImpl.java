package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscussexperimentalguideDao;
import com.yb.entity.DiscussexperimentalguideEntity;
import com.yb.service.DiscussexperimentalguideService;
import com.yb.entity.vo.DiscussexperimentalguideVO;
import com.yb.entity.view.DiscussexperimentalguideView;

@Service("discussexperimentalguideService")
public class DiscussexperimentalguideServiceImpl extends ServiceImpl<DiscussexperimentalguideDao, DiscussexperimentalguideEntity> implements DiscussexperimentalguideService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussexperimentalguideEntity> page = baseMapper.selectPage(new Query<DiscussexperimentalguideEntity>(params).getPage(),new QueryWrapper<DiscussexperimentalguideEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussexperimentalguideEntity> wrapper) {
        Page<DiscussexperimentalguideEntity> page = baseMapper.selectPage(new Query<DiscussexperimentalguideEntity>(params).getPage(),wrapper);
        Page<DiscussexperimentalguideView> pageVo = (Page<DiscussexperimentalguideView>)page.convert(DiscussexperimentalguideView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussexperimentalguideVO> selectListVO(QueryWrapper<DiscussexperimentalguideEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussexperimentalguideVO selectVO(QueryWrapper<DiscussexperimentalguideEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussexperimentalguideView> selectListView(QueryWrapper<DiscussexperimentalguideEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussexperimentalguideView selectView(QueryWrapper<DiscussexperimentalguideEntity> wrapper) {
        DiscussexperimentalguideEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussexperimentalguideView(entity);
        } else {
            return null;
        }
	}


}
