package commons.browser;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;

public class playTransformationSound {

    public static void playTransformationSound() {
        try {
            // Caminho para o seu arquivo de som
            File soundFile = new File("src/main/resources/compileTransformers.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            
            clip.setMicrosecondPosition(83000000);
         // Define o início para 1 minuto e 23 segundos (83 milhões de microssegundos)
            clip.start();
            
            // Opcional: imprimir uma mensagem estilizada no console
            System.out.println("-----------------------------------------");
            System.out.println("🤖 AUTOBOTS, ROLL OUT! (Iniciando Robô...)");
            System.out.println("-----------------------------------------");
            
            // Se você quiser que o código espere o som terminar antes de abrir o browser:
            // Thread.sleep(clip.getMicrosecondLength() / 1000);
            
        } catch (Exception e) {
            System.err.println("Erro ao reproduzir áudio: " + e.getMessage());
        }
    }
}