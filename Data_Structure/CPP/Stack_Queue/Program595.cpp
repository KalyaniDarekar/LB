
// Stack of Generic Type

#include<iostream>
using namespace std;

template <class T>
struct node
{
    T data;
    struct node<T> *next;
};

template <class T>
class Stack
{
    public:

    struct node<T> *first;
    int iCount;

    Stack();
    void push(T iNo);
    T pop();
    void Display();
    int Count();
};

// Constructor
template <class T>
Stack<T>::Stack()
{
    cout<<"Stack object is created successfully"<<endl;

    first = NULL;
    iCount = 0;
}

// Insert First
template <class T>
void Stack<T>::push(T iNo)
{
    struct node<T> *newn = NULL;

    newn = new node<T>;

    newn->data = iNo;
    newn->next = NULL;

    newn->next = first;
    first = newn;

    iCount++;
}

// Delete First
template <class T>
T Stack<T>::pop()
{
    T iRet = T();
    struct node<T> *temp = NULL;

    if(first == NULL)
    {
        cout<<"Stack is empty\n";
        return T();
    }
    else
    {
        iRet = first->data;

        temp = first;
        first = first->next;

        delete temp;

        iCount--;

        return iRet;
    }
}

// Display
template <class T>
void Stack<T>::Display()
{
    struct node<T> *temp = NULL;

    temp = first;

    while(temp != NULL)
    {
        cout<<temp->data<<"\n";
        temp = temp->next;
    }

    cout<<"\n";
}

// Count
template <class T>
int Stack<T>::Count()
{
    return iCount;
}

// Main Function
int main()
{
    int iRet = 0;

    Stack<int> *obj = new Stack <int>();

    obj->push(11);
    obj->push(21);
    obj->push(51);
    obj->push(101);
    obj->push(111);
    obj->push(121);

    obj->Display();

    iRet = obj->Count();

    cout<<"Number of elements : "<<iRet<<"\n";

    iRet = obj->pop();

    cout<<"Removed element : "<<iRet<<"\n";

    obj->Display();

    iRet = obj->Count();

    cout<<"Number of elements : "<<iRet<<"\n";

    return 0;
}
