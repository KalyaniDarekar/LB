//Final Packing code 
import java.io.*;
import java.util.*;

class Program700
{
    public static void main(String A[]) throws Exception 
    {
        Scanner scanner = null;
        String FolderName = "";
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

        System.out.println("Enter the name of folder");
        FolderName = scanner.nextLine();

        System.out.println("Enter the name of packed file");
        PackFileName = scanner.nextLine();

        File fobj = new File(FolderName);

        // Check whether folder is present or not
        if (fobj.exists() && fobj.isDirectory()) 
        {
            // Create new file for packing
            PackObj = new File(PackFileName);
            PackObj.createNewFile();
            foobj = new FileOutputStream(PackObj);

            System.out.println("Directory is present");

            File fArr[] = fobj.listFiles();
            System.out.println("Number of files in the Directory are: " + fArr.length);

            // Iterate all files from directory
            for (int i = 0; i < fArr.length; i++) 
            {
                if ((fArr[i].getName()).startsWith(".")) 
                {
                    continue;
                }

                // Filter out subdirectories
                if (!fArr[i].isFile()) 
                {
                    continue;
                }

                // Header formation
                Header = Header + fArr[i].getName();
                Header = Header + " ";
                Header = Header + fArr[i].length();

                // Make the header of 100 bytes
                for (int j = Header.length(); j < 100; j++) 
                {
                    Header = Header + " ";
                }

                // Write the header into packed file
                foobj.write(Header.getBytes());

                // Write the file's data into packed file
                fiobj = new FileInputStream(fArr[i]);
                while ((iRet = fiobj.read(Buffer, 0, Buffer.length)) != -1) 
                {
                    // 2. Offset must be 0, not 1
                    //encrypt the data before writing into packed file 
                    for (iCnt = 0; iCnt<iRet ; iCnt++)
                    {
                        Buffer[iCnt]= (byte)(Buffer[iCnt] ^ key);
                    }
                    foobj.write(Buffer, 0, iRet);
                }
                fiobj.close();

                // 3. Reset to an empty string (no space)
                Header = "";
                iCountFiles++;
            } // End of for loop

            foobj.close();

            System.out.println("--------------------------------------------------");
            System.out.println("Number of files scanned :"+ fArr.length);
            System.out.println("Number of files packed :"+ iCountFiles);
            System.out.println("--------------------------------------------------");
            System.out.println("Packing activity get completed successfully.");
            System.out.println("--------------------------------------------------");
          
    } // End of main
} // End of class
}
