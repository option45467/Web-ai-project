package com.batis.utils;

import com.aliyun.oss.OSS;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/**
 * 阿里云OSS工具类 - 简单上传
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AliOssUtil {

    private final OSS ossClient;
    private final OssConfig ossConfig;

    /**
     * 上传文件（从MultipartFile）
     * @param file 上传的文件
     * @param dir 存储目录（如：images/avatar/）
     * @return 文件访问URL
     */
    public String uploadFile(MultipartFile file, String dir) throws IOException {
        // 生成唯一文件名（防止覆盖）
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String objectName = dir + UUID.randomUUID().toString() + extension;

        return uploadToOss(objectName, file.getInputStream());
    }

    /**
     * 上传文件（从InputStream）
     * @param objectName OSS中的完整路径（含文件名）
     * @param inputStream 文件输入流
     * @return 文件访问URL
     */
    public String uploadToOss(String objectName, InputStream inputStream) {
        try {
            // 设置元数据
            ObjectMetadata metadata = new ObjectMetadata();
            metadata.setContentType(getContentType(objectName));

            // 创建上传请求
            PutObjectRequest request = new PutObjectRequest(
                    ossConfig.getBucketName(),
                    objectName,
                    inputStream,
                    metadata
            );

            // 执行上传
            PutObjectResult result = ossClient.putObject(request);

            // 构建访问URL
            String url = buildUrl(objectName);
            log.info("文件上传成功: {}, ETag: {}", url, result.getETag());

            return url;

        } catch (Exception e) {
            log.error("文件上传失败: {}", e.getMessage(), e);
            throw new RuntimeException("文件上传失败", e);
        }
    }

    /**
     * 删除文件
     * @param objectName OSS中的完整路径
     */
    public void deleteFile(String objectName) {
        try {
            ossClient.deleteObject(ossConfig.getBucketName(), objectName);
            log.info("文件删除成功: {}", objectName);
        } catch (Exception e) {
            log.error("文件删除失败: {}", e.getMessage(), e);
            throw new RuntimeException("文件删除失败", e);
        }
    }

    /**
     * 获取文件访问URL
     * @param objectName OSS中的完整路径
     * @return 访问URL
     */
    private String buildUrl(String objectName) {
        // https://bucket名称.endpoint/objectName
        String endpoint = ossConfig.getEndpoint();
        String domain = endpoint.substring(endpoint.lastIndexOf("/") + 1);
        return "https://" + ossConfig.getBucketName() + "." + domain + "/" + objectName;
    }

    /**
     * 根据文件名获取Content-Type
     */
    private String getContentType(String objectName) {
        if (objectName.endsWith(".jpg") || objectName.endsWith(".jpeg")) {
            return "image/jpeg";
        }
        if (objectName.endsWith(".png")) {
            return "image/png";
        }
        if (objectName.endsWith(".gif")) {
            return "image/gif";
        }
        if (objectName.endsWith(".pdf")) {
            return "application/pdf";
        }
        if (objectName.endsWith(".mp4")) {
            return "video/mp4";
        }
        return "application/octet-stream";
    }
}
