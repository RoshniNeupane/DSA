
    #include<stdio.h>
void main(){
int *a[5];
printf("Enter elements :");
for(int i=0;i<5;i++){
   scanf("%d",&a[i]);

}
for(int i=0;i<5;i++){

    printf("Memory location of each array is &d",a[i]);

}
}



