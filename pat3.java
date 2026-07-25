import java.util.Scanner;
class pat3{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);

int no=sc.nextInt();
int a=1;
for(int i=1;i<=no;i++){
	for(int j=1;j<=i;j++){
	System.out.print(a+++" ");
	}
System.out.println();
}

}}