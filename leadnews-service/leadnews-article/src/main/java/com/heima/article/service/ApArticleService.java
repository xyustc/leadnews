package com.heima.article.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.article.dtos.ArticleDto;
import com.heima.model.article.dtos.ArticleHomeDto;
import com.heima.model.article.pojos.ApArticle;
import com.heima.model.common.dtos.ResponseResult;

public interface ApArticleService extends IService<ApArticle> {
    /**
     * 加载文章列表
     * @param type  类型(1加载更多，2加载最新)
     * @param dto   参数
     * @return  文章列表
     */
    ResponseResult load(Short type, ArticleHomeDto dto);

    /**
     * 保存app端相关文章
     * @param dto   文章数据
     * @return  返回结果
     */
    ResponseResult saveArticle(ArticleDto dto) ;

    /**
     * 加载文章列表
     * @param dto   首页文章加载参数
     * @param type  1 加载更多   2 加载最新
     * @param firstPage  true  是首页  false 非首页
     * @return  文章列表
     */
    public ResponseResult load2(ArticleHomeDto dto,Short type,boolean firstPage);
}
