package com.heima.wemedia.interceptor;

import com.heima.model.wemedia.pojos.WmUser;
import com.heima.utils.thread.WmThreadLocalUtil;
import io.micrometer.core.lang.NonNullApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Optional;

@Slf4j
public class WmTokenInterceptor implements HandlerInterceptor {



    /**
     * 得到header中的信息,如果有就存入threadlocal中
     * @param request   请求
     * @param response  响应
     * @param handler   处理器
     * @return  是否通过
     * @throws Exception    异常
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // TODO: 更改为动态获取userID
        //得到header中的信息,如果有就存入threadlocal中
//        String userId = request.getHeader("userId");
//        // 这种简单场景可以使用if (value != null) {} else {}，但是更推荐使用Optional，java8引入的更安全处理空指针的方式
//        Optional<String> optional = Optional.ofNullable(userId);
//        if(optional.isPresent()){
//            //把用户id存入threadlocal中
//            WmUser wmUser = new WmUser();
//            wmUser.setId(Integer.valueOf(userId));
//            WmThreadLocalUtil.setUser(wmUser);
//            log.info("wmTokenFilter设置用户信息到threadlocal中...");
//        }
        // 流式编程
//        optional.ifPresent(id -> {
//            WmUser wmUser = new WmUser();
//            wmUser.setId(Integer.valueOf(id));
//            WmThreadLocalUtil.setUser(wmUser);
//            log.info("wmTokenFilter设置用户信息到threadlocal中...");
//        });
//        return true;
        WmUser wmUser = new WmUser();
        wmUser.setId(1102);
        WmThreadLocalUtil.setUser(wmUser);
        return true;
    }

    /**
     * 清理threadlocal
     * @param request   请求
     * @param response  响应
     * @param handler   处理器
     * @param modelAndView  视图
     * @throws Exception    异常
     */
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        log.info("清理threadlocal...");
        WmThreadLocalUtil.clear();
    }

}