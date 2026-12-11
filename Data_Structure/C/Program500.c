#include <stdio.h>
#include <stdlib.h>

typedef struct node 
{
int data;
struct node *next;
}NODE,*PNODE,**PPNODE;

void InserFirst(PPNODE first,int iNO)
{
   PNODE newn = NULL;
   newn = (PNODE)malloc(sizeof(NODE));
   newn->data = iNO;
   newn->next = NULL;
   
   if(*first == NULL )
   {
      *first = newn;
   }
   else
   {
      newn->next = *first;
      *first = newn;
   }

}
void InsertLast(PPNODE first,int iNO)
{
{
   PNODE newn = NULL;
   PNODE temp = NULL;
   newn = (PNODE)malloc(sizeof(NODE));
   newn->data = iNO;
   newn->next = NULL;
   
   if(*first == NULL )
   {
      *first = newn;
   }
   else
   {
      temp = *first;
      while (temp->next != NULL)
      {
         temp = temp->next;
      }
       temp->next = newn;
   }

}
}
void DeleteFirst(PPNODE first)

{
    PNODE temp = NULL;
if((*first) ==NULL)   // if linklist is empty
{
    return;
}
else if((*first) ->next ==NULL)  // if linklist contains one node 
{
   free(*first);
   *first = NULL;

}
else  // if linklist contains more than one node 
{
    temp = *first;
    *first =( *first)->next;
    free(temp);

}
}
void DeleteLast(PPNODE first)
{
PNODE temp = NULL;
if((*first) ==NULL)   // if linklist is empty
{
    return;
}
else if((*first) ->next ==NULL)  // if linklist contains one node 
{
   free(*first);
   *first = NULL;

}
else  // if linklist contains more than one node 
{
  temp = *first;
  while(temp->next->next != NULL)
  {
   temp = temp-> next;
  
  
  }

   free(temp->next);

}
 temp->next = NULL;
}
void Display(PNODE first)
{
    printf("Elements of the linklist are : \n");
    while(first != NULL)
    {
      printf("| %d | -> ",first-> data);
      first = first->next;

    }
    printf("NULL \n");
}
int Count(PNODE first)
{
      int iCount = 0;
     while(first != NULL)
    {
      iCount++;
      first = first->next;

    }

   return iCount;
}

void InseartAtPos(PPNODE first,int iNO,int iPos)
{
  int iSize = 0;
  int i = 0;
  PNODE newn = NULL;
  PNODE temp = NULL;
  
  iSize = Count(*first);

  if((iPos<0) ||(iPos>iSize+1))
  {
    printf("Invalid position \n");
    return;
  }
  else if (iPos == 1)
  {
   InserFirst(first,iNO);
  }
  else if(iPos == iSize+1)
  {
   InsertLast(first,iNO);
  
  }
  else
  {
    temp = *first;
    newn = (PNODE)malloc (sizeof(NODE));
    newn->data = iNO;
    newn->next = NULL;

    for(i = 1; i< iPos-1;i++)
    {
      temp = temp->next;

    }
    newn->next = temp->next;
    temp->next = newn;
  }
 
}

void DeleteAtPos(PPNODE first,int iPos)
{
  
}

int main()
{

   PNODE head = NULL;
   int iRet =0;

   InserFirst(&head,51);
   InserFirst(&head,21);
   InserFirst(&head,11);
  
   Display(head);

   iRet = Count(head);
   printf("Number of nodes are: %d \n", iRet );
   
   InsertLast(&head,101);
   InsertLast(&head,111);
   

   Display(head);

   iRet = Count(head);
   printf("Number of nodes are: %d \n", iRet );

   InseartAtPos(&head,105,5);
   Display(head);

   iRet = Count(head);
   printf("Number of nodes are: %d \n", iRet );



    return EXIT_SUCCESS;
}
