//print 10 times "coding hub"
class coding
{
 public static void main(String args[])
 {
   for(int i=0;i<=10;i++)
   {
    System.out.print("Coding Hub ");
   }
}
}

class coding1
{
 public static void main(String args[])
 {
   for(int i=1;i<=100;i++)
   {
    System.out.print("Java ");
    System.out.println("Programming ");
   }
}
}

//even and odd numbers between the range (100 to 1)
class coding3
{
 public static void main(String args[])
 {  
   int c=0,count=0; 
   System.out.println("Even number");
   for(int i=4438;i<903499;i+=2)
   {
    
    if(i%2==0)
    {
    c+=1;
    System.out.println(i);
    }
   }
   System.out.println("odd number");
  for(int i=4438;i<903499;i+=1)
    {
          if(i%2!=0)
    {
     count+=1;
  
    System.out.println(i);
    }
   } 
     System.out.println("count of odd numbers:"+count);
     System.out.println("count of even  numbers:"+c);
  

  }
}



//factorial of a number
class coding4
{
 public static void main(String args[])
 {
  int num=5,p=1;
  for(int i=5;i>=1;i--)
  {
   p*=i;
  }
  System.out.println("Factorial of 5: "+p);
}
}


class coding5
{
 public static void main(String args[])
 {
  
  for(int i=1;i<=100;i++)
  {  
   double n=Math.pow(i,2);
   System.out.println("Square number for:"+i+"= "+(int)n);
  }
for(int i=1;i<=100;i++)
  {  
   double c=Math.pow(i,3);
   System.out.println("cubic number for:"+i+"= "+(int)c);

  }

}
}
 

//Multiplication table
class coding6
{
 public static void main(String args[])
 {
 int num=29,p=1;
 for(int i=1;i<=10;i++)
 {
  p=num*i;
  System.out.println(num+"x"+i+"="+p);
 }
}
}
   



