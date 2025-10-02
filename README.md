Bulk Certificate Generator

This is a simple Java code that writes a list of names onto a template image, creating a separate personalized file for each one. It's useful for batch-creating items like certificates or awards.

How to Use

    Prepare Files
    Place your template image (e.g., one.png) in the same folder as main.java.

    Edit the Configuration
    Open main.java and change the variables at the top to match your needs.
    Java

// --- Configuration ---
String inputImagePath = "one.png"; // Your base image
String outputDirectory = "F:\\Certs4TheGroup\\out/"; // Where to save the images
List<String> names = Arrays.asList(
    "buger chesse",
    "Mayo Ketchup",
    "Sweet chili"
    // Add all your names here...
);

You can also edit the Font, Color, and y coordinate in the code to change the text style and position.

Run the Script
Open a terminal in the project folder, then compile and run the program with these commands:
Bash

javac main.java
java main

Your finished images will be saved in the output directory you specified.
