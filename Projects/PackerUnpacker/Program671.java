
import java.io.*;
import java.util.*;
class Program671
{
  public static void main(String A[])
  { 
    String Fname = "Marvellous.txt";
    int Fsize = 1987;
    String Header = Fname + " "+Fsize;
    System.out.println(Header);
    System.out.println(Header.length());

    for(int i = Header.length(); i < 100;i++)
    {
      Header = Header + " ";
    }

    System.out.println(Header);
    System.out.println(Header.length());
  

    //Above code is used for packing 
    // below code is used for unpacking

     Header = Header.trim();
   System.out.println(Header);
    System.out.println(Header.length());




  }
}