import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.awt.FontMetrics;
import java.util.List;
import javax.imageio.ImageIO;

public class main {

    public static void main(String[] args) {
        // --- Configuration ---
        String inputImagePath = "one.png"; // Your base image
        String outputDirectory = "F:\\Certs4TheGroup\\out/";   // A folder to save the images
        List<String> names = Arrays.asList(
            "buger chesse",
            "Mayo Ketchup",
            "Sweet chili"
            // Add all 30 names here...
        );

        // --- Processing ---
        try {
            // 1. Load the base image ONCE before the loop for efficiency
            BufferedImage originalImage = ImageIO.read(new File(inputImagePath));

            // Create the output directory if it doesn't exist
            new File(outputDirectory).mkdirs(); 

            // 2. Loop through each name in the list
            for (String name : names) {
                // 3. Create a fresh copy of the original image for each name
                BufferedImage copyOfImage = new BufferedImage(
                    originalImage.getWidth(),
                    originalImage.getHeight(),
                    BufferedImage.TYPE_INT_ARGB
                );
                Graphics2D g2d = copyOfImage.createGraphics();
                g2d.drawImage(originalImage, 0, 0, null);

                // 4. Set font and color
                Font font = new Font("Times New Roman", Font.ITALIC, 30);
                g2d.setFont(font);
                g2d.setColor(Color.DARK_GRAY);

                // 5. MODIFIED: Center the name on the image
                FontMetrics fm = g2d.getFontMetrics();
                int textWidth = fm.stringWidth(name);
                int imageWidth = originalImage.getWidth();
                
                // Calculate the x-coordinate to center the text
                int x = (imageWidth - textWidth) / 2;

                // Set the y-coordinate to position the text on the line.
                // You might need to adjust this value slightly to get it perfect.
                int y = 430; 
                
                g2d.drawString(name, x, y);


                // 6. Clean up
                g2d.dispose();

                // 7. Create a unique filename and save the new image
                // I've also made the filename a bit safer
                String safeName = name.replace(" ", "_").replaceAll("[^a-zA-Z0-9_]", "");
                String outputImagePath = outputDirectory + "certificate_" + safeName + ".png";
                ImageIO.write(copyOfImage, "png", new File(outputImagePath));

                System.out.println("Created image for: " + name);
            }

            System.out.println("\nProcessing complete! All images saved.");

        } catch (IOException ex) {
            System.err.println("Error processing images: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}