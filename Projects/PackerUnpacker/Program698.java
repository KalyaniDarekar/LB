public class Program698 {
    public static void main(String[] args) {
       int data = 21;
       int key = 11;
       int encrypted = 0;
       int decrypted = 0;
       System.out.println("Original Data :"+data);
       encrypted = data ^ key;
       System.out.println("Encrypted data :"+encrypted);
       decrypted = encrypted ^ key;
       System.out.println("Decrypted data :"+decrypted);
    }
}
