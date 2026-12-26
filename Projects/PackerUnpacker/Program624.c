#include <stdio.h>
#include<stdlib.h>
#include<fcntl.h>   // file control
#include<unistd.h>  //Universal standard
#include<string.h>

int main()

{
 int fd = 0;
 int iRet = 0;
 char Arr[20] = {'\0'};
 fd = open("lb.txt",O_RDONLY);

 if (fd == -1)
 {
  printf("Ubable to oprn file");
  return EXIT_FAILURE;

 }
 else
 {
  printf("files get successfully open with fd: %d\n",fd);
  
  lseek(fd,10,SEEK_SET);   // random access 
  //SEEK_SET   starting
  //SEEK_END   ending
  //SEEK_CUR    current
  iRet =read(fd,Arr,10);
  printf("Number of bytes successfully read from file : %d\n",iRet);
  //printf("Data from file :%s \n",Arr);

//0 std -in keyboard
//1 - std out - console,screen,monitor
//3- stderr  console,screen,monitor
  write(1,Arr,iRet);    

  close(fd);
 }
   return EXIT_SUCCESS;
}