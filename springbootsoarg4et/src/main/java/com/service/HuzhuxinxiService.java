package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HuzhuxinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HuzhuxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HuzhuxinxiView;


/**
 * 互助信息
 *
 * @author 
 * @email 
 * @date 2025-05-01 16:29:03
 */
public interface HuzhuxinxiService extends IService<HuzhuxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuzhuxinxiVO> selectListVO(Wrapper<HuzhuxinxiEntity> wrapper);
   	
   	HuzhuxinxiVO selectVO(@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);
   	
   	List<HuzhuxinxiView> selectListView(Wrapper<HuzhuxinxiEntity> wrapper);
   	
   	HuzhuxinxiView selectView(@Param("ew") Wrapper<HuzhuxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuzhuxinxiEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<HuzhuxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<HuzhuxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<HuzhuxinxiEntity> wrapper);



}

