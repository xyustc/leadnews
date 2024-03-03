package com.heima.common.constants;

public class ArticleConstants {
    public static final Short LOAD_TYPE_LOAD_MORE = 1;
    public static final Short LOAD_TYPE_LOAD_NEW = 2;
    public static final Short MAX_PAGE_SIZE = 50;
    public static final String DEFAULT_TAG = "__all__";

    // 文章同步到ES的topic
    public static final String ARTICLE_ES_SYNC_TOPIC = "article.es.sync.topic";
    // 文章权重
    public static final Integer HOT_ARTICLE_LIKE_WEIGHT = 3;
    public static final Integer HOT_ARTICLE_COMMENT_WEIGHT = 5;
    public static final Integer HOT_ARTICLE_COLLECTION_WEIGHT = 8;
    // 热点文章
    public static final String HOT_ARTICLE_FIRST_PAGE = "hot_article_first_page_";
}
