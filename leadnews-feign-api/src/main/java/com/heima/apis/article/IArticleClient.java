package com.heima.apis.article;

import com.heima.apis.article.fallback.IArticleClientFallback;
import com.heima.model.article.dtos.ArticleDto;
import com.heima.model.common.dtos.ResponseResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



// 通过FeignClient注解来指定调用的服务名称,value和name属性是一样的
// 通过value属性指定调用的服务名称，这个名称是在nacos中注册的服务名称
@FeignClient(value = "leadnews-article", fallback = IArticleClientFallback.class)
@Primary    //优先使用
public interface IArticleClient {

    @PostMapping("/api/v1/article/save")
    public ResponseResult saveArticle(@RequestBody ArticleDto dto) ;
}