import java.io.*;
import java.util.*;
class Program643
{
  public static void main(String[] args) throws Exception
  {
    int iRet = 0;
  FileReader fobj = new FileReader("python.txt");
  while((iRet = fobj.read()) != -1 )
  {
    System.out.println((char)iRet);
  }
   fobj.close();
  }
  
}  

// while studying use file python.txt