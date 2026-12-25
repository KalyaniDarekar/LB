class node 
{
    public int data;
    public node next;
    public node prev;

    public node(int no)
    {
        data = no;
        next = null;
        prev = null;

    }

}

class DoublyCL
{
    public node first;
    public node last;
    public int iCount;


   public DoublyCL()
   { 
    System.out.println("Linked list object get created...");
     first = null;
     last = null;
     iCount = 0;
   }
   

}

class Program569
{
    public static void main(String[] args)
    {
       DoublyCL obj = new DoublyCL(); 
    }
}