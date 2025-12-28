package com.cloudvault;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        DBService db = new DBService(
                "jdbc:mysql://localhost:3306/cloud_vault",
                "clouduser",
                "cloud@123"
        );
        db.createTable();

        S3Service s3 = new S3Service(
                "cloud-vault-nishant-2025",
                "us-east-1"
        );

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Upload  2.Download  3.Delete  4.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> {
                    System.out.print("File path: ");
                    String path = sc.nextLine();
                    System.out.print("File name(key): ");
                    String name = sc.nextLine();
                    s3.uploadFile(name, path);
                    db.insertFile(name, name);
                }
                case 2 -> {
                    System.out.print("File name: ");
                    String name = sc.nextLine();
                    System.out.print("Download path: ");
                    String path = sc.nextLine();
                    String key = db.getS3Key(name);
                    if (key != null) s3.downloadFile(key, path);
                    else System.out.println("Not found in DB");
                }
                case 3 -> {
                    System.out.print("File name: ");
                    String name = sc.nextLine();
                    String key = db.getS3Key(name);
                    if (key != null) {
                        s3.deleteFile(key);
                        db.deleteFile(name);
                    } else System.out.println("Not found in DB");
                }
                case 4 -> System.exit(0);
            }
        }
    }
}
