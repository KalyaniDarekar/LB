#include<iostream>
using namespace std;

struct node 
{
    int data;
    struct node *next;
};
class Stack
{
    public:
    struct node *first;
    int iCount;
    
   Stack();
   void push(int iNo);
   int pop();
   void Display();
   int Count();
};
Stack :: Stack()
{
    cout<<"Stack object is created successfully"<<endl;
    first = NULL;
}
//InserFirst
void Stack :: push(int iNo)
{
     struct node *newn = NULL;
     newn = new node;

        newn->data = iNo;
        newn->next = NULL;

        newn ->next = first;
        first = newn;

        iCount++;
}
//InsertLast
int Stack :: pop()
{
    return 0;
}
void Stack ::Display()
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
int Stack ::Count()
{
    return iCount;
}

int main()
{
    int iRet = 0;

Stack obj ;

obj.push(11);
obj.push(21);
obj.push(51);
obj.push(101);
obj.push(111);
obj.push(121);

obj.Display();
iRet = obj.Count();
cout<<"Number of elements :"<<iRet<<"\n";






    return EXIT_SUCCESS;
}
