public class Program699
 {
    public static void main(String[] args) {
       String data = "India@1121";
      
       byte Arr[] = data.getBytes();  // convert this dta into bytes 
       byte key = 0x11;
       int i = 0;
       System.out.println("Original Data :"+data);
       for (i = 0; i<Arr.length;i++)
       {
        Arr[i] = (byte)(Arr[i] ^ key);   // Encryption

       }
       String output = new String (Arr);

       System.out.println("Data After Encryption :"+output);
       for (i = 0; i<Arr.length;i++)
       {
        Arr[i] = (byte)(Arr[i] ^ key);   // Decryption

       }
       output = new String(Arr);
         System.out.println("Data After Decryption :"+output);
    }
}
