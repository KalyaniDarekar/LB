import java.io.*;
class Program626
{
  public static void main(String[] args) {
    File fobj= new File("lb.txt");
   /// Meta data
    System.out.println("File name is : " + fobj.getName());
    System.out.println("File path  : " + fobj.getPath());   // reletive path
    System.out.println("File Absolute path  : " + fobj.getAbsolutePath());   // path from root
     System.out.println("File size  : " + fobj.length());
    
    


  }
} 