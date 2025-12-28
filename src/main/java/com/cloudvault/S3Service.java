
package com.cloudvault;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.*;

import java.io.File;

public class S3Service {
    private final AmazonS3 s3;
    private final String bucketName;

    public S3Service(String bucketName, String region) {
        this.bucketName = bucketName;

        // Replace these with your actual access key and secret
        String accessKey = "YOUR_ACCESS_KEY";
        String secretKey = "YOUR_SECRET_KEY";

        BasicAWSCredentials creds = new BasicAWSCredentials(accessKey, secretKey);
        this.s3 = AmazonS3ClientBuilder.standard()
                .withRegion(Regions.fromName(region))
                .withCredentials(new AWSStaticCredentialsProvider(creds))
                .build();
    }

    public void uploadFile(String keyName, String filePath) {
        s3.putObject(new PutObjectRequest(bucketName, keyName, new File(filePath)));
        System.out.println("Uploaded: " + keyName);
    }

    public void downloadFile(String keyName, String downloadPath) {
        s3.getObject(new GetObjectRequest(bucketName, keyName), new File(downloadPath));
        System.out.println("Downloaded: " + keyName);
    }

    public void deleteFile(String keyName) {
        s3.deleteObject(bucketName, keyName);
        System.out.println("Deleted: " + keyName);
    }
}
