class reverse_count_sum_of_integer{
    public static void main(String args []){
        int a=151;
        int rev=0;
        int sum=0;
        int count=0;
        int product=1;
        while(a!=0){
            int d=a%10;
            rev=rev*10+d;
            a=a/10;
            sum=sum+d;
            product=product*d;
            count++;

        }
        System.out.println("count of numbers is : "+count);
        System.out.println("reverse of the numbers is :"+rev);
        System.out.println("sum of the numbers is : "+sum);
        System.out.println("product of numbers is : "+product);
        if(a==rev){
            System.out.println("numbers is palindrome ");
        }
    }
}