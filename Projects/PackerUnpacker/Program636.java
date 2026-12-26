import java.io.*;
class Program636
{
  public static void main(String[] args) //throws Exception
   {
    try
    {

    File fobj= new File("PPA.txt");  
      
     fobj.createNewFile();    // file gets created
    }
    catch(IOException iobj)  // specific catch
    {
     System.out.println("Exception occured : "+ iobj);
    }
    catch(Exception eobj)   //generic catch
    {
     System.out.println("Exception occured : "+ eobj);
    }

  
  }
}  