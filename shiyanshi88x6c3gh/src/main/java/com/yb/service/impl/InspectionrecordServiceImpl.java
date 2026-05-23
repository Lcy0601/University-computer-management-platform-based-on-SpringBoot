package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.InspectionrecordDao;
import com.yb.entity.InspectionrecordEntity;
import com.yb.service.InspectionrecordService;
import com.yb.entity.vo.InspectionrecordVO;
import com.yb.entity.view.InspectionrecordView;

@Service("inspectionrecordService")
public class InspectionrecordServiceImpl extends ServiceImpl<InspectionrecordDao, InspectionrecordEntity> implements InspectionrecordService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<InspectionrecordEntity> page = baseMapper.selectPage(new Query<InspectionrecordEntity>(params).getPage(),new QueryWrapper<InspectionrecordEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<InspectionrecordEntity> wrapper) {
        Page<InspectionrecordEntity> page = baseMapper.selectPage(new Query<InspectionrecordEntity>(params).getPage(),wrapper);
        Page<InspectionrecordView> pageVo = (Page<InspectionrecordView>)page.convert(InspectionrecordView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<InspectionrecordVO> selectListVO(QueryWrapper<InspectionrecordEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public InspectionrecordVO selectVO(QueryWrapper<InspectionrecordEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<InspectionrecordView> selectListView(QueryWrapper<InspectionrecordEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public InspectionrecordView selectView(QueryWrapper<InspectionrecordEntity> wrapper) {
        InspectionrecordEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new InspectionrecordView(entity);
        } else {
            return null;
        }
	}


}
