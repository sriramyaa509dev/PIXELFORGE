
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static BufferedImage image;

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("             PIXELFORGE");
        System.out.println("          JAVA IMAGE EDITOR");
        System.out.println("====================================");

        try {
            image = ImageIO.read(
                    new File("images/pixelforge_sample.jpg")
            );

            if (image == null) {
                System.out.println("Invalid image format!");
                return;
            }

            System.out.println("Image loaded successfully!");
            System.out.println("Width: " + image.getWidth());
            System.out.println("Height: " + image.getHeight());

            while (true) {

                System.out.println("\n========== MAIN MENU ==========");
                System.out.println("1. Convert to Grayscale");
                System.out.println("2. Rotate 90 Degrees Clockwise");
                System.out.println("3. Rotate 90 Degrees Anti-clockwise");
                System.out.println("4. Adjust Brightness");
                System.out.println("5. Invert the Image");
                System.out.println("6. Blur the Image");
                System.out.println("7. Crop the Image");
                System.out.println("8. Boundary Detection");
                System.out.println("9. Invert Colors");
                System.out.println("10. Create Your Own Filter");
                System.out.println("11. Exit");
                System.out.println("===============================");

                System.out.print("Enter your choice: ");

                int choice;

                try {
                    choice = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number!");
                    continue;
                }

                try {
                    switch (choice) {

                        case 1:
                            image = convertToGrayscale(image);
                            saveImage(image, "grayscale");
                            break;

                        case 2:
                            image = rotateClockwise(image);
                            saveImage(image, "rotated_clockwise");
                            break;

                        case 3:
                            image = rotateAntiClockwise(image);
                            saveImage(image, "rotated_anticlockwise");
                            break;

                        case 4:
                            image = adjustBrightness(image);
                            saveImage(image, "brightness");
                            break;

                        case 5:
                            image = invertImage(image);
                            saveImage(image, "inverted");
                            break;

                        case 6:
                            image = blurImage(image);
                            saveImage(image, "blurred");
                            break;

                        case 7:
                            image = cropImage(image);
                            saveImage(image, "cropped");
                            break;

                        case 8:
                            image = boundaryDetection(image);
                            saveImage(image, "boundary");
                            break;

                        case 9:
                            image = invertColors(image);
                            saveImage(image, "color_inverted");
                            break;

                        case 10:
                            image = createCustomFilter(image);
                            saveImage(image, "custom_filter");
                            break;

                        case 11:
                            System.out.println("Thank you for using PIXELFORGE!");
                            return;

                        default:
                            System.out.println("Invalid choice! Try again.");
                    }

                } catch (IOException e) {
                    System.out.println("Error saving image: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading image: " + e.getMessage());
        }
    }

    // FEATURE 1: GRAYSCALE CONVERSION

    public static BufferedImage convertToGrayscale(BufferedImage original) {

        int width = original.getWidth();
        int height = original.getHeight();

        BufferedImage result = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                int pixel = original.getRGB(x, y);

                int red = (pixel >> 16) & 255;
                int green = (pixel >> 8) & 255;
                int blue = pixel & 255;

                int gray = (int) (
                        0.299 * red +
                                0.587 * green +
                                0.114 * blue
                );

                int newPixel = (gray << 16) |
                        (gray << 8) | gray;

                result.setRGB(x, y, newPixel);
            }
        }

        System.out.println("Grayscale conversion completed!");
        return result;
    }

    // FEATURE 2: ROTATE CLOCKWISE

    public static BufferedImage rotateClockwise(BufferedImage original) {

        int width = original.getWidth();
        int height = original.getHeight();

        BufferedImage result = new BufferedImage(
                height, width, BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                result.setRGB(height - 1 - y, x,
                        original.getRGB(x, y));
            }
        }

        System.out.println("Clockwise rotation completed!");
        return result;
    }

    // FEATURE 3: ROTATE ANTI-CLOCKWISE

    public static BufferedImage rotateAntiClockwise(BufferedImage original) {

        int width = original.getWidth();
        int height = original.getHeight();

        BufferedImage result = new BufferedImage(
                height, width, BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                result.setRGB(y, width - 1 - x,
                        original.getRGB(x, y));
            }
        }

        System.out.println("Anti-clockwise rotation completed!");
        return result;
    }

    // FEATURE 4: BRIGHTNESS ADJUSTMENT

    public static BufferedImage adjustBrightness(BufferedImage original) {

        System.out.print("Enter brightness adjustment (-255 to 255): ");

        int adjustment;

        try {
            adjustment = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            return original;
        }

        if (adjustment < -255 || adjustment > 255) {
            System.out.println("Value must be between -255 and 255!");
            return original;
        }

        BufferedImage result = new BufferedImage(
                original.getWidth(),
                original.getHeight(),
                BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < original.getHeight(); y++) {
            for (int x = 0; x < original.getWidth(); x++) {

                int pixel = original.getRGB(x, y);

                int red = (pixel >> 16) & 255;
                int green = (pixel >> 8) & 255;
                int blue = pixel & 255;

                red = Math.max(0, Math.min(255, red + adjustment));
                green = Math.max(0, Math.min(255, green + adjustment));
                blue = Math.max(0, Math.min(255, blue + adjustment));

                int newPixel = (red << 16) | (green << 8) | blue;

                result.setRGB(x, y, newPixel);
            }
        }

        System.out.println("Brightness adjustment completed!");
        return result;
    }

    // FEATURE 5: INVERT IMAGE

    public static BufferedImage invertImage(BufferedImage original) {

        BufferedImage result = new BufferedImage(
                original.getWidth(),
                original.getHeight(),
                BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < original.getHeight(); y++) {
            for (int x = 0; x < original.getWidth(); x++) {

                int pixel = original.getRGB(x, y);

                int red = 255 - ((pixel >> 16) & 255);
                int green = 255 - ((pixel >> 8) & 255);
                int blue = 255 - (pixel & 255);

                int newPixel = (red << 16) | (green << 8) | blue;

                result.setRGB(x, y, newPixel);
            }
        }

        System.out.println("Image inversion completed!");
        return result;
    }

    // FEATURE 6: BLUR IMAGE

    public static BufferedImage blurImage(BufferedImage original) {

        int width = original.getWidth();
        int height = original.getHeight();

        BufferedImage result = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                int redSum = 0;
                int greenSum = 0;
                int blueSum = 0;
                int count = 0;

                for (int dy = -1; dy <= 1; dy++) {
                    for (int dx = -1; dx <= 1; dx++) {

                        int nx = x + dx;
                        int ny = y + dy;

                        if (nx >= 0 && nx < width &&
                                ny >= 0 && ny < height) {

                            int pixel = original.getRGB(nx, ny);

                            redSum += (pixel >> 16) & 255;
                            greenSum += (pixel >> 8) & 255;
                            blueSum += pixel & 255;

                            count++;
                        }
                    }
                }

                int red = redSum / count;
                int green = greenSum / count;
                int blue = blueSum / count;

                int newPixel = (red << 16) |
                        (green << 8) | blue;

                result.setRGB(x, y, newPixel);
            }
        }

        System.out.println("Image blur completed!");
        return result;
    }

    // FEATURE 7: CROP IMAGE

    public static BufferedImage cropImage(BufferedImage original) {

        try {
            System.out.print("Enter starting X coordinate: ");
            int x = Integer.parseInt(sc.nextLine());

            System.out.print("Enter starting Y coordinate: ");
            int y = Integer.parseInt(sc.nextLine());

            System.out.print("Enter crop width: ");
            int width = Integer.parseInt(sc.nextLine());

            System.out.print("Enter crop height: ");
            int height = Integer.parseInt(sc.nextLine());

            if (x < 0 || y < 0 || width <= 0 || height <= 0 ||
                    x > original.getWidth() - width ||
                    y > original.getHeight() - height) {

                System.out.println("Invalid crop dimensions!");
                return original;
            }

            BufferedImage cropped = new BufferedImage(
                    width, height, BufferedImage.TYPE_INT_RGB
            );

            for (int j = 0; j < height; j++) {
                for (int i = 0; i < width; i++) {

                    cropped.setRGB(i, j,
                            original.getRGB(x + i, y + j));
                }
            }

            System.out.println("Image cropped successfully!");
            return cropped;

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers!");
            return original;
        }
    }

    // FEATURE 8: BOUNDARY DETECTION

    public static BufferedImage boundaryDetection(BufferedImage original) {

        int width = original.getWidth();
        int height = original.getHeight();

        BufferedImage result = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                int gx = 0;
                int gy = 0;

                int[][] kernelX = {
                        {-1, 0, 1},
                        {-2, 0, 2},
                        {-1, 0, 1}
                };

                int[][] kernelY = {
                        {-1, -2, -1},
                        {0, 0, 0},
                        {1, 2, 1}
                };

                for (int dy = -1; dy <= 1; dy++) {
                    for (int dx = -1; dx <= 1; dx++) {

                        int nx = x + dx;
                        int ny = y + dy;

                        if (nx >= 0 && nx < width &&
                                ny >= 0 && ny < height) {

                            int pixel = original.getRGB(nx, ny);

                            int red = (pixel >> 16) & 255;
                            int green = (pixel >> 8) & 255;
                            int blue = pixel & 255;

                            int gray = (red + green + blue) / 3;

                            gx += gray * kernelX[dy + 1][dx + 1];
                            gy += gray * kernelY[dy + 1][dx + 1];
                        }
                    }
                }

                int magnitude = (int) Math.sqrt(
                        gx * gx + gy * gy
                );

                int edge = Math.min(255, magnitude);

                int newPixel = (edge << 16) |
                        (edge << 8) | edge;

                result.setRGB(x, y, newPixel);
            }
        }

        System.out.println("Boundary detection completed!");
        return result;
    }

    // FEATURE 9: INVERT COLORS (RGB CHANNEL SWAP)

    public static BufferedImage invertColors(BufferedImage original) {

        BufferedImage result = new BufferedImage(
                original.getWidth(),
                original.getHeight(),
                BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < original.getHeight(); y++) {
            for (int x = 0; x < original.getWidth(); x++) {

                int pixel = original.getRGB(x, y);

                int red = (pixel >> 16) & 255;
                int green = (pixel >> 8) & 255;
                int blue = pixel & 255;

                int newPixel = (blue << 16) |
                        (green << 8) | red;

                result.setRGB(x, y, newPixel);
            }
        }

        System.out.println("Color inversion completed!");
        return result;
    }

    // FEATURE 10: CREATE YOUR OWN CUSTOM FILTER

    public static BufferedImage createCustomFilter(BufferedImage original) {

        System.out.println("\n===== CUSTOM FILTER =====");

        int redAdjust;
        int greenAdjust;
        int blueAdjust;

        try {
            System.out.print("Enter Red adjustment (-100 to 100): ");
            redAdjust = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Green adjustment (-100 to 100): ");
            greenAdjust = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Blue adjustment (-100 to 100): ");
            blueAdjust = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers!");
            return original;
        }

        if (redAdjust < -100 || redAdjust > 100 ||
                greenAdjust < -100 || greenAdjust > 100 ||
                blueAdjust < -100 || blueAdjust > 100) {

            System.out.println("Values must be between -100 and 100!");
            return original;
        }

        BufferedImage result = new BufferedImage(
                original.getWidth(),
                original.getHeight(),
                BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < original.getHeight(); y++) {
            for (int x = 0; x < original.getWidth(); x++) {

                int pixel = original.getRGB(x, y);

                int red = (pixel >> 16) & 255;
                int green = (pixel >> 8) & 255;
                int blue = pixel & 255;

                red = Math.max(0, Math.min(255, red + redAdjust));
                green = Math.max(0, Math.min(255, green + greenAdjust));
                blue = Math.max(0, Math.min(255, blue + blueAdjust));

                int newPixel = (red << 16) |
                        (green << 8) | blue;

                result.setRGB(x, y, newPixel);
            }
        }

        System.out.println("Custom filter applied successfully!");
        return result;
    }

    // SAVE EDITED IMAGE

    public static void saveImage(
            BufferedImage img, String name) throws IOException {

        File folder = new File("images");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File output = new File(
                folder, "output_" + name + ".jpg"
        );

        ImageIO.write(img, "jpg", output);

        System.out.println("Image saved successfully!");
        System.out.println("Location: " + output.getAbsolutePath());
    }
}
