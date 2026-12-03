package com.utility;

import org.junit.Assert;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileReadManager {
    private static FileInputStream fileInputStream;
    private static Properties properties;

    public static void setupProperty(){
        File file= new File("C:\\Users\\DELL\\IdeaProjects\\Cucumber_Project\\src\\main\\resources\\TestData.properties");
        try{
            fileInputStream=new FileInputStream(file);
            properties = new Properties();
            properties.load(fileInputStream);
        }catch (FileNotFoundException e){
            Assert.fail("error occured during file loading");
        } catch (IOException e) {
            Assert.fail("error occured during file reading");
        }
    }
    public static String getProperty(String key){
        setupProperty();
        String property = properties.getProperty(key);
        return property;
    }

    public static void main(String[] args) {
        System.out.println(getProperty("browser"));
        System.out.println(getProperty("url"));
        System.out.println((getProperty("username")));
        System.out.println((getProperty("password")));
        System.out.println((getProperty("title")));

    }
}
