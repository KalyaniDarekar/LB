 //queue
#include<stdio.h>
#include<stdlib.h>

struct node 
{

    int data;
    struct node *next;
};

void enquque(struct node **first ,int iNo)     //InsertFirst
{
 struct node *newn = NULL;
 struct node *temp = NULL;
 newn = (struct node *)malloc(sizeof(struct node));

 newn->data = iNo;
 newn->next = NULL;
 if(*first == NULL)
 {
    *first = newn;
 }
 else
 {
 
 temp = *first;
 while(temp->next != NULL)
 {
   temp = temp->next;
   
 }
 temp->next = newn;
  }
 
}
int dequeue(struct node **first)     //DeleteFirst
{
   int iRet = 0;
   struct node *temp = NULL;
   
if(*first == NULL)     //stack is empty
{
   printf("stack is empty\n");
   return -1;
}
else    //contain at least one node 
{
   iRet = (*first)->data;
   temp = *first;
   *first =(*first)->next;
   free(temp);
   return iRet;

}
}
void Display(struct node *first)
{
   printf("ELements of queue are :");

   

   while(first != NULL)
   {
       printf("|  %3d  |-",first->data);
      first = first->next;
     
   }
  printf("\n");
}
int Count( struct node *first)
{
   int iCount = 0;
while(first != NULL)
    
   {
      iCount++;
      first = first->next;
     
   }
   return iCount;
}
int main()
{
    struct node *head = NULL;
    int iRet = 0;

     enquque(&head,11);
     enquque(&head,21);
     enquque(&head,51);
     enquque(&head,101);
     enquque(&head,111);
     enquque(&head,121);

      Display(head);

     iRet = dequeue(&head);
     printf("removed element is: %d \n",iRet);
     iRet = dequeue(&head);
     printf("removed element is: %d \n",iRet);

     Display(head);

     iRet = Count(head);
     printf("Number of elements in queue : %d \n",iRet);
       
    return EXIT_SUCCESS;
}