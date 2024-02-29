package com.heima.model.article.dtos;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "首页文章加载参数封装", description = "首页文章加载参数封装")
public class ArticleHomeDto {

    // 最大时间
    @ApiModelProperty(value = "加载时间", required = true)
    Date maxBehotTime;
    // 最小时间
    @ApiModelProperty(value = "加载时间", required = true)
    Date minBehotTime;
    // 分页size
    @ApiModelProperty(value = "分页size", required = true)
    Integer size;
    // 频道ID
    @ApiModelProperty(value = "频道ID", required = true)
    String tag;
}