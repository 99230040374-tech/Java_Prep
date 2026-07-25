import java.util.Scanner;
class pat4{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);

int no=sc.nextInt();
int a=1;

for(int i=no;i>1;i--){
	for(int j=1;j<=i;j++){
	System.out.print(j+" ");
		
	}
System.out.println("");
}
for(int i=1;i<=no;i++){
	for(int j=1;j<=i;j++){
	System.out.print(j+" ");
		
	}
System.out.println();
}
}}