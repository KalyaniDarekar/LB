
import java.io.*;
import java.util.*;

class Program702
{
    public static void main(String A[]) throws Exception 
    {
        Scanner scanner = null;
        String Tokens[] = null;
        
        String PackFileName = "";
        FileInputStream fiobj = null;
        FileOutputStream foobj = null;
        File PackObj = null;
        int iRet = 0;
        int iCountFiles = 0;
        int iCnt = 0;


        // 1. Use primitive 'byte' instead of wrapper 'Byte'
        byte Buffer[] = new byte[1024];
        byte Header[] = new byte[100];
        String strHeader = ""; 
        byte key = 0x11;

        scanner = new Scanner(System.in);

         System.out.println("--------------------------------------------------");
          System.out.println("-----------Marvellous Packer -Unpacker---------------");
          System.out.println("--------------------------------------------------");

        

        System.out.println("Enter the name of packed file");
        PackFileName = scanner.nextLine();
        PackObj = new File(PackFileName);
        if(PackObj.exists() && PackObj.isFile())
        {
         // open the packed file for reading
         fiobj = new FileInputStream(PackObj);
         fiobj.read(Header,0,100);

         
         strHeader = new String(Header);
         System.out.println(new String(strHeader));
         System.out.println(strHeader.length());
         strHeader = strHeader.trim();
         strHeader = strHeader.replaceAll("\\s+", " ");
         System.out.println(new String(strHeader));
         System.out.println(strHeader.length());

         Tokens = strHeader.split(" ");
         System.out.println("file Name: "+Tokens[0]);
         System.out.println("file Size: "+Tokens[1]);
        



        } //End of if

        else
        {
            System.out.println("There is no packed file");
        }

        
          
    } // End of main
} // End of class

