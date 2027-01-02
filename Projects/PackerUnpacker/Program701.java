
import java.io.*;
import java.util.*;

class Program701
{
    public static void main(String A[]) throws Exception 
    {
        Scanner scanner = null;
       
        String Header = "";
        String PackFileName = "";
        FileInputStream fiobj = null;
        FileOutputStream foobj = null;
        File PackObj = null;
        int iRet = 0;
        int iCountFiles = 0;
        int iCnt = 0;


        // 1. Use primitive 'byte' instead of wrapper 'Byte'
        byte Buffer[] = new byte[1024];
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

        } //End of if
        else
        {
            System.out.println("There is no packed file");
        }

        
          
    } // End of main
} // End of class

