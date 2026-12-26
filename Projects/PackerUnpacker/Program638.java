import java.io.*;
import java.util.*;
class Program638
{
  public static void main(String[] args) throws Exception
   {
    Scanner scanner = null;
    String FileName = null;
    File fobj =null;

    scanner = new Scanner(System.in);       
    System.out.println("Enter the file name :");
    FileName = scanner.nextLine();
    fobj = new File (FileName);
    if(fobj.exists())
    {
     System.out.println("file is already present");
    }
    else
    {
      fobj.createNewFile();
      System.out.println("file gets successfully created");
    }

  
  }
}  