//queue
#include<iostream>
using namespace std;

struct node 
{
    int data;
    struct node *next;
};
class Queue
{
    public:
    struct node *first;
    int iCount;
    
   Queue();
   void enqueue(int iNo);
   int dequeue();
   void Display();
   int Count();
};
Queue :: Queue()
{
    cout<<"Queue object is created successfully"<<endl;
    first = NULL;
}
//InserLast
void Queue :: enqueue(int iNo)
{
     struct node *newn = NULL;
     struct noode *temp = NULL;
     newn = new node;

        newn->data = iNo;
        newn->next = NULL;

        if(first == NULL)
        {
            first = newn;
        }
        else
        {
         temp = first;
         while(temp->next != NULL)
         {
            temp = temp->next;
         }
         
        }

        iCount++;
}
//DeleteFirst
int Queue :: dequeue()
{
    int iRet = 0;
    struct node *temp = NULL;
     
     if(first == NULL)
     {
        cout<<"queue is empty\n";
        return -1;
     }
     else
     {

     iRet = first ->data;

     temp = first;
     first = first -> next;
     delete temp;

     iCount--;

    }

       
}
void Queue ::Display()
{
    struct node *temp = NULL;
    temp = first;
    while(temp != NULL)
   {
       cout<<temp->data<<"\n";
      temp = temp->next;
     
   }
  printf("\n");

}
int Queue ::Count()
{
    return iCount;
}

int main()
{
    int iRet = 0;

Queue obj ;

obj.enqueue(11);
obj.enqueue(21);
obj.enqueue(51);
obj.enqueue(101);
obj.enqueue(111);
obj.enqueue(121);

obj.Display();
iRet = obj.Count();
cout<<"Number of elements :"<<iRet<<"\n";

iRet = obj.dequeue();
cout<<"Removed element :"<<iRet <<"\n";
obj.Display();
iRet = obj.dequeue();
cout<<"Number of elements :"<<iRet<<"\n";


    return EXIT_SUCCESS;
}
