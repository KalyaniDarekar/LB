import java.io.*;
class Program636
{
  public static void main(String[] args) //throws Exception
   {
    try
    {

    File fobj= new File("lb.txt");  
      
     fobj.createNewFile();    // file gets created
    }
    catch(IOException iobj)  // specific catch
    {
     System.out.println("Exception occured : "+ iobj);
    }
    catch(Exception eobj)   
    {
     System.out.println("Exception occured : "+ eobj);
    }

  
  }
}  