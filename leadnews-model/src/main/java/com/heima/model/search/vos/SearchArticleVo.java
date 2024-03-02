package com.heima.model.search.vos;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "搜索结果", description = "搜索结果")
public class SearchArticleVo {

    // 文章id
    @ApiModelProperty("文章id")
    private Long id;
    // 文章标题
    @ApiModelProperty("文章标题")
    private String title;
    // 文章发布时间
    @ApiModelProperty("文章发布时间")
    private Date publishTime;
    // 文章布局
    @ApiModelProperty("文章布局")
    private Integer layout;
    // 封面
    @ApiModelProperty("封面")
    private String images;
    // 作者id
    @ApiModelProperty("作者id")
    private Long authorId;
    // 作者名词
    @ApiModelProperty("作者名词")
    private String authorName;
    //静态url
    @ApiModelProperty("静态url")
    private String staticUrl;
    //文章内容
    @ApiModelProperty("文章内容")
    private String content;

}