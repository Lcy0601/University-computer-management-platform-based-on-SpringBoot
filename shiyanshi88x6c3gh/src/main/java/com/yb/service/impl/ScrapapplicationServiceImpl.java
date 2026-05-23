package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ScrapapplicationDao;
import com.yb.entity.ScrapapplicationEntity;
import com.yb.service.ScrapapplicationService;
import com.yb.entity.vo.ScrapapplicationVO;
import com.yb.entity.view.ScrapapplicationView;

@Service("scrapapplicationService")
public class ScrapapplicationServiceImpl extends ServiceImpl<ScrapapplicationDao, ScrapapplicationEntity> implements ScrapapplicationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ScrapapplicationEntity> page = baseMapper.selectPage(new Query<ScrapapplicationEntity>(params).getPage(),new QueryWrapper<ScrapapplicationEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ScrapapplicationEntity> wrapper) {
        Page<ScrapapplicationEntity> page = baseMapper.selectPage(new Query<ScrapapplicationEntity>(params).getPage(),wrapper);
        Page<ScrapapplicationView> pageVo = (Page<ScrapapplicationView>)page.convert(ScrapapplicationView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ScrapapplicationVO> selectListVO(QueryWrapper<ScrapapplicationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ScrapapplicationVO selectVO(QueryWrapper<ScrapapplicationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ScrapapplicationView> selectListView(QueryWrapper<ScrapapplicationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ScrapapplicationView selectView(QueryWrapper<ScrapapplicationEntity> wrapper) {
        ScrapapplicationEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ScrapapplicationView(entity);
        } else {
            return null;
        }
	}


}
