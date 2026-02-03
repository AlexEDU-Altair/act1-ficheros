package controladores;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

public class Inicio {

	public static void main(String[] args) {
		
		try {
			
			Path textPath = Path.of("src/names.txt"); // Path where we store our student's info
			
			// We store all the lines of the txt into a list
			List<String> allStudents = Files.readAllLines(textPath);
			
			// Here we store the full names of all the students
			ArrayList<String> studentsNames = new ArrayList<String>();
			
			// We create an empty arraylist for the initials, which we'll need later on
			ArrayList<String> studentsInitials = new ArrayList<String>();
			
			ArrayList<String> studentsCicle = new ArrayList<String>();
			
			ArrayList<String> studentsCicleName = new ArrayList<String>();
			
			String academicPeriod = "25/26";
			
			/*
			 * We go line by line separating all the different information from our students,
			 * as well as getting their initials and saving them onto our arraylist "studentsInitials"
			 */
			for (String line : allStudents) {
				String[] studentInfo = line.toString().split(" ; ");
				
				studentsNames.add(studentInfo[0]); // Here we save the full names of each student
				
				studentsCicle.add(studentInfo[1]);
				
				studentsCicleName.add(studentInfo[2]);
				
				String[] studentsFullname = studentInfo[0].split(" ");
				
				String initials=""+studentsFullname[0].charAt(0)+
									studentsFullname[1].charAt(0)+
									studentsFullname[2].charAt(0);
				
				studentsInitials.add(initials); // Here we add them to the correspondent arraylist
				
			}
			
			String userDesktop = System.getProperty("user.home")+"/Desktop/CertificadosJava";
			
			int loopCounter = 0;
			
			for (String name : studentsNames) {
				
				BufferedImage pic = ImageIO.read(new File("src/Certificado.jpg")); // We read our base image
				
				// And create a g2d to modify and work with our base image, creating a new one which we'll later save
				Graphics2D g2d= pic.createGraphics();
				
				// We set the antialiasing
				g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
				
				// We set a font, type of font, and size
				Font fontName = new Font("Serif", Font.PLAIN, 40);
				Font fontCicle = new Font("Serif", Font.PLAIN, 24);
				g2d.setFont(fontName); // Apply changes to our working font
				g2d.setColor(Color.WHITE); // We set the color of our text to white
				
				FontMetrics fm = (g2d.getFontMetrics());
			
				int nameWidth = fm.stringWidth(name);
				
				int nameCenterX = 561-nameWidth+(nameWidth/2);
				int nameCenterY = 320;
				
				g2d.drawString(name, nameCenterX, nameCenterY);
				
				int cicleWidth = fm.stringWidth(studentsCicle.get(loopCounter));
				
				int cicleCenterX = 490-cicleWidth+(cicleWidth/2);
				int cicleCenterY = 443;
				
				g2d.setFont(fontCicle);
				g2d.setColor(Color.BLACK);
				g2d.drawString(studentsCicle.get(loopCounter), cicleCenterX, cicleCenterY);
				
				int cicleNameWidth = fm.stringWidth(studentsCicleName.get(loopCounter));
				
				int cicleNameCenterX = 867-cicleNameWidth+(cicleNameWidth/2);
				int cicleNameCenterY = 443;
				
				g2d.drawString(studentsCicleName.get(loopCounter), cicleNameCenterX, cicleNameCenterY);
				
				int academicPeriodWidth = fm.stringWidth(academicPeriod);
				
				int academicPeriodCenterX = 723-academicPeriodWidth+(academicPeriodWidth/2);
				int academicPeriodCenterY = 490;
				
				g2d.drawString(academicPeriod, academicPeriodCenterX, academicPeriodCenterY);
				
				File finalFile = new File(userDesktop+"/CertificadoCompleto"+studentsInitials.get(loopCounter)+".jpg");
				ImageIO.write(pic, "jpg", finalFile);
				System.out.println("Imagen creada con éxito.");
				
				loopCounter++;
				
				g2d.dispose();
				
			}
			
			loopCounter = 0;
			
		} catch (IOException e) {
			System.err.println("Ha ocurrido un error creando los archivos.");
			e.printStackTrace();
		}
		
	}

}
