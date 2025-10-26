package kz.kaznu.abay;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class MainApplication {
    public static void main(String[] args) {

        var file1 = new File("HelloWorld.txt");
        var file2 = new File("DesignedToWork.txt");

        //Вывод всех файлов
        System.out.println();
//        try (BufferedInputStream in1 = new BufferedInputStream(new FileInputStream("HelloWorld.txt"));
//             BufferedInputStream in2 = new BufferedInputStream(new FileInputStream("DesignedToWork.txt"))) {
//
//            int b = in2.read();
//            while (b != -1) {
//                System.out.println((char) b);
//                b = in1.read();
//            }
//
//            int a = in1.read();
//            while (a != -1) {
//                System.out.println((char) a);
//                a = in1.read();
//            }
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
    }
}
