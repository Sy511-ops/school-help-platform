package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.QiuzhuleixingEntity;
import com.entity.view.QiuzhuleixingView;

import com.service.QiuzhuleixingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 求助类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-01 16:29:03
 */
@RestController
@RequestMapping("/qiuzhuleixing")
public class QiuzhuleixingController {
    @Autowired
    private QiuzhuleixingService qiuzhuleixingService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QiuzhuleixingEntity qiuzhuleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QiuzhuleixingEntity> ew = new EntityWrapper<QiuzhuleixingEntity>();


        //查询结果
		PageUtils page = qiuzhuleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiuzhuleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,QiuzhuleixingEntity qiuzhuleixing, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QiuzhuleixingEntity> ew = new EntityWrapper<QiuzhuleixingEntity>();

        //查询结果
		PageUtils page = qiuzhuleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qiuzhuleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QiuzhuleixingEntity qiuzhuleixing){
       	EntityWrapper<QiuzhuleixingEntity> ew = new EntityWrapper<QiuzhuleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( qiuzhuleixing, "qiuzhuleixing")); 
        return R.ok().put("data", qiuzhuleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QiuzhuleixingEntity qiuzhuleixing){
        EntityWrapper< QiuzhuleixingEntity> ew = new EntityWrapper< QiuzhuleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( qiuzhuleixing, "qiuzhuleixing")); 
		QiuzhuleixingView qiuzhuleixingView =  qiuzhuleixingService.selectView(ew);
		return R.ok("查询求助类型成功").put("data", qiuzhuleixingView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QiuzhuleixingEntity qiuzhuleixing = qiuzhuleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qiuzhuleixing,deSens);
        return R.ok().put("data", qiuzhuleixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QiuzhuleixingEntity qiuzhuleixing = qiuzhuleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qiuzhuleixing,deSens);
        return R.ok().put("data", qiuzhuleixing);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增求助类型") 
    public R save(@RequestBody QiuzhuleixingEntity qiuzhuleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiuzhuleixing);
        qiuzhuleixingService.insert(qiuzhuleixing);
        return R.ok().put("data",qiuzhuleixing.getId());
    }
    
    /**
     * 前台保存
     */
    @SysLog("新增求助类型")
    @RequestMapping("/add")
    public R add(@RequestBody QiuzhuleixingEntity qiuzhuleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiuzhuleixing);
        qiuzhuleixingService.insert(qiuzhuleixing);
        return R.ok().put("data",qiuzhuleixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改求助类型")
    public R update(@RequestBody QiuzhuleixingEntity qiuzhuleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qiuzhuleixing);
        //全部更新
        qiuzhuleixingService.updateById(qiuzhuleixing);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除求助类型")
    public R delete(@RequestBody Long[] ids){
        qiuzhuleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
