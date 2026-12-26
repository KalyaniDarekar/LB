import java.io.*;
class Program629
{
  public static void main(String[] args) {
    File fobj= new File("lb.txt");
   if(fobj.exists() == true)
   {
    System.out.println("File is present in current directory");
   }
   else
   {
    System.out.println("File is not present in current directory");
   }
   


  }
} 