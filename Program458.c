#include<stdio.h>
#include<stdlib.h>

void Display()
{
    // control recursion using static variable in c but cant use in java because java does not support static variable in method
    static int iCnt = 0;
    printf("Jay Ganesh... %d\n",iCnt);
    iCnt++;
    Display();
}

int main()
{
    Display();

    return EXIT_SUCCESS;
}