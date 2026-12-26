import java.io.*;
import java.util.*;
class Program640
{
  public static void main(String[] args) throws Exception
   {
  

   FileWriter  fobj = new FileWriter("python.txt");
   fobj.write("jay Ganesh...");   // issue 

    fobj.close();    // issue resolved
  }
}  