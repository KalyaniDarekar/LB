#include <stdio.h>
#include<stdlib.h>
#include<fcntl.h>   // file control
#include<unistd.h>  //Universal standard

int main()

{
  unlink("Marvellous.txt");
   return EXIT_SUCCESS;
}