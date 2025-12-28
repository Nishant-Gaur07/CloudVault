package com.cloudvault;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        DBService db = new DBService("jdbc:mysql://localhost:3306/cloud_vault", "root", "root@123");
        db.createTable();

        S3Service s3 = new S3Service("cloud-vault-nishant-2025", "us-east-1");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Upload File");
            System.out.println("2. Download File");
            System.out.println("3. Delete File");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("File path: ");
                    String uploadPath = sc.nextLine();
                    System.out.print("File name: ");
                    String uploadName = sc.nextLine();
                    s3.uploadFile(uploadName, uploadPath);
                    db.insertFile(uploadName, uploadName);
                    break;

                case 2:
                    System.out.print("File name: ");
                    String downloadName = sc.nextLine();
                    System.out.print("Download path: ");
                    String downloadPath = sc.nextLine();
                    String key = db.getS3Key(downloadName);
                    if (key != null) {
                        s3.downloadFile(key, downloadPath);
                    } else {
                        System.out.println("File not found in DB");
                    }
                    break;

                case 3:
                    System.out.print("File name: ");
                    String deleteName = sc.nextLine();
                    String deleteKey = db.getS3Key(deleteName);
                    if (deleteKey != null) {
                        s3.deleteFile(deleteKey);
                        db.deleteFile(deleteName);
                    } else {
                        System.out.println("File not found in DB");
                    }
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
