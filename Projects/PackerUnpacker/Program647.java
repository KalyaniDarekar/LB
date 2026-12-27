import java.io.*;
import java.util.*;
class Program647
{
  public static void main(String[] args) throws Exception
   {
    Scanner scanner = null;
    String FileName = null;
    File fobj =null;
    FileOutputStream foobj = null;
    String str = "Hello";

    scanner = new Scanner(System.in);       
    System.out.println("Enter the file name :");
    FileName = scanner.nextLine();
    fobj = new File (FileName);
    if(fobj.exists())
    {
     foobj = new FileOutputStream(fobj);
     foobj.write(str.getBytes());    // Error
     foobj.close();
    }
    else
    {
     
      System.out.println("file gets successfully created");
    }

  
  }
}  