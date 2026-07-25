import java.util.Scanner;
class loop4{
public static void main(String args[]){
//int i=1;
Scanner sc = new Scanner(System.in);
System.out.print("Enter No: ");
int no = sc.nextInt();
System.out.print("Enter table: ");
int table = sc.nextInt();
for(int i=1;i<=no;i++){
System.out.print(+i"*"+table+"="+(i*table));
}
}}
