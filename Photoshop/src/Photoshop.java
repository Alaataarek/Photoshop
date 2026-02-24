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
import java.awt.Color;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Photoshop {

    //variables of the class Photoshop
//the name of the main image which we are manipulating with it
    private String name;
//the name of the new image
private String newName;
//the main image which is b
public BufferedImage image;
//for the input for the whole code
public Scanner sc;
//color1 and 2 are for not declaring every time variables for them
//to save memory
private static  Color color1;
private static  Color color2;
// variable regex for the validation of the name of image
  private static final String regex =  "^[a-zA-Z0-9 ]+\\.(jpg|png|jpeg|gif|bmp)$";
   public static String  choice;

//default constructor
public Photoshop()
   {
    name = "None";
    image = null;
    newName = "None";
    sc = new Scanner(System.in);
   }
//get name method
    public String getName()
    {
        return name;
    }
//set newName method
    public  void setNewName()
    {
        System.out.println(Clrs.White+"Please enter the name of the new image:"+Clrs.reset);
//while loop to validate on the input to match the regex
        while(true){
       
            newName = sc.nextLine();
            System.out.println(" ");
            Pattern pattern = Pattern.compile(regex);
            Matcher check = pattern.matcher(newName);
            if(check.matches()){
                break;
            }else{
                System.out.print(Clrs.Red+"Invalid name format, please try again"+Clrs.reset
                        +Clrs.White+"\nname:"+Clrs.reset );

            }
        }
    }
    //get newName method
    public String getNewName()
    {
    return newName;
    }
//get image
    public BufferedImage getImage()
    {
        return image;
    }
// set image to some photo
public void setImage() {
    String name;
    System.out.print(Clrs.White+"Please,Enter the name of the image:"+Clrs.reset);
    do {
        try {
            while(true) {
                name = sc.nextLine();
                System.out.println(" ");
                Pattern pattern = Pattern.compile(regex);
                Matcher check = pattern.matcher(name);
                if(check.matches()) {
                    break;
                } else {
                    System.out.print(Clrs.Red+"Invalid name format, please try again"+Clrs.reset
                            +Clrs.White+"\nname:"+Clrs.reset );
                }
            }

            File file = new File(name);
            if (!file.exists()) {
                System.out.println(Clrs.Red+"Image not found: " + name+Clrs.reset);
                continue;
            }


            this.image = ImageIO.read(file);
            if (image != null) {
                this.name = name;
                break;
            }
        } catch (IOException e) {
            System.out.println(Clrs.Red+"Error Loading Image: " + e.getMessage()+(Clrs.reset));
        }
    } while(true);
}
//_______________________________________Filters_______________________________________
//function for Greyscale filter
public  void Greyscale() {
    //access every pixel and change its colors to shades of Grey
    for (int x = 0; x < image.getWidth(); x++) {
        for (int y = 0; y < image.getHeight(); y++) {
            Color color = new Color(image.getRGB(x, y));

            int average = (color.getRed() + color.getGreen() + color.getBlue()) / 3;

            color = new Color(average, average, average);
            image.setRGB(x, y, color.getRGB());
        }
    }

}

    public  void Darken_Lighten() {
        System.out.println(Clrs.White);
        System.out.println("""
                Please choose from the following options:
                (1)lighten the image
                (2)darken the image
                """);
        System.out.println(Clrs.reset);
        //take an input for the  menu

        do {
            choice = sc.nextLine();
        }
        //access every pixel and according to what the user want
        // change with this simple calculation
        while (!(choice.equals("1") || choice.equals("2")));

        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++)

                if (choice.equals("1")) {
                    //To make photo light
                    Color color = new Color(image.getRGB(x, y));

                    int red = Math.min(255, (int) (color.getRed() * 1.5));
                    int green = Math.min(255, (int) (color.getGreen() * 1.5));
                    int blue = Math.min(255, (int) (color.getBlue() * 1.5));

                    color = new Color(red, green, blue);
                    image.setRGB(x, y, color.getRGB());
                } else {
                    //To make the photo dark
                    Color color = new Color(image.getRGB(x, y));

                    int red = (int) (color.getRed() * .5);
                    int green = (int) (color.getGreen() * .5);
                    int blue = (int) (color.getBlue() * .5);

                    color = new Color(red, green, blue);
                    image.setRGB(x, y, color.getRGB());
                }
        }

    }
