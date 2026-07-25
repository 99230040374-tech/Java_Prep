import java.util.Scanner;
class pat9{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);

int no=sc.nextInt();

for(int i=1;i<=no;i++){
	for(int j=1;j<=i;j++){
	if((i+j)%2==0){
	System.out.print("0");
	}
	else{
	System.out.print("1");
}
	}
System.out.println();
}

}}