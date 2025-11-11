/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Service
 *  org.springframework.web.multipart.MultipartFile
 *  software.amazon.awssdk.auth.credentials.AwsBasicCredentials
 *  software.amazon.awssdk.auth.credentials.AwsCredentials
 *  software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
 *  software.amazon.awssdk.auth.credentials.StaticCredentialsProvider
 *  software.amazon.awssdk.core.sync.RequestBody
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.s3.S3Client
 *  software.amazon.awssdk.services.s3.S3ClientBuilder
 *  software.amazon.awssdk.services.s3.model.DeleteObjectRequest
 *  software.amazon.awssdk.services.s3.model.PutObjectRequest
 */
package com.bancoldex.cobrojuridico.infrastructure.services;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3ClientBuilder;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
public class S3Service {
    private static final Logger LOG = LoggerFactory.getLogger(S3Service.class);
    private final S3Client s3Client;
    private final String bucketName;
    private final Region region;

    public S3Service(@Value(value="${aws.s3.access-key}") String accessKey, @Value(value="${aws.s3.secret-key}") String secretKey, @Value(value="${aws.s3.region}") String regionName, @Value(value="${aws.s3.bucket}") String bucketName) {
        this.bucketName = bucketName;
        this.region = Region.of((String)regionName);
        this.s3Client = (S3Client)((S3ClientBuilder)((S3ClientBuilder)S3Client.builder().region(this.region)).credentialsProvider((AwsCredentialsProvider)StaticCredentialsProvider.create((AwsCredentials)AwsBasicCredentials.create((String)accessKey, (String)secretKey)))).build();
        LOG.info("S3Service inicializado - Bucket: {}, Region: {}", (Object)bucketName, (Object)regionName);
    }

    public String uploadFile(MultipartFile file, String folder) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("El archivo no puede estar vac\u00edo");
        }
        String fileName = this.generateUniqueFileName(file.getOriginalFilename());
        String objectKey = folder + "/" + fileName;
        try {
            PutObjectRequest request = (PutObjectRequest)PutObjectRequest.builder().bucket(this.bucketName).key(objectKey).contentType(file.getContentType()).build();
            this.s3Client.putObject(request, RequestBody.fromInputStream((InputStream)file.getInputStream(), (long)file.getSize()));
            LOG.info("Archivo subido exitosamente a S3: {}", (Object)objectKey);
            return String.format("https://%s.s3.%s.amazonaws.com/%s", this.bucketName, this.region.id(), objectKey);
        }
        catch (Exception e) {
            LOG.error("Error al subir archivo a S3: {}", (Object)e.getMessage(), (Object)e);
            throw new RuntimeException("Error al subir archivo a S3: " + e.getMessage());
        }
    }

    public void deleteFile(String objectKey) {
        try {
            DeleteObjectRequest deleteRequest = (DeleteObjectRequest)DeleteObjectRequest.builder().bucket(this.bucketName).key(objectKey).build();
            this.s3Client.deleteObject(deleteRequest);
            LOG.info("Archivo eliminado de S3: {}", (Object)objectKey);
        }
        catch (Exception e) {
            LOG.error("Error al eliminar archivo de S3: {}", (Object)e.getMessage(), (Object)e);
            throw new RuntimeException("Error al eliminar archivo de S3: " + e.getMessage());
        }
    }

    public String extractObjectKeyFromUrl(String s3Url) {
        if (s3Url == null || !s3Url.contains("amazonaws.com/")) {
            return null;
        }
        return s3Url.substring(s3Url.indexOf("amazonaws.com/") + 14);
    }

    private String generateUniqueFileName(String originalFileName) {
        if (originalFileName == null) {
            return UUID.randomUUID().toString();
        }
        String extension = "";
        int lastDotIndex = originalFileName.lastIndexOf(46);
        if (lastDotIndex > 0) {
            extension = originalFileName.substring(lastDotIndex);
        }
        return UUID.randomUUID().toString() + extension;
    }
}

