import java.io.*;
class Program631
{
  public static void main(String[] args) {
    File fobj= new File("PPA.txt");
   if(fobj.exists() )
   {
    System.out.println("File is present in current directory");
   }
   else
   {
    System.out.println("There is no such file");
   }
  

  }
} 