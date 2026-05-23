package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.LaboratoryDao;
import com.yb.entity.LaboratoryEntity;
import com.yb.service.LaboratoryService;
import com.yb.entity.vo.LaboratoryVO;
import com.yb.entity.view.LaboratoryView;

@Service("laboratoryService")
public class LaboratoryServiceImpl extends ServiceImpl<LaboratoryDao, LaboratoryEntity> implements LaboratoryService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LaboratoryEntity> page = baseMapper.selectPage(new Query<LaboratoryEntity>(params).getPage(),new QueryWrapper<LaboratoryEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<LaboratoryEntity> wrapper) {
        Page<LaboratoryEntity> page = baseMapper.selectPage(new Query<LaboratoryEntity>(params).getPage(),wrapper);
        Page<LaboratoryView> pageVo = (Page<LaboratoryView>)page.convert(LaboratoryView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<LaboratoryVO> selectListVO(QueryWrapper<LaboratoryEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LaboratoryVO selectVO(QueryWrapper<LaboratoryEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LaboratoryView> selectListView(QueryWrapper<LaboratoryEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LaboratoryView selectView(QueryWrapper<LaboratoryEntity> wrapper) {
        LaboratoryEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new LaboratoryView(entity);
        } else {
            return null;
        }
	}


}
