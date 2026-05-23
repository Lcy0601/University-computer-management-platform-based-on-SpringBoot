package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.LaboratoryevaluationDao;
import com.yb.entity.LaboratoryevaluationEntity;
import com.yb.service.LaboratoryevaluationService;
import com.yb.entity.vo.LaboratoryevaluationVO;
import com.yb.entity.view.LaboratoryevaluationView;

@Service("laboratoryevaluationService")
public class LaboratoryevaluationServiceImpl extends ServiceImpl<LaboratoryevaluationDao, LaboratoryevaluationEntity> implements LaboratoryevaluationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LaboratoryevaluationEntity> page = baseMapper.selectPage(new Query<LaboratoryevaluationEntity>(params).getPage(),new QueryWrapper<LaboratoryevaluationEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<LaboratoryevaluationEntity> wrapper) {
        Page<LaboratoryevaluationEntity> page = baseMapper.selectPage(new Query<LaboratoryevaluationEntity>(params).getPage(),wrapper);
        Page<LaboratoryevaluationView> pageVo = (Page<LaboratoryevaluationView>)page.convert(LaboratoryevaluationView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<LaboratoryevaluationVO> selectListVO(QueryWrapper<LaboratoryevaluationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LaboratoryevaluationVO selectVO(QueryWrapper<LaboratoryevaluationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LaboratoryevaluationView> selectListView(QueryWrapper<LaboratoryevaluationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LaboratoryevaluationView selectView(QueryWrapper<LaboratoryevaluationEntity> wrapper) {
        LaboratoryevaluationEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new LaboratoryevaluationView(entity);
        } else {
            return null;
        }
	}


}
