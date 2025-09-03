//to read array elements and display them
/*#include<stdio.h>
void main(){
int a[5],i;
printf("Enter array elements:");
for(i=0;i<5;i++){
    scanf("%d",&a[i]);

}
printf("Entered elements are:\n");
for(i=0;i<5;i++){
    printf("%d \t",a[i]);
}
}*/

//Write a program to accept the marks of 5 subjects, display all the marks and find the
//percentage.
/*#include<stdio.h>
void main(){
int marks[5],i,sum=0,per;
printf("Enter marks of 5 subject:\n");
for(i=0;i<5;i++){
    scanf("%d",&marks[i]);
}
printf("Marks are:\n");
for(i=0;i<5;i++){
    printf("%d \n",marks[i]);
    sum=sum+marks[i];
    per=sum/5;
}

printf("Percentage is %d",per);
//Write a program to find the memory location allocated by each array elements.
printf("Memory location allocated by each marks:\n");
for(i=0;i<5;i++){
    printf("%u \t",&marks[i]);
}
}*/
//Write a program to find the smallest and the largest element in the array
