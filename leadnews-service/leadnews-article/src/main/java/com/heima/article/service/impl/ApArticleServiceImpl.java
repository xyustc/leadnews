package com.heima.article.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heima.article.mapper.ApArticleMapper;
import com.heima.article.service.ApArticleService;
import com.heima.common.constants.ArticleConstants;
import com.heima.model.article.dtos.ArticleHomeDto;
import com.heima.model.article.pojos.ApArticle;
import com.heima.model.common.dtos.ResponseResult;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
@Slf4j
public class ApArticleServiceImpl extends ServiceImpl<ApArticleMapper, ApArticle> implements ApArticleService {

    @Autowired
    private ApArticleMapper apArticleMapper;

    /**
     * 加载文章列表
     *
     * @param type 类型(1加载更多，2加载最新)
     * @param dto  参数
     * @return 文章列表
     */
    @Override
    public ResponseResult load(Short type, ArticleHomeDto dto) {
        //校验每页数据大小参数
        Integer size = dto.getSize();
        if (size == null || size <= 0){
            size = 10;
        }
        size = Math.min(size, ArticleConstants.MAX_PAGE_SIZE);
        dto.setSize(size);
        //校验类型参数
        if (!type.equals(ArticleConstants.LOAD_TYPE_LOAD_MORE) && !type.equals(ArticleConstants.LOAD_TYPE_LOAD_NEW)){
            type = ArticleConstants.LOAD_TYPE_LOAD_MORE;
        }
        //校验文章频道
        if (StringUtils.isEmpty(dto.getTag())){ //既检查字符串为空又检查长度是否为0
            dto.setTag(ArticleConstants.DEFAULT_TAG);
        }
        //校验时间参数
        if (dto.getMaxBehotTime() == null){
            dto.setMaxBehotTime(new Date());    //如果没有传入最大时间，就默认为当前时间
        }
        if (dto.getMinBehotTime() == null){
            dto.setMinBehotTime(new Date());    //如果没有传入最小时间，就默认为当前时间
        }

        //查询
        List<ApArticle> apArticles = apArticleMapper.loadArticleList(dto, type);
        ResponseResult responseResult = ResponseResult.okResult(apArticles);
        return responseResult;
    }
}
