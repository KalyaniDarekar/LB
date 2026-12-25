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

       obj.InsertFirst(iNo:51);
       obj.InsertFirst(iNo:21);
       obj.InsertFirst(iNo:11);

       obj.InserLast(iNo:111);
       obj.InserLast(iNo:121);
       obj.InserLast(iNo:151);

       
       
       obj.Display();

    }
}