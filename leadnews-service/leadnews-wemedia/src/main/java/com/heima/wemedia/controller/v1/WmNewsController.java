package com.heima.wemedia.controller.v1;

import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.wemedia.dtos.WmNewsDto;
import com.heima.model.wemedia.dtos.WmNewsPageReqDto;
import com.heima.wemedia.service.WmNewsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/news")
@Api(value = "自媒体文章管理", tags = "自媒体文章管理")
public class WmNewsController {


    @Autowired
    private WmNewsService wmNewsService;

    /**
     * 查询自媒体文章列表
     * @param dto   查询条件
     * @return  文章列表
     */
    @PostMapping("/list")
    @ApiOperation("查询自媒体文章列表")
    public ResponseResult findAll(@RequestBody WmNewsPageReqDto dto){
        return wmNewsService.findAll(dto);
    }

    /**
     * 提交文章
     * @param dto   文章信息
     * @return  提交结果
     */
    @PostMapping("/submit")
    @ApiOperation("提交文章")
    public ResponseResult submitNews(@RequestBody WmNewsDto dto){
        return  wmNewsService.submitNews(dto);
    }

    /**
     * 删除文章
     * @param id  文章id
     * @return  删除结果
     */
    @GetMapping("/del_news/{id}")
    @ApiOperation("删除文章")
    public ResponseResult delNews(@PathVariable("id") Integer id){
        return wmNewsService.delNews(id);
    }

    /**
     * 文章上下架
     * @param dto   上下架条件
     * @return  上下架结果
     */
    @PostMapping("/down_or_up")
    @ApiOperation("文章上下架")
    public ResponseResult downOrUp(@RequestBody WmNewsDto dto){
        System.out.println("downOrUp");
        return wmNewsService.downOrUp(dto);
    }

    /**
     * 根据id查看文章详情
     * @param id  文章id
     * @return  文章信息
     */
    @GetMapping("/one/{id}")
    @ApiOperation("根据id查看文章详情")
    public ResponseResult findWmNewsById(@PathVariable("id") Integer id){
        return wmNewsService.findWmNewsById(id);
    }

}