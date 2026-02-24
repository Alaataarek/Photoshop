/*
+----------------------------------------------------+
| The Author | Alaa Tarek Mohamed Salah El-Den Ahmed |
+------------|---------------------------------------+
| ID         | 20230064                              |
+------------|---------------------------------------+
| Date       |February 2025                          |
+------------|---------------------------------------+
| App name   | Photoshop                             |
+------------+---------------------------------------+
*/

/* Photoshop code display the menu to load or save or apply filter in image
 *  or to exit
 * it applies the filters in only the main image the user loaded
 * and u can save it in the original photo or a new photo
 * the filters which can be done :
 *                (1)Greyscale.
 *                (2)Merge.
 *                (3)Darken and Lighten.
 *                (4)Black and White.
 *                (5)infrared color.
 *                (6)Resize.
 *                (7)Detect edges (Draw).
 * and before exit the user can decide which they want to save the image or not
 * */
public class Main {

    public static String  blackSmiley = "\u263B"; // ☻ (Black Smiley)

    String brightYellow = "\u001B[93m"; // Bright Yellow
    public static void main(String[] args) {
Manager manager = new Manager();
manager.Run();

    }


}


