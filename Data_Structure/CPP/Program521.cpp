#include<iostream>
#include<cstdlib>
using namespace std;

#pragma pack(1)

struct node
{
    int data;
    struct node *next;
};

typedef struct node NODE;
typedef struct node *PNODE;

class SinglyLL
{
    public:
        PNODE first;
        int iCount;

        SinglyLL()
        {
            cout<<"Object of SinglyLL created successfully\n";
            first = NULL;
            iCount = 0;
        }

        void InsertFirst(int iNo)
        {
            PNODE newn = new NODE;

            newn->data = iNo;
            newn->next = first;

            first = newn;
            iCount++;
        }

        void InsertLast(int iNo)
        {
            PNODE newn = new NODE;
            PNODE temp = NULL;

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

                temp->next = newn;
            }

            iCount++;
        }

        void Display()
        {
            PNODE temp = first;

            while(temp != NULL)
            {
                cout<<"| "<<temp->data<<" | -> ";
                temp = temp->next;
            }

            cout<<"NULL\n";
        }

        int Count()
        {
            return iCount;
        }
};

int main()
{
    int iRet = 0;

    SinglyLL obj;

    obj.InsertFirst(51);
    obj.InsertFirst(21);
    obj.InsertFirst(11);

    obj.Display();

    iRet = obj.Count();
    cout<<"Number of Nodes: "<<iRet<<endl;

    obj.InsertLast(101);
    obj.InsertLast(111);
    obj.InsertLast(121);

    obj.Display();

    iRet = obj.Count();
    cout<<"Number of Nodes: "<<iRet<<endl;

    return EXIT_SUCCESS;
}