import java.util.*;
class Program412
{

    public static void main(String A[])
    {
       ArrayList  <Integer> aobj = new  ArrayList<Integer>(10);

       aobj.add(11);
       aobj.add(21);
       aobj.add(51);
       aobj.add(111);
       aobj.add(123);
      

       for(int iCnt = 0;iCnt< aobj.size(); iCnt++)
       {
        System.out.println(aobj.get(iCnt));

    
       }
      
    }
}