package com.batis.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT 令牌操作工具类
 * 用于生成和解析 JWT 令牌
 */
@Slf4j
public class JwtUtils {

    /**
     * 签名密钥（生产环境应从配置文件读取）
     * 要求：长度至少 256 位（32 字节）
     */
    private static final String SECRET = "tlias-project-secret-key-2024-springboot-jwt-utils";
    
    /**
     * 过期时间：12 小时（单位：毫秒）
     */
    private static final long EXPIRATION = 12 * 60 * 60 * 1000;  // 12小时
    
    /**
     * 生成签名密钥
     */
    private static SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }
    
    /**
     * 生成令牌（仅包含用户ID）
     * @param userId 用户ID
     * @return JWT 令牌字符串
     */
    public static String generateToken(Integer userId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        return generateToken(claims);
    }
    
    /**
     * 生成令牌（包含用户ID和用户名）
     * @param userId 用户ID
     * @param username 用户名
     * @return JWT 令牌字符串
     */
    public static String generateToken(Integer userId, String username) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("username", username);
        return generateToken(claims);
    }
    
    /**
     * 生成令牌（自定义载荷）
     * @param claims 自定义载荷数据
     * @return JWT 令牌字符串
     */
    public static String generateToken(Map<String, Object> claims) {
        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + EXPIRATION);
        
        String token = Jwts.builder()
                .claims(claims)                    // 设置自定义载荷
                .issuedAt(now)                     // 签发时间
                .expiration(expirationDate)        // 过期时间
                .signWith(getSigningKey())         // 签名
                .compact();
        
        log.info("生成JWT令牌成功，过期时间：{}", expirationDate);
        return token;
    }
    
    /**
     * 解析令牌，获取所有载荷数据
     * @param token JWT 令牌字符串
     * @return 解析后的 Claims 对象
     * @throws ExpiredJwtException 令牌已过期
     * @throws SignatureException 签名验证失败
     * @throws MalformedJwtException 令牌格式错误
     */
    public static Claims parseToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            
            log.info("解析JWT令牌成功，载荷：{}", claims);
            return claims;
        } catch (ExpiredJwtException e) {
            log.error("JWT令牌已过期: {}", e.getMessage());
            throw new RuntimeException("登录已过期，请重新登录", e);
        } catch (SignatureException e) {
            log.error("JWT签名验证失败: {}", e.getMessage());
            throw new RuntimeException("无效的令牌签名", e);
        } catch (MalformedJwtException e) {
            log.error("JWT令牌格式错误: {}", e.getMessage());
            throw new RuntimeException("无效的令牌格式", e);
        } catch (Exception e) {
            log.error("解析JWT令牌失败: {}", e.getMessage());
            throw new RuntimeException("令牌解析失败", e);
        }
    }
    
    /**
     * 从令牌中获取用户ID
     * @param token JWT 令牌字符串
     * @return 用户ID
     */
    public static Integer getUserId(String token) {
        Claims claims = parseToken(token);
        return claims.get("userId", Integer.class);
    }
    
    /**
     * 从令牌中获取用户名
     * @param token JWT 令牌字符串
     * @return 用户名
     */
    public static String getUsername(String token) {
        Claims claims = parseToken(token);
        return claims.get("username", String.class);
    }
    
    /**
     * 验证令牌是否有效（未过期且签名正确）
     * @param token JWT 令牌字符串
     * @return true-有效，false-无效
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * 检查令牌是否已过期
     * @param token JWT 令牌字符串
     * @return true-已过期，false-未过期
     */
    public static boolean isExpired(String token) {
        try {
            Claims claims = parseToken(token);
            return claims.getExpiration().before(new Date());
        } catch (ExpiredJwtException e) {
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * 获取令牌的过期时间
     * @param token JWT 令牌字符串
     * @return 过期时间
     */
    public static Date getExpirationDate(String token) {
        Claims claims = parseToken(token);
        return claims.getExpiration();
    }
}