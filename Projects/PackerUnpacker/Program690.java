
import java.io.*;
import java.nio.Buffer;
import java.util.*;
class Program690
{
  public static void main(String A[])throws Exception
  { 
    Scanner scanner = null;
    String FolderName = "";
    String Header = "";
    String PackFileName = "";
    scanner = new Scanner(System.in);
    System.out.println("Enter the name of folder");
    FolderName = scanner.nextLine();
    System.out.println("Enter the name of packed file");
    PackFileName = scanner.nextLine();

    File fobj = new File(FolderName);

    if(fobj.exists()  && fobj.isDirectory())
    {
      File PackObj = new File(PackFileName);
      PackObj.createNewFile();
      FileOutputStream foobj = new FileOutputStream(PackObj);
      System.out.println("Folder is present ");

      File fArr[] = fobj.listFiles();

      System.out.println("Number of files in the folder are: "+fArr.length);

      for(int i = 0; i<fArr.length;i++)
      {
        if((fArr[i].getName()).startsWith("."))
        {
          continue;
        }
        Header = Header + fArr[i].getName();
        Header = Header + " ";
        Header = Header + fArr[i].length();

        

        for(int j = Header.length(); j<100;j++)
        {
          Header = Header + " ";
        }
        System.out.println(Header);
        System.out.println(Header.length());
        foobj.write(Header.getBytes());

        Header = " ";
      }
      // End of for loop
      foobj.close();
      }
      //End of if
     else
     {
       System.out.println("There is no such folder");
     }

    
  } // End of main
}// End of class

