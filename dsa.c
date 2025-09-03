#include<stdio.h>

void display(int a[], int*);
void Insert(int a[], int*);
void Delete(int a[], int*);
int main(){
    int a[100],ch, n;
    printf("Enter how many numbers:\n");
    scanf("%d", &n);

    printf("Enter elements of array:\n");
    for(int i=0; i<n; i++){
        scanf("%d", &a[i]);
    }


    while (1)
    {
        printf("\nMenu:\n");
        printf("1. To Display array elements:\n");
        printf("2. To insert an item in any position:\n");
        printf("3. To delete an element:\n");
        printf("4. Exit:\n");

        printf("Enter your choice:\n");
        scanf("%d", &ch);

        switch(ch){
            case 1:
            display(a, &n);
            break;


            case 2:
            Insert(a, &n);
            break;

            case 3:
            Delete(a, &n);
            break;

            case 4:
            printf("Exiting the program:\n");
            return 0;

            default:
            printf("Invalid choice:\n");
            
        }
      
    }
    
}


void display(int a[], int* n){
    printf("Original array:\n");
    for(int i=0; i<*n; i++){
        printf("%d\t", a[i]);
    }
}


void Insert(int a[], int* n){
    int pos, num;
    printf("\nEnter position to insert a number:\n");
    scanf("%d", &pos);

    printf("Enter a number to be insert:\n");
    scanf("%d", &num);


    for(int i=*n; i>pos; i--){
        a[i]= a[i-1];
    }

    a[pos]= num;
    (*n)++;


    printf("Array after inserting a number:\n");
    for(int i=0; i<*n; i++){
        printf("%d\t", a[i]);
    }
}

void Delete(int a[], int* n){
    
int pos;
    printf("\nEnter position:\n");
    scanf("%d", &pos);

    for(int i=0; i<*n; i++){
        if(i>=pos){
            a[i]= a[i+1];
        }
    }
    (*n)--;


    for(int i=0; i<*n; i++){
        printf("%d\t", a[i]);
    }
}

