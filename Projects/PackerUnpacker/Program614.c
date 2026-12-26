#include <stdio.h>
#include<stdlib.h>
#include<fcntl.h>   // file control
#include<unistd.h>  //Universal standard

int main()

{
 int fd = 0;
 //fd = open("lb.txt",O_RDWR);
 fd = open("lb.txt",O_CREAT,0777);
 if (fd == -1)
 {
  printf("Ubable to oprn file");
  return EXIT_FAILURE;

 }
 else
 {
  printf("files get successfully open with fd: %d\n",fd);
 }
   return EXIT_SUCCESS;
}