//function to make the photo only in Black and white
    public  void Black_White() {
//access the pixels of image
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                 color1 = new Color(image.getRGB(x, y));

//change it to the shades of Grey
                int average = (color1.getRed() + color1.getGreen() + color1.getBlue()) / 3;
                //if the average is >=127 then it is manipulated to be white
                if (average >= 127) {
                    color2 = new Color(255, 255, 255);
                    image.setRGB(x, y, color2.getRGB());
                } else {
                    //if not then make it black
                    color2 = new Color(0, 0, 0);
                   image.setRGB(x, y, color2.getRGB());
                }

            }
        }

    }

    public  void Resize() {
        double WScale , HScale , WRatio, HRatio  ;
        int width , height ;
        System.out.println(Clrs.Blue+"How do you want to resize the image?"+Clrs.reset+Clrs.White);
        System.out.print("""
                           (1) Enter new dimensions
                           (2)choosing a ratio of reduction or increase
                         """);
        System.out.println(Clrs.reset);
        choice = sc.nextLine();
        while (!(choice.equals("1") || choice.equals("2")))
        {
            System.out.print(Clrs.Red+"Invalid choice ,please try again!\n"+Clrs.reset);
            choice = sc.nextLine();
        }
        if (choice.equals("1")) {

            System.out.println(Clrs.White+"Please enter the width "+Clrs.reset);
            do {
                String input = sc.nextLine().trim();
                if (isNumeric(input)) {
                    width = Integer.parseInt(input);
                    if (width<=0)
                       {
                        continue;
                       }
                    break;
                }else {
                    System.out.print(Clrs.Red+"invalid choice ,please try again!\n" +Clrs.reset+Clrs.White+
                            "width:");
                }
            } while (true);


            System.out.println("Please enter the height ");
            do {
                String input = sc.nextLine().trim();
                if (isNumeric(input)) {
                    height = Integer.parseInt(input);
                    if (height<=0)
                     {
                        continue;
                     }
                  break;
                }else {
                    System.out.print(Clrs.Red+"invalid choice ,please try again!\n" +Clrs.reset+Clrs.White+
                            "height:"+Clrs.reset);
                }
            } while (true);

            WScale=image.getWidth()/(double)(width);
            HScale=image.getHeight()/(double)(height);

        }else {
            System.out.println("Please enter the height ratio ");
            do {
                String input = sc.nextLine().trim();
                if (isNumeric(input))
                {
                    HRatio = Double.parseDouble(input);
                    if (HRatio<=0) {
                                    continue;
                                   }
                    break;
                }else
                {
                    System.out.print("invalid choice ,please try again!\n" +
                            "height ratio:");
                }
            } while (true);


            System.out.println("Please enter the width ratio ");
            do {
                String input = sc.nextLine().trim();
                if (isNumeric(input)) {
                    WRatio = Double.parseDouble(input);
                    if (WRatio<=0)
                        continue;
                    break;
                }else {
                    System.out.print(Clrs.Red+"invalid choice ,please try again!\n" +Clrs.White+
                            "width ratio:");
                }
            } while (true);

            width=(int)(Math.round(image.getWidth()*WRatio));

            height=(int)(Math.round(image.getHeight()*HRatio));

            WScale=image.getWidth()/(width);

            HScale=image.getHeight()/height;
        }
      BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (int i = 0; i < width; i++)
        {
            for (int j = 0; j < height; j++)
            {
                double x=Math.round(i*WScale);
                double y=Math.round(j*HScale);
                newImage.setRGB(i, j, image.getRGB((int)x,(int) y));
            }
        }

       image=newImage;
    }
//Function to detect edges
public void edgeDetection() {
    //we make the photo black and white
Black_White();

   BufferedImage newImage = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_RGB);
