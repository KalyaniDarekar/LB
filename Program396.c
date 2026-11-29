#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
// linear search
bool CheckPalindrome(int Arr[] , int iLength)
{
int iCnt = 0,iStart= 0,iEnd = 0;
bool bFlag = false;

iStart= 0;
iEnd = iLength-1;
bFlag = true;
while (iStart<iEnd)
{
 if (Arr[iStart] != Arr[iEnd])
  {
    bFlag = false;
    break;   //early exit
  }

}
 return bFlag ;
}


int main()
{

int *ptr = NULL;
int iSize = 0 , iCnt = 0;
bool bRet = false;


printf("Enter number of elements :\n");
scanf("%d",&iSize);

ptr = (int *) malloc (iSize *sizeof(int));

 
printf("Enter the elements :\n");
for (iCnt = 0; iCnt < iSize ; iCnt++)
{
scanf("%d",&ptr[iCnt]);
}


//function call
bRet = CheckPalindrome(ptr,iSize);
if(bRet==true)
{
printf("Array is palindrome \n");
}
else
{
printf("Array is not palindrome \n");
}

free(ptr);

    return EXIT_SUCCESS;
}

