
import java.io.*;
import java.nio.Buffer;
import java.util.*;
class Program691
{
  public static void main(String A[])throws Exception
  { 
    Scanner scanner = null;
    String FolderName = "";
    String Header = "";
    String PackFileName = "";
    FileInputStream fiobj = null;
    FileOutputStream foobj= null;
    File PackObj = null;
    int iRet = 0;
    Byte Buffer[]  = new Byte[1024]; 


    scanner = new Scanner(System.in);

    System.out.println("Enter the name of folder");
    FolderName = scanner.nextLine();
    System.out.println("Enter the name of packed file");
    PackFileName = scanner.nextLine();

    File fobj = new File(FolderName);

   //check wheather folder is present or not 
    if(fobj.exists()  && fobj.isDirectory())
     {
      //Create new  file for packing 
       PackObj = new File(PackFileName);
       PackObj.createNewFile();
       foobj = new FileOutputStream(PackObj);
       System.out.println("Directory  is present ");

       File fArr[] = fobj.listFiles();

       System.out.println("Number of files in the Directory are: "+fArr.length);
    
       //Itrtarate all files from directory
       for(int i = 0; i<fArr.length;i++)
      {
        if((fArr[i].getName()).startsWith("."))
        {
          continue;
        }
        //filter out all files (Directory)
        if(!fArr[i].isFile())   // fArr[i].isFile == false
        {
          continue;
        }
        //Header formation
        Header = Header + fArr[i].getName();
        Header = Header + " ";
        Header = Header + fArr[i].length();

        
        // Make the header of 100 bytes
        for(int j = Header.length(); j<100;j++)
        {
          Header = Header + " ";
        }
        ///write the header into packed file
        foobj.write(Header.getBytes());

        //write the files data into packed file

        //make the header string empty
        Header = " ";
      }
      // End of for loop

      //closed the pack file object
      foobj.close();
      }
      //End of if
     else
     {
       System.out.println("There is no such folder");
     }

    
  } // End of main
}// End of class

