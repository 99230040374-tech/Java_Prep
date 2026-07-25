/*class A extends Thread{
public void run(){
System.out.println("From Thread A");
for(int i=1;i<=10;i++){
System.out.println("i is :"+i);
}
System.out.println("Exit From Thread A");
}
}

class B extends Thread{
public void run(){
System.out.println("From Thread B");
for(int j=1;j<=10;j++){
System.out.println("j is :"+j);
}
System.out.println("Exit From Thread B");
}
}

class C extends Thread{
public void run(){
System.out.println("From Thread C");
for(int k=1;k<=10;k++){
System.out.println("k is :"+k);
}
System.out.println("Exit From Thread C");
}
}

class main{
public static void main(String args[]){
A a=new A();
B b=new B();
C c=new C();
a.start();
b.start();
c.start();
}}

-------------------------------------------------------------

class A extends Thread{
public void run(){
System.out.println("From Thread A");
for(int i=1;i<=10;i++){
if(i==3)
Thread.currentThread().interrupt();
System.out.println("i is :"+i);
}
System.out.println("Exit From Thread A");
}
}

class B extends Thread{
public void run(){
System.out.println("From Thread B");
for(int j=1;j<=10;j++){
if(j==3)
Thread.yield();
System.out.println("j is :"+j);
}
System.out.println("Exit From Thread B");
}
}

class C extends Thread{
public void run(){
try
{
for(int k=1;k<=10;k++){
Thread.sleep(2000);
System.out.println("k is :"+k);
}
System.out.println("Exit From Thread C");
}

catch(Exception e){}
}}

class main{
public static void main(String args[]){
A a=new A();
B b=new B();
C c=new C();
a.start();
b.start();
c.start();
}}

-----------------------------------------------------------------

class main{
public static void main(String args[]){
Thread t=Thread.currentThread();
System.out.print("Current Thread name: "+t.getName());
System.out.print(t);

t.setName("Moulya,Yashuu");
t.setPriority(7);
System.out.println(t.getName());
System.out.println(t);
}}

---------------------------------------------------------------------

class Reporter{
synchronizaed void printReporter(int n,String s){
{
fora(int i=1;i<5;i++){
System.out.println(s+"-"+i);
try{
Thread.sleep(400);
}catch(Exception e){System.out.println(e);
}
}}}
class News extends Thread{
Reporter t;
public News(Reporter t){
this.t=t;
}
public void run(){
t.printReporter(5,"News");
}}
class Publish extends Thread{
Reporter t;
public Publish(Reporter t){
this.t=t;
}
public void run(){
t.printReporter(5,"Publish");
}}
public class main{
public static void main(String args[]){
Reporter obj=new News(obj);
Publish t2=newPublish(obj);
t1.start();
t2.start();
}
}
-------------------------------------------------------------*/

public class ThreadStates{
public static void main(String[] args){
Thread.State[] states=Thread.State.values();
for(Thread.State state : states){
System.out.println(state);
}
}
}
