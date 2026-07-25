import java.util.Scanner;
class pat5{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);

int no=sc.nextInt();

for(int i=no;i>0;i--){
	for(int s=i;s<=no;s++){
	System.out.print(" ");
	}
	for(int j=1;j<=i;j++){
	System.out.print(j+" ");
	}
System.out.println();
}

for(int i=1;i<=no;i++){
	for(int s=i;s<=no;s++){
	System.out.print(" ");
	}
	for(int j=1;j<=i;j++){
	System.out.print(j+" ");
	}
System.out.println();
}

}}