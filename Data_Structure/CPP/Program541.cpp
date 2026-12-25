#include<iostream>
using namespace std;

#pragma pack(1)

struct node 
{
      int data;
      struct node *next;
};
typedef struct node NODE;
typedef struct node *PNODE;

#pragma pack(1)
class SiglyCL
{
  public :
     PNODE first;
     PNODE last ;
     int iCount;
   
     SiglyCL()
     {
        cout<<"Object created successfully"<<endl;
        first =NULL;
        last = NULL;
        iCount = 0;
     }
     void InsertFirst(int iNo)
     {

     }
     void InsertLast(int iNo)
     {
      
     }
     void InsertAtPos(int iNo,int iPos)
     {
      
     }
     void DeleteFirst()
     {

     }
     void DeleteLast()
     {
      
     }
     void DeleteAtPos(int iPos)
     {
      
     }
     void Display()
     {

     }
     int Count()
     {
      return iCount;
     }
};
int main()
{
   Singly obj();

    return EXIT_SUCCESS;
}