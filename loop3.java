import java.util.Scanner;
class loop3{
public static void main(String args[]){
int i,j;
Scanner sc = new Scanner(System.in);
System.out.print("Enter No: ");
int no = sc.nextInt();
for(i=1,j=1;i<=no &&j<=no;i=i+2,j=j+3){
System.out.println("i is: "+i+" -j is : "+j);
}
}}
