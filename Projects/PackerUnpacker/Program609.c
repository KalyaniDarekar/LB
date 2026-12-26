#include <stdio.h>
#include<stdlib.h>
#include<fcntl.h>   // file control


int main()
{
  int fd = 0;  //file descripter 
  fd = creat("Marvellous.txt",0777);


   return EXIT_SUCCESS;
}