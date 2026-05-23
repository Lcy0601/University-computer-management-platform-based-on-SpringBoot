package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscusslaboratoryDao;
import com.yb.entity.DiscusslaboratoryEntity;
import com.yb.service.DiscusslaboratoryService;
import com.yb.entity.vo.DiscusslaboratoryVO;
import com.yb.entity.view.DiscusslaboratoryView;

@Service("discusslaboratoryService")
public class DiscusslaboratoryServiceImpl extends ServiceImpl<DiscusslaboratoryDao, DiscusslaboratoryEntity> implements DiscusslaboratoryService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusslaboratoryEntity> page = baseMapper.selectPage(new Query<DiscusslaboratoryEntity>(params).getPage(),new QueryWrapper<DiscusslaboratoryEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscusslaboratoryEntity> wrapper) {
        Page<DiscusslaboratoryEntity> page = baseMapper.selectPage(new Query<DiscusslaboratoryEntity>(params).getPage(),wrapper);
        Page<DiscusslaboratoryView> pageVo = (Page<DiscusslaboratoryView>)page.convert(DiscusslaboratoryView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscusslaboratoryVO> selectListVO(QueryWrapper<DiscusslaboratoryEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusslaboratoryVO selectVO(QueryWrapper<DiscusslaboratoryEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusslaboratoryView> selectListView(QueryWrapper<DiscusslaboratoryEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusslaboratoryView selectView(QueryWrapper<DiscusslaboratoryEntity> wrapper) {
        DiscusslaboratoryEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscusslaboratoryView(entity);
        } else {
            return null;
        }
	}


}
