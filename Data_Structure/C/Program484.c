#include<stdio.h>
#include<stdlib.h>
// with typedef

#pragma pack(1)
typedef struct node
{
    int data;              
    struct node *next;     
}NODE,*PNODE,**PPNODE;                         

int main ()
{
  struct node *ptr = NULL;

  
    return EXIT_SUCCESS;
}