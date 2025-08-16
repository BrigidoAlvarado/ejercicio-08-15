package com.archivos.services;

import com.archivos.models.VideoGame;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VideoGameService {

    private List<VideoGame> videogames;
    private final String filePath;

    public VideoGameService(String filePath){
        this.filePath = filePath + File.separatorChar + "list.ba";
        videogames = new ArrayList<>();
    }

    private void saveInFile(){
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream( new FileOutputStream(filePath))){

            objectOutputStream.writeObject(videogames);

        } catch (IOException e){
            System.out.println("Error saving videogames : " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private List<VideoGame> returnVideogameList(Object object){

        if(! (object instanceof List<?>)) return null;
        final List<?> list = (List<?>) object;
        for(Object item : list){
           if(item instanceof VideoGame) return null;
       }
        return (List<VideoGame>) list;
    }

    private void loadData(){
        final File file = new File(filePath);
        if (file.exists()){
            try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file))){
                final Object object = objectInputStream.readObject();
                final List<VideoGame> list = (List<VideoGame>) object;

                if(list == null){
                    System.out.println("Not is a videogame list");
                    return;
                }
                this.videogames = list;
                System.out.println("Data loaded successfully");

            }catch (IOException | ClassNotFoundException e){
                System.out.println("Error loading videogames : " + e.getMessage());
            }
        }
    }
}
