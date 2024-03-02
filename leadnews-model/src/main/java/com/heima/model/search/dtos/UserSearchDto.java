package com.heima.model.search.dtos;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;


@Data
@ApiModel(value = "用户搜索文章对象", description = "用户搜索文章对象")
public class UserSearchDto {

    /**
     * 搜索关键字
     */
    @ApiModelProperty("搜索关键字")
    String searchWords;
    /**
     * 当前页
     */
    @ApiModelProperty("当前页")
    int pageNum;
    /**
     * 分页条数
     */
    @ApiModelProperty("分页条数")
    int pageSize;
    /**
     * 最小时间
     */
    @ApiModelProperty("最小时间")
    Date minBehotTime;

    public int getFromIndex(){
        if(this.pageNum<1)return 0;
        if(this.pageSize<1) this.pageSize = 10;
        return this.pageSize * (pageNum-1);
    }
}