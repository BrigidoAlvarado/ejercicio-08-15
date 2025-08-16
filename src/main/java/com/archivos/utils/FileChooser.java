package com.archivos.utils;

import javax.swing.*;
import java.io.File;

public class FileChooser {

    private final static JFileChooser fileChooser = new JFileChooser();

    static {
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        fileChooser.setDialogTitle("Choose a directory");
    }

    public static String selectionPath(){
        final int result = fileChooser.showOpenDialog(null);
        if(result == JFileChooser.APPROVE_OPTION){
            final File file = fileChooser.getSelectedFile();
            final String path = file.getAbsolutePath();
            System.out.println("Selected file: " + path);
            return path;
        } else {
            System.out.println("Action cancelled");
            return null;
        }
    }
}