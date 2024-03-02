package com.heima.model.article.dtos;

import com.heima.model.article.pojos.ApArticle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "文章信息", description = "文章信息")
public class ArticleDto  extends ApArticle {
    /**
     * 文章内容
     */
    @ApiModelProperty("文章内容")
    private String content;
}