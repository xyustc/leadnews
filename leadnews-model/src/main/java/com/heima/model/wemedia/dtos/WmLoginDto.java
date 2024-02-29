package com.heima.model.wemedia.dtos;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "WmLoginDto", description = "自媒体用户登录数据传输对象")
public class WmLoginDto {

    /**
     * 用户名
     */
    @ApiModelProperty("用户名")
    private String name;
    /**
     * 密码
     */
    @ApiModelProperty("密码")
    private String password;
}
