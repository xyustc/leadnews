package com.heima.article.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.heima.model.article.dtos.ArticleHomeDto;
import com.heima.model.article.pojos.ApArticle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface ApArticleMapper extends BaseMapper<ApArticle> {
    /**
     * 加载文章列表
     * @param dto   参数
     * @param type  类型(1加载更多，2加载最新)
     * @return  文章列表
     */
    public List<ApArticle> loadArticleList(@Param("dto") ArticleHomeDto dto, @Param("type") short type);

    /**
     * 查询最新日期内的文章
     * @param dayParam  日期参数
     * @return  文章列表
     */
    public List<ApArticle> findArticleListByLast5days(@Param("dayParam") Date dayParam);
}
