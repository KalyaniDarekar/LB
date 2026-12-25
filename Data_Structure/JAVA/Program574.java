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
     iCount++;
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
      
     }
     last.next = first;
     first.prev= last;
     
     iCount++;
   }
   public void InserAtPos(int iNo,int iPos)
   {
      int i = 0;
      node newn = null;
      node temp = null; 

      if((iPos <1) || (iPos>iCount))
      {
        System.out.println("Invalid position");
      }
      if(iPos == 1)
      {
        InsertFirst(iNo);
      }
      else if (iPos == iCount+1)
      {
       InserLast(iNo);
      }
      else 
      {
       newn = new node (iNo);
       temp = first;

       for(i =1;i<iPos-1;i++)
       {
        temp = temp.next;
       }

       newn.next = temp.next;
       temp.next.prev = newn;
       newn.next = newn;
       newn.prev= temp;

       iCount++;
      }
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
        int i = 0;
        
      node temp = null; 

      if((iPos <1) || (iPos>iCount))
      {
        System.out.println("Invalid position");
      }
      if(iPos == 1)
      {
        DeleteFirst();
      }
      else if (iPos == iCount)
      {
       DeleteLast();;
      }
      else 
      {
       temp = first;

       for(i =1;i<iPos-1;i++)
       {
        temp = temp.next;
       }
       temp.next = temp.next.next;
       temp.next.prev = temp;

       System.gc();
       

       iCount--;
      }
   }
   public void Display()
   {
     node temp = null;
     temp = first;
     if(first ==  null && last == null)
     {
      System.out.println("Linked list is empty");
      return ;

     }
     do 
     {
      System.out.print("| " +temp.data+" |<->");
      temp = temp.next;
     }while(temp != last.next);
   }
   public int Count()
   {
    return  iCount;
   }

}

class Program574
{
    public static void main(String[] args)
    {
       DoublyCL obj = new DoublyCL(); 
       int iRet = 0;

       obj.InsertFirst(51);
       obj.InsertFirst(21);
       obj.InsertFirst(11);
       obj.Display();
        iRet = obj.Count();
       System.out.println("Number of elements are :"+iRet);

       obj.InserLast(111);
       obj.InserLast(121);
       obj.InserLast(151);
       obj.Display();
       iRet = obj.Count();
       System.out.println("Number of elements are :"+iRet);

       obj.InserAtPos(105, 5);
       obj.Display();
       iRet = obj.Count();
       System.out.println("Number of elements are :"+iRet);

       obj.DeleteAtPos(5);
        obj.Display();
       iRet = obj.Count();
       System.out.println("Number of elements are :"+iRet);

       
       
       

    }
}