package com.cloudvault;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.regions.Regions;

import java.io.File;

public class S3Service {

    private final AmazonS3 s3;
    private final String bucket;

    public S3Service(String bucket, String region) {
        this.bucket = bucket;
        this.s3 = AmazonS3ClientBuilder.standard()
                .withRegion(Regions.fromName(region))
                .build();
    }

    public void uploadFile(String key, String filePath) {
        s3.putObject(new PutObjectRequest(bucket, key, new File(filePath)));
        System.out.println("Uploaded to S3: " + key);
    }

    public void downloadFile(String key, String downloadPath) {
        s3.getObject(new GetObjectRequest(bucket, key), new File(downloadPath));
        System.out.println("Downloaded from S3: " + key);
    }

    public void deleteFile(String key) {
        s3.deleteObject(bucket, key);
        System.out.println("Deleted from S3: " + key);
    }
}
