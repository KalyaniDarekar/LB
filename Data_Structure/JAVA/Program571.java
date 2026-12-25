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
     node newn = null;
     newn = new node (iNo);

     if((first==null) && (last == null))
     {
      first= newn ;
      last = newn;
     }
     else 
     {
      newn.next = first;
      first.prev = newn;

      first = newn;
     }
     last.next = first;
     first.prev= newn;
   }
   public void InserLast(int iNo)
   {
    node newn = null;
     newn = new node (iNo);

     if((first==null) && (last == null))
     {
      first= newn ;
      last = newn;
     }
     else 
     {
      last.next = newn;
      newn.prev = last;
      iCount++;
     }
     last.next = first;
     first.prev= newn;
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

class Program571
{
    public static void main(String[] args)
    {
       DoublyCL obj = new DoublyCL(); 
       int iRet = 0;
       
       obj.InsertFirst(51);

        obj.InsertFirst(51);
      

       obj.InserLast(iNo:111);

       
       
       obj.Display();

    }
}