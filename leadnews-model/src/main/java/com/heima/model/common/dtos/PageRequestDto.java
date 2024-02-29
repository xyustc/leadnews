package com.heima.model.common.dtos;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Data
@Slf4j
@ApiModel(value = "PageRequestDto", description = "分页查询数据传输对象")
public class PageRequestDto {

    // 分页大小
    @ApiModelProperty("分页大小")
    protected Integer size;
    // 当前页
    @ApiModelProperty("当前页")
    protected Integer page;

    /**
     * 检查参数
     */
    public void checkParam() {
        if (this.page == null || this.page < 0) {
            setPage(1);
        }
        if (this.size == null || this.size < 0 || this.size > 100) {
            setSize(10);
        }
    }
}