//arrays to check all the neighbours of the pixel
    //         L  , R , U , D ,RD ,LD ,RU ,LU
    int []dx={ -1 , 1 , 0 , 0 , 1 ,-1 , 1 ,-1 };
    int []dy={  0 , 0 ,-1 , 1 , 1 , 1 ,-1 ,-1 };

    for (int x = 0; x < image.getWidth(); x++)
    {
        for (int y = 0; y < image.getHeight(); y++)
        {

            boolean check = true;
            //to check the 8 neighbours
            for (int z = 0; z < dx.length; z++)
            {
                int NC=x+dx[z];
                int NR=y+dy[z];
                if ((NC>=0)&&(NC<image.getWidth())&&(NR>=0)&&(NR<image.getHeight()))
                {
                    Color color1 = new Color(image.getRGB(x, y));
                    Color color2 = new Color(image.getRGB(NC, NR));
                    if (color1.getRed() != color2.getRed())
                    {
                        //if one of them is not like the others
                        //set check to false
                        check = false;
                    }
                }
            }
            //if they are all the same
            if (check)
            {
                //make the pixel color white
                color1=new  Color(255, 255, 255);
                newImage.setRGB(x, y, color1.getRGB());
            }else {
                //make the pixel color Black
                color1=new  Color(0,0, 0);
                   newImage.setRGB(x, y, color1.getRGB());
                  }
        }
    }
    image=newImage;
}
//resize function for merge function
    public void Resiz$e(int width, int height)
    {
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        double WScale=this.image.getWidth()/(double)(width);
        double HScale=this.image.getHeight()/(double)(height);
        for (int i = 0; i < width; i++){
            for (int j = 0; j < height; j++){
                double x=Math.round(i*WScale);
                double y=Math.round(j*HScale);
                newImage.setRGB(i, j, image.getRGB((int)x,(int) y));

            }
        }
       image=newImage;
    }
    public  void ImageMerger( )
    {
        //take the second image which they want
        // to merge the main image with
        BufferedImage upperLayerImage;
        System.out.println(Clrs.White+"PLease enter the name of upper layer ");
        String upperLayerName;
        //validation for the image
        do{
            try {
                while(true){

                    upperLayerName = sc.nextLine();
                    Pattern pattern = Pattern.compile(regex);
                    Matcher check = pattern.matcher(upperLayerName);
                    if(check.matches()){
                        break;
                    }else{
                        System.out.println(Clrs.Red+"Invalid name format, please try again\nname:" );
                    }
                }


                // Load an image
                upperLayerImage = ImageIO.read(new File(upperLayerName));
                if (upperLayerImage!=null) {
                    break;
                }

            } catch (IOException e) {
                System.out.println(Clrs.Red+"the photo is not found please try again\n"+Clrs.White+"name:" );
            }
        }while(true);
        //make the both image have the same size to merge it
       Resiz$e(upperLayerImage.getWidth(),upperLayerImage.getHeight());
//to merge it we access the pixels for the both images
// and make a simple calculation
        for (int x = 0; x < image.getWidth(); x++){
            for (int y = 0; y < image.getHeight(); y++){
         color1 = new Color(upperLayerImage.getRGB(x, y));
         color2 = new Color(image.getRGB(x, y));

int red=(color1.getRed()+color2.getRed())/2;
int Green=(color1.getGreen()+color2.getGreen())/2;
int Blue=(color1.getBlue()+color2.getBlue())/2;

 color2 = new Color(red,Green,Blue);
 image.setRGB(x, y, color2.getRGB());
            }
        }

    }
    public void Infracolor(){
    System.out.println(Clrs.White);
        System.out.print("""
                Enter the number of color you want to make infra version of the image with:
                (1)Cyan.
                (2)Yellow.
                (3)Magenta.
                (4)Red.
                (5)Blue.
                (6)Green.
                """);
        System.out.print("Choice:");

     choice = sc.nextLine();
        while (!(find(choice, 1,6))){
            System.out.println(Clrs.Red+"Invalid choice ,please try again!\n"+Clrs.reset);
            choice = sc.nextLine();
        }
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                Color color = new Color(image.getRGB(x, y));
            int avg=(color.getRed()+color.getGreen()+color.getBlue())/3;
            int red=0,green=0,blue=0;
                switch (choice) {
                    case "1" -> {
                        red = 255 - avg;
                        green = 255;
                        blue = 255;
                    }
                    case "2" -> {
                        red = 255;
                        green = 255;
                        blue = 255 - avg;
                    }
                    case "3" -> {
                        red = 255;
                        green = 255 - avg;
                        blue = 255;
                    }
                    case "4" -> {
                        red = 255;
                        green = 255 - avg;
                        blue = 255 - avg;
                    }
                    case "5" -> {
                        red = 255 - avg;
                        green = 255 - avg;
                        blue = 255;
                    }
                    case "6" -> {
                        red = 255 - avg;
                        green = 255;
                        blue = 255 - avg;
                    }
                }
            image.setRGB(x, y, new Color(red, green, blue).getRGB());
            }
        }
    }
//method to check if the string is a double number
    public static boolean isNumeric(String input)
    {
        try
        {
            Double.parseDouble(input);
            return true;
        }
        catch (NumberFormatException e)
        {
            return false;
        }
    }
    public static boolean find (String choice ,int Start,int end)
    {
    for (int i = Start; i <= end; i++)
      {
        String strValidChoice = Integer.toString(i);
        if (choice.equals(strValidChoice))
        {
            return true;
        }
      }
    return false;
    }



}
