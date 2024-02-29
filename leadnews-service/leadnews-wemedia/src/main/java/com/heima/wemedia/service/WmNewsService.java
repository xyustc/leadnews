package com.heima.wemedia.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.wemedia.dtos.WmNewsDto;
import com.heima.model.wemedia.dtos.WmNewsPageReqDto;
import com.heima.model.wemedia.pojos.WmNews;

public interface WmNewsService extends IService<WmNews> {

    /**
     * 查询文章
     * @param dto   查询条件
     * @return  文章列表
     */
    public ResponseResult findAll(WmNewsPageReqDto dto);

    /**
     *  发布文章或保存草稿
     * @param dto   文章信息
     * @return  提交结果
     */
    public ResponseResult submitNews(WmNewsDto dto);

    /**
     * 删除文章
     * @param id  文章id
     * @return  删除结果
     */
    ResponseResult delNews(Integer id);

    /**
     * 文章上下架
     * @param dto   上下架条件
     * @return  上下架结果
     */
    ResponseResult downOrUp(WmNewsDto dto);

    /**
     * 根据id查询文章
     * @param id    文章id
     * @return  文章信息
     */
    ResponseResult findWmNewsById(Integer id);
}