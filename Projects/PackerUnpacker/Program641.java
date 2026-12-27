import java.io.*;
import java.util.*;
class Program641
{
  public static void main(String[] args) throws Exception
  {
  FileReader fobj = new FileReader("python.txt");
  System.out.println(fobj.read());     //74 ->J
  System.out.println(fobj.read());      //97 ->a
  System.out.println(fobj.read());  //121  ->y
   
  }
}  



// while studying use file python.txt