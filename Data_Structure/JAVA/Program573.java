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
     if(first == null && last == null)
     {
      return ;
     }
     else if(first == last)
     {
      first = null;
      last = null;

      System.gc();
     }
     else
     {
      first = first.next;
      first.prev = last;

      System.gc();
     }
     iCount--;
   }
     public void DeleteLast()
   {
      if(first == null && last == null)
     {
      return ;
     }
     else if(first == last)
     {
      first = null;
      last = null;

      System.gc();
     }
     else
     {
      first = last.prev;
      
      last.next = first;
      first.prev = last;

      System.gc();
     }
     iCount--;
   }
     public void DeleteAtPos(int iPos)
   {

   }
   public void Display()
   {
     node temp = null;
     temp = first;
     if(first ==  null && last == null)
     {
      System.out.print("Linked list is empty");
      return ;

     }
     do 
     {
      System.out.println("| " +temp.data+" |<->");
      temp = temp.next;
     }while(temp != last.next);
   }
   public int Count()
   {
    return  iCount;
   }

}

class Program572
{
    public static void main(String[] args)
    {
       DoublyCL obj = new DoublyCL(); 
       int iRet = 0;

       obj.InsertFirst(51);
       obj.InsertFirst(21);
       obj.InsertFirst(11);
        iRet = obj.Count();
       System.out.println("Number of elements are :"+iRet);

       obj.InserLast(111);
       obj.InserLast(121);
       obj.InserLast(151);
       iRet = obj.Count();
       System.out.println("Number of elements are :"+iRet);

       obj.DeleteFirst();
        obj.Display();
       iRet = obj.Count();
       System.out.println("Number of elements are :"+iRet);

       obj.DeleteLast();
        obj.Display();
       iRet = obj.Count();
       System.out.println("Number of elements are :"+iRet);
       
       

    }
}