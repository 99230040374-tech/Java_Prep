import java.util.Scanner;
class pat8{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);

int no=sc.nextInt();

for(int i=no;i>0;i--){
	for(int j=1;j<=i;j++){
	if(i==j){
	System.out.print(" * ");
	}
	else{
	System.out.print(" ");
	}
	}
	
	
System.out.println();
}
for(int i=0;i<=no;i++){
for(int j=i;j>=1;j--){
	if(i==j){
	System.out.print(" * ");
	}
	else{
	System.out.print(" ");
	}
	}
System.out.println();
}
}}