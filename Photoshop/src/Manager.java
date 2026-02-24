
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Manager {
    private Photoshop photoshop;
    public Manager() {
        this.photoshop = new Photoshop();
    }
    public void Run() {
        System.out.print(Clrs.Yellow+"\n\n----------------------"+Clrs.reset);

        System.out.print(Clrs.Blue+" Welcome to Photoshop App"
                +Clrs.reset + Clrs.Yellow + Clrs.Smiley + Clrs.reset);

        System.out.println(Clrs.Yellow+"----------------------"+Clrs.reset);

        System.out.println(Clrs.Purple + "the instructions of the app are as follows: " + Clrs.reset);

        System.out.println(Clrs.White);

        System.out.print("""
                (1)You should enter the name of the image you want  with
                   specific format: jpg, jpeg, png, gif, bmp.
                   and should be free of any special characters
                   for example: $, #, %, etc.
                   you should save the manipulated image if you want it
                """);

        System.out.println(Clrs.reset);

        while (true) {
            System.out.println(Clrs.Purple+"Please enter Choice u want from the following options:"+Clrs.reset
                    + Clrs.Yellow + Clrs.Smiley + Clrs.reset);
            System.out.println(Clrs.White);
            System.out.print("""
                    (1)Load a new image.
                    (2)Save an image.
                    (3)Apply a filter.
                    (4)Exit.
                    """);
            System.out.println(Clrs.reset);
            String choice;


            do{
                choice = photoshop.sc.nextLine();
                if (Photoshop.isNumeric(choice)&&Photoshop.find(choice, 1, 4)){
                    break;
                }
                System.out.println(Clrs.Red+"Invalid choice ,please try again!"+Clrs.reset);
            }while(true);
           if (choice.equals("1")) {

               photoshop.setImage();
           }else if (choice.equals("2")) {
               if (photoshop.getImage()==null) {
                   System.out.println(Clrs.Red+"You should load an image first"+Clrs.reset);
                   continue;
               }
               //save the image
               saveImage();
           }else if (choice.equals("3")) {
               if (photoshop.getImage()==null) {
                   System.out.println(Clrs.Red+"You should load an image first"+Clrs.reset);
               continue;
               }
               //apply filter
               applyFilter();
           }else if (choice.equals("4")) {

               System.out.println(Clrs.White+"Do you want to save the image before leaving ? (1)yes (2)no: "+Clrs.reset);

               do{
                   choice = photoshop.sc.nextLine();
                   if (Photoshop.isNumeric(choice)&&Photoshop.find(choice, 1, 2)){
                       break;
                   }
                   System.out.println(Clrs.Red+"Invalid choice ,please try again!"+Clrs.reset);
               }while(true);
               if (choice.equals("1")) {
                   saveImage();
               }
               System.out.println(Clrs.Blue+"Thanks for using our app, have a nice day!"+Clrs.reset+Clrs.Yellow+Clrs.Smiley+Clrs.reset);
return;
           }


        }


    }
    public void applyFilter()
    {
    System.out.println(Clrs.Purple+"Please enter the name of the filter you want to apply: "+Clrs.reset);
        System.out.println(Clrs.White);
    System.out.print("""
                (1)Greyscale.
                (2)Merge.
                (3)Darken and Lighten.
                (4)Black and White.
                (5)infrared color.
                (6)Resize.
                (7)Detect edges (Draw).
                """);
    System.out.println(Clrs.reset);
        String choice;

        do{
            choice = photoshop.sc.nextLine();
            if (Photoshop.isNumeric(choice)&&Photoshop.find(choice, 1, 7)){
                break;
            }
            System.out.print(Clrs.Red+"Invalid choice ,please try again!\n"+Clrs.reset);
        }while(true);

        switch (choice) {
            case "1" -> photoshop.Greyscale();
            case "2" -> photoshop.ImageMerger();
            case "3" -> photoshop.Darken_Lighten();
            case "4" -> photoshop.Black_White();
            case "5" -> photoshop.Infracolor();
            case "6" -> photoshop.Resize();
            default -> photoshop.edgeDetection();
        }
        System.out.println(Clrs.Blue+"the filter has been applied"+Clrs.reset+ Clrs.Yellow + Clrs.Smiley + Clrs.reset);
    }
    public void saveImage()
    {

        System.out.println(Clrs.White);
        System.out.println("""
                Do you want to save the image in the original image or new image? " +
                "(1)Original image(2)New image:
                """);
        System.out.println(Clrs.reset);
        String SaveChoice;

        do{
            SaveChoice = photoshop.sc.nextLine();
            if (Photoshop.isNumeric(SaveChoice)&&Photoshop.find(SaveChoice, 1, 2)){
                break;
            }
            System.out.println(Clrs.Red+"Invalid choice ,please try again!"+Clrs.reset);
        }while(true);

        if (SaveChoice.equals("1")) {

            try {
                // Load an existing image (or create one)


                // Save the image as PNG
                File outputFile = new File(photoshop.getName());
                int dotIndex = photoshop.getName().lastIndexOf(".");
                String extension = photoshop.getName().substring(dotIndex + 1);
                ImageIO.write(photoshop.image, extension, outputFile);

                System.out.println(Clrs.Blue+"Image saved successfully!"+Clrs.reset+Clrs.Yellow+Clrs.Smiley+Clrs.reset);
            } catch (IOException e) {
                System.out.println(Clrs.Red+"Error saving image: " + e.getMessage()+Clrs.reset);
            }
        }else if ( SaveChoice.equals("2")){
            photoshop.setNewName();
            try {
                // Load an existing image (or create one)


                // Save the image as PNG
                File outputFile = new File(photoshop.getNewName());
                int dotIndex = photoshop.getNewName().lastIndexOf(".");
                String extension = photoshop.getNewName().substring(dotIndex + 1);
                ImageIO.write(photoshop.image, extension, outputFile);

                System.out.println(Clrs.Blue+"Image saved successfully!"+Clrs.reset+Clrs.Yellow+Clrs.Smiley+Clrs.reset);
            } catch (IOException e) {
                System.out.println(Clrs.Red+"Error saving image: " + e.getMessage()+Clrs.reset);
            }
        }

    }

}