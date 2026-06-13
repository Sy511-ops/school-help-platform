package com.dao;

import com.entity.HuzhuxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HuzhuxinxiVO;
import com.entity.view.HuzhuxinxiView;


/**
 * 互助信息
 * 
 * @author 
 * @email 
 * @date 2025-05-01 16:29:03
 */
public interface HuzhuxinxiDao extends BaseMapper<HuzhuxinxiEntity> {
	
	List<HuzhuxinxiVO> selectListVO(@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);
	
	HuzhuxinxiVO selectVO(@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);
	
	List<HuzhuxinxiView> selectListView(@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);

	List<HuzhuxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);

	
	HuzhuxinxiView selectView(@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);



}
