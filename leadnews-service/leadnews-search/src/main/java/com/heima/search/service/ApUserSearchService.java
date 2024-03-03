package com.heima.search.service;

import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.search.dtos.HistorySearchDto;

public interface ApUserSearchService {

    /**
     * 保存用户搜索历史记录
     * @param keyword   搜索关键词
     * @param userId    用户ID
     */
    public void insert(String keyword,Integer userId);

    /**
     * 查询搜索历史
     * @return    返回结果
     */
    ResponseResult findUserSearch();

    /**
     删除搜索历史
     @param historySearchDto    搜索历史dto
     @return    返回结果
     */
    ResponseResult delUserSearch(HistorySearchDto historySearchDto);
}