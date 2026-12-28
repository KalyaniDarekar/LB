import java.io.*;
import java.util.*;
class Program663
{
  public static void main(String A[])
  { 
    String str = "India    is  my  country    ";

    str = str.trim();
    str = str.replaceAll("\\s+", " ");
     String Arr[] = str.split(" ");
    System.out.println(Arr.length);   

  }
}