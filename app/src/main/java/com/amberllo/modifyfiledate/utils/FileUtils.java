package com.amberllo.modifyfiledate.utils;

import android.os.Environment;
import android.text.TextUtils;

import java.io.File;

public class FileUtils {

    public void refreshList(String path) {

        if (FileUtils.isFileExist(path)) {

            //该目录是个文件
            File file = new File(path);
            File director = file.getParentFile();
//            setFolderName(director.getName());
//            setFileList(Arrays.asList(director.listFiles()));

        } else if (FileUtils.isFolderExist(path)) {

            //是目录路径
            File file = new File(path);
//            setFolderName(file.getName());
//            setFileList(Arrays.asList(file.listFiles()));
        } else {

        }
    }


    /**
     * Indicates if this file represents MigrationHelper file on the underlying file system.
     *
     * @param filePath 文件路径
     * @return 是否存在文件
     */
    public static boolean isFileExist(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }

        File file = new File(filePath);
        return (file.exists() && file.isFile());
    }

    /**
     * Indicates if this file represents MigrationHelper directory on the underlying file
     * system.
     *
     * @param directoryPath 文件夹路径
     * @return 文件夹是否存在
     */
    public static boolean isFolderExist(String directoryPath) {
        if (TextUtils.isEmpty(directoryPath)) {
            return false;
        }

        File dire = new File(directoryPath);
        return (dire.exists() && dire.isDirectory());
    }

    public static String getSdCard() {
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }
}
