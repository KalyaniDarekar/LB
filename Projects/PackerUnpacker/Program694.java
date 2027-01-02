public class Program694 {
    public static void main(String[] args) {
       String data = "AAAAAAAAAA";
      
       byte Arr[] = data.getBytes();  // convert this dta into bytes 
       byte key = 0x11;
       int i = 0;

       for (i = 0; i<Arr.length;i++)
       {
        Arr[i] = (byte)(Arr[i] ^ key);   // Encryption

       }
       String output = new String (Arr);

       System.out.println("Data After Encryption :"+output);
    }
}
