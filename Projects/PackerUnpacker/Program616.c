#include <stdio.h>
#include<stdlib.h>
#include<fcntl.h>   // file control
#include<unistd.h>  //Universal standard

int main()

{
 int fd = 0;
 char Arr[] = "Jay Mata Di...";
 fd = open("lb.txt",O_RDWR);

 if (fd == -1)
 {
  printf("Ubable to oprn file");
  return EXIT_FAILURE;

 }
 else
 {
  printf("files get successfully open with fd: %d\n",fd);
  write(fd,Arr,14);

  close(fd);
 }
   return EXIT_SUCCESS;
}