package com.heima.wemedia.controller.v1;

import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.wemedia.dtos.WmMaterialDto;
import com.heima.wemedia.service.WmMaterialService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/material")
@Api(value = "素材管理", tags = "素材管理")
public class WmMaterialController {

    @Autowired
    private WmMaterialService wmMaterialService;

    /**
     * 上传图片
     * @param multipartFile 图片文件
     * @return  上传结果
     */
    @ApiOperation("上传图片")
    @PostMapping("/upload_picture")
    public ResponseResult uploadPicture(MultipartFile multipartFile){
        return wmMaterialService.uploadPicture(multipartFile);
    }

    /**
     * 查询素材列表
     * @param dto   查询条件
     * @return  素材列表
     */
    @ApiOperation("查询素材列表")
    @PostMapping("/list")
    public ResponseResult findList(@RequestBody WmMaterialDto dto){
        return wmMaterialService.findList(dto);
    }

    /**
     * 删除素材
     * @param id   删除条件
     * @return  删除结果
     */
    @ApiOperation("删除素材")
    @GetMapping("/del_picture/{id}")
    public ResponseResult delPicture(@PathVariable("id") Integer id){
        return wmMaterialService.delPicture(id);
    }

    /**
     * 收藏素材
     * @param id   收藏条件
     * @return  收藏结果
     */
    @ApiOperation("收藏素材")
    @GetMapping("/collect/{id}")
    public ResponseResult collectMaterial(@PathVariable("id") Integer id){
        return wmMaterialService.collectMaterial(id);
    }

    /**
     * 取消收藏素材
     * @param id   取消收藏条件
     * @return  取消收藏结果
     */
    @ApiOperation("取消收藏素材")
    @GetMapping("/cancel_collect/{id}")
    public ResponseResult cancelCollectMaterial(@PathVariable("id") Integer id){
        return wmMaterialService.cancelCollectMaterial(id);
    }

}