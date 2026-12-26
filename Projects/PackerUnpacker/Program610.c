#include <stdio.h>
#include<stdlib.h>
#include<fcntl.h>   // file control


int main()
{
  int fd = 0;  //file descripter 
  fd = creat("Marvellous.txt",0777);     //421 
  if(fd ==-1)
  {
    printf("Unable to create file \n");    
    return EXIT_FAILURE;

  }
  else
  {
    printf("File is suuccesfully created with fd : %d\n",fd );
  }


   return EXIT_SUCCESS;
}