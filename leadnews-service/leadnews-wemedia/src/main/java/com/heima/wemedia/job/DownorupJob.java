package com.heima.wemedia.job;

import com.heima.wemedia.service.WmNewsTaskService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DownorupJob {

    @Autowired
    private WmNewsTaskService wmNewsTaskService;

    @XxlJob("downOrUpJob")
    public void handle(){
        log.info("自媒体文章审核调度任务开始执行...");
        wmNewsTaskService.scanNewsByTask();
        log.info("自媒体文章审核调度任务结束...");
    }
}
