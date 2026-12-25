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

   public void InsertFirst (int iNo)
   {

   }
   public void InserLast(int iNo)
   {

   }
   public void InserAtPos(int iNo,int iPos)
   {

   }
   public void DeleteFirst()
   {

   }
     public void DeleteLast()
   {

   }
     public void DeleteAtPos(int iPos)
   {

   }
   public void Display()
   {

   }
   public int Count()
   {
    return  iCount;
   }

}

class Program570
{
    public static void main(String[] args)
    {
       DoublyCL obj = new DoublyCL(); 
    }
}