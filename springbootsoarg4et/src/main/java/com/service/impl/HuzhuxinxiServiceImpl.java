package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.HuzhuxinxiDao;
import com.entity.HuzhuxinxiEntity;
import com.service.HuzhuxinxiService;
import com.entity.vo.HuzhuxinxiVO;
import com.entity.view.HuzhuxinxiView;

@Service("huzhuxinxiService")
public class HuzhuxinxiServiceImpl extends ServiceImpl<HuzhuxinxiDao, HuzhuxinxiEntity> implements HuzhuxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuzhuxinxiEntity> page = this.selectPage(
                new Query<HuzhuxinxiEntity>(params).getPage(),
                new EntityWrapper<HuzhuxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuzhuxinxiEntity> wrapper) {
		  Page<HuzhuxinxiView> page =new Query<HuzhuxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<HuzhuxinxiVO> selectListVO(Wrapper<HuzhuxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HuzhuxinxiVO selectVO(Wrapper<HuzhuxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HuzhuxinxiView> selectListView(Wrapper<HuzhuxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuzhuxinxiView selectView(Wrapper<HuzhuxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<HuzhuxinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<HuzhuxinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<HuzhuxinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
