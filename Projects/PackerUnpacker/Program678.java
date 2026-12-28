
import java.io.*;
import java.nio.Buffer;
import java.util.*;
class Program678
{
  public static void main(String A[])throws Exception
  { 

    File SrcFile = null,DestFile = null;
    FileInputStream  fiobj= null;
    FileOutputStream foobj = null;

   Scanner scanner = new Scanner(System.in);
   String SrcFileName = null,DestFileName = null;

   byte Buffer[] = new byte[1024];
   int iRet = 0;
   System.out.println("Enter the name of source file :");
   SrcFileName = scanner.nextLine();

   System.out.println("Enter the name of Destination file :");
   DestFileName = scanner.nextLine();

   SrcFile = new File(SrcFileName);
   DestFile = new File (DestFileName); 
   if(!SrcFile.exists())
   {
    System.out.println("Unable to pproceed as source file is missing");
    return ;
   }
   
   DestFile.createNewFile();
    fiobj = new FileInputStream(SrcFile);
    foobj = new FileOutputStream(DestFile);
   while((iRet = fiobj.read(Buffer))!= -1)
   {
     foobj.write(Buffer,0,iRet);
   }
   
fiobj.close();
foobj.close();
  }
}
