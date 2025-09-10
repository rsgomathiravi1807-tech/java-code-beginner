
import java.util.*;


class Even{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);

System.out.print("Enter the number: ");
int num = scan.nextInt();

if(num%2==0){
System.out.println("This number is Even");
}
else{
System.out.println("This number is Odd");
}

}
}

class Twolargest{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);

System.out.print("Enter Number1: ");
int a = scan.nextInt();
System.out.print("Enter Number2: ");
int b = scan.nextInt();

if(a>b){
System.out.println("a is the Largest Number");
}
else{
System.out.print("b is the Largest Number");
}

}
}


class Leapyear{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);

System.out.print("Enter Year");
int a = scan.nextInt();

if(a%4==0){
System.out.println("This is leap year");
}
else{
System.out.println("This is not leap year");
}



}
}

class Threelargest{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);

System.out.print("Enter Number1");
int a = scan.nextInt();
System.out.print("Enter Number2");
int b = scan.nextInt();
System.out.print("Enter Number3");
int c = scan.nextInt();

if (a>b && b>c){
System.out.print("a is greater than b and c");
}
else if (a<b && b>c){
System.out.print("b is greater than a and c");
}
else{
System.out.print("c is greater than a and b");
}

}
}


class Voting{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);

System.out.print("Enter Age");
int a = scan.nextInt();

if (a>=18){
System.out.print("Your eligible to vote");
}
else{
System.out.print("Your not eligble to vote");
}
 
}
}

class Grade{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);

System.out.println("Enter Subject");
String a = scan.nextLine();
System.out.println("Enter Mark");
int b = scan.nextInt();

if (90<=100){
System.out.println("A Grade");
}
else if (80<=89){
System.out.println("B Grade");
}
else if (70<=79){
System.out.println("C Grade");
}
else if (60<=69){
System.out.println("D Grade");
}
else{
System.out.println("Fail");
}

}

}

class Multiply{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);
System.out.print("Enter Number");
int a = scan.nextInt();
if (a%7==0){
System.out.print("The number is multiple by 7");
}
else{
System.out.print("The number is not multiple by 7");
}
}

}


class Divisible{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);

System.out.print("Enter a Number");
int a = scan.nextInt();

if(a%3==0 && a%5==0){
System.out.print("This number is divisible by 3 and 5");
}
else{
System.out.print("This number is not divisible by 3 and 5");
}

}
}


class Vowels{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);

System.out.print("Enter Characters");
char d = scan.nextLine().charAt(0);

if (d=='a' || d=='e' || d=='i' || d=='o' || d=='u' || d=='A'| d=='E' || d=='I' || d=='O' || d=='u'){
System.out.print("d is Vowels");
}
else{
System.out.print("d is not Vowels");
}

}
}
