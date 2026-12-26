# PIXELFORGE
### Java-Based Image Processing and Editing Application

PIXELFORGE is a console-based image editing application developed using Java. It allows users to perform multiple image-processing operations through a simple, interactive menu-driven interface.

The project demonstrates the practical application of Java programming, image manipulation, pixel-level processing, file handling, and object-oriented programming concepts.

---

## 🚀 Features

PIXELFORGE provides the following 10 image-processing operations:

| No. | Feature | Description |
|---|---|---|
| 1 | Grayscale Conversion | Converts coloured images into grayscale. |
| 2 | Clockwise Rotation | Rotates images 90 degrees clockwise. |
| 3 | Anti-clockwise Rotation | Rotates images 90 degrees anti-clockwise. |
| 4 | Brightness Adjustment | Increases or decreases image brightness. |
| 5 | Image Inversion | Produces an inverted image. |
| 6 | Image Blur | Applies a blur effect. |
| 7 | Image Cropping | Crops images using user-defined coordinates and dimensions. |
| 8 | Boundary Detection | Detects image boundaries. |
| 9 | Colour Inversion | Performs colour inversion on images. |
| 10 | Custom Filter | Allows users to apply custom RGB adjustments. |

---

## 🛠️ Technologies Used

- **Programming Language:** Java
- **IDE:** IntelliJ IDEA
- **Image Processing:** Java AWT
- **Image Input/Output:** Java ImageIO
- **Image Representation:** BufferedImage
- **User Input:** Java Scanner

---

## 📂 Project Structure

```text
PIXELFORGE/
│
├── src/
│   └── Main.java
│
├── images/
│   ├── pixelforge_sample.jpg
│   ├── output_grayscale.jpg
│   ├── output_brightness.jpg
│   ├── output_blurred.jpg
│   ├── output_cropped.jpg
│   ├── output_boundary.jpg
│   ├── output_color_inverted.jpg
│   ├── output_custom_filter.jpg
│   └── other processed images
│
├── out/
│
├── README.md
└── .gitignore
```

---

## ⚙️ How to Run

1. Clone or download the project.
2. Open the project in IntelliJ IDEA.
3. Ensure Java is installed and configured.
4. Place the input image inside the `images` folder.
5. Ensure the input image is named `pixelforge_sample.jpg`.
6. Open `Main.java`.
7. Run the program.
8. Select an operation from the main menu.
9. Follow the instructions displayed in the console.
10. Find the processed images in the `images` folder.

---

## 🧠 Java Concepts Implemented

- Classes and methods
- Loops and conditional statements
- Switch-case statements
- Exception handling
- File handling
- Arrays and pixel manipulation
- BufferedImage operations
- RGB colour representation
- User input and validation
- Image processing algorithms

---

## 📸 Output

Each image-processing operation generates a corresponding output image, which is saved locally inside the `images` directory.

The original sample image is retained separately.

---

## 🎯 Project Objective

The primary objective of PIXELFORGE is to explore how programming concepts can be applied to digital image processing.

The application provides hands-on experience with image manipulation, pixel-level transformations, mathematical operations on RGB values, and Java's built-in image-processing capabilities.

---

## 🔮 Future Enhancements

- Graphical User Interface (GUI)
- Real-time image preview
- Adjustable filter intensity
- Additional image-processing algorithms
- Support for multiple image formats
- Undo and redo functionality

---

## 👩‍💻 Project Information

**Project Name:** PIXELFORGE

**Domain:** Java Development | Image Processing

**Development Environment:** IntelliJ IDEA

**Language:** Java

---

*PIXELFORGE — Transforming pixels through the power of Java.*
