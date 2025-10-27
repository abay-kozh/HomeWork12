package kz.kaznu.abay;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {

        var file1 = new File("HelloWorld.txt");
        var file2 = new File("DesignedToWork.txt");

        String projectRoot = System.getProperty("user.dir");
        System.out.println("Корневой каталог проекта: " + projectRoot);

        //Вывод всех файлов
        System.out.println("Первый файл - " + file1.getName());
        System.out.println("Второй файл - " + file2.getName());

        //Вводим буфферезированную запись в файл для запроса на запись, выбора файла и саму запись
        Scanner scanner = new Scanner(System.in);
        System.out.println("Впишите название файла с которым хотите работать : ");
        String name = scanner.nextLine();

        if (!Objects.equals(name, "HelloWorld.txt") && !Objects.equals(name, "DesignedToWork.txt")){
            System.out.println("Данного файла нет в директории");
        }

        System.out.println("Введите текст которым хотите дополнить файл");
        String data = scanner.nextLine();
        try (BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(name))) {
            byte[] buffer = data.getBytes(StandardCharsets.UTF_8);
            for (int i = 0; i < buffer.length; i++) {
                out.write(buffer[i]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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
