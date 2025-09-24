package io.github.jakobschroll06;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.io.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String path = "OnceInALifetime.wav";
        //String path = "YellowCab.wav";
        PlayMusic(path);

        JOptionPane.showMessageDialog(null, "Stop Playing");
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

    }

    public static void PlayMusic(String location){

        try{
            File musicPath = new File(location);

            if (musicPath.exists()){
                AudioInputStream input = AudioSystem.getAudioInputStream(musicPath);
                Clip clip = AudioSystem.getClip();
                clip.open(input);
                clip.start();
            }
            else {
                System.out.println("Can't find file");
            }
        }
        catch (Exception e) {
            System.out.println(e + " Catch");
        }
    }

}

