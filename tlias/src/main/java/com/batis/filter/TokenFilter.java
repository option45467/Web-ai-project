package com.batis.filter;

import com.batis.utils.CurrentHolder;
import com.batis.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
@Slf4j
@WebFilter(urlPatterns="/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request1=(HttpServletRequest) request;
        HttpServletResponse response1=(HttpServletResponse) response;
        String requestURI=request1.getRequestURI();

        // 放行登录请求和静态资源（HTML/JS/CSS/图片/lib目录）
        if (requestURI.contains("/login")
                || requestURI.endsWith(".html")
                || requestURI.endsWith(".js")
                || requestURI.endsWith(".css")
                || requestURI.endsWith(".png")
                || requestURI.endsWith(".jpg")
                || requestURI.endsWith(".ico")
                || requestURI.endsWith(".svg")
                || requestURI.contains("/lib/")) {
            log.info("静态资源或登录请求，放行: {}", requestURI);
            chain.doFilter(request1, response1);
            return;
        }

        String token=request1.getHeader("token");
        if(token == null || token.isEmpty()){
            log.info("令牌为空");
            response1.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        try{
           Claims claims=JwtUtils.parseToken(token);
           Integer empId=Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentLocal(empId);
           log.info("当前登录员工ID：{}",empId);
        }catch (Exception e){
            log.info("非法令牌");
            response1.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        log.info("令牌合法");
        chain.doFilter(request1,response1);
        CurrentHolder.remove();
    }
}
