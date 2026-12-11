#include<stdio.h>
#include<stdlib.h>


void Display()
{
   static int iCnt = 1;  // issue reseloved using static storage class specifier in C11 standard

    if(iCnt <= 3)
    {
        printf("Jay Ganesh\n");
        iCnt++;
        Display();
    }
}

int main()
{
    Display();

    return EXIT_SUCCESS;
}
