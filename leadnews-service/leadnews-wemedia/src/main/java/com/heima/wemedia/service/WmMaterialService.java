package com.heima.wemedia.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.wemedia.dtos.WmMaterialDto;
import com.heima.model.wemedia.pojos.WmMaterial;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface WmMaterialService extends IService<WmMaterial> {

    /**
     * 图片上传
     * @param multipartFile 图片文件
     * @return  ResponseResult
     */
    public ResponseResult uploadPicture(MultipartFile multipartFile);

    /**
     * 素材列表查询
     * @param dto   查询条件
     * @return  素材列表
     */
    public ResponseResult findList(WmMaterialDto dto);

    /**
     * 删除素材
     * @param id   删除条件
     * @return  删除结果
     */
    ResponseResult delPicture(Integer id);

    /**
     * 收藏素材
     * @param id   收藏条件
     * @return  收藏结果
     */
    ResponseResult collectMaterial(Integer id);

    /**
     * 取消收藏素材
     * @param id   取消收藏条件
     * @return  取消收藏结果
     */
    ResponseResult cancelCollectMaterial(Integer id);
}
