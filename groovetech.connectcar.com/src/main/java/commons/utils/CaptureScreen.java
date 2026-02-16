package commons.utils;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import commons.start.LocalVariables;
import commons.start.StartParameters;

public class CaptureScreen {
    public static String capturePage(StartParameters sttp, LocalVariables lv) throws AWTException, IOException {

//Vem pra ca 

        //Capturar screenshot via Driver
        File scrFile = ((TakesScreenshot)sttp.getDriver()).getScreenshotAs( OutputType.FILE);
        // Now you can do whatever you need to do with it, for example copy somewhere
        FileUtils.copyFile(scrFile, new File(sttp.getDir2() + "/" +  "img1" + ".jpeg"));




        String pathEvidence = sttp.getDir2() + "/" + "img1" + ".jpeg";

        return pathEvidence;


        //Captura screenshot via ROBOT
       /* String format = "jpg";
        Robot robot = new Robot ();

        // Printa tela
        Rectangle screenRect = new Rectangle (Toolkit.getDefaultToolkit ().getScreenSize ());
        BufferedImage screenFullImage = robot.createScreenCapture (screenRect);



        BufferedImage novaImagem = new BufferedImage(600,400, screenFullImage.getType());
        Graphics2D g2d = novaImagem.createGraphics();
        g2d.drawImage(novaImagem, 0, 0, 600, 400, null);
        g2d.dispose();*/

       /* if (addCursor == true) {

            int x = MouseInfo.getPointerInfo().getLocation().x;
            int y = MouseInfo.getPointerInfo().getLocation().y;

            Image cursor = ImageIO.read(new File("C:\\Users\\rcosta\\Desktop\\indice.png"));

            Graphics2D graphics2D = screenFullImage.createGraphics();
            graphics2D.drawImage(cursor, x, y, 16, 16, null); // cursor.gif is
            // 16x16 size.
        }*/


        //  ImageIO.write (screenFullImage, format, new File (savePathEvidence + "/" + titlePage + ".jpg"));







    }







}
