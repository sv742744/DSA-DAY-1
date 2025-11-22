class prime_number{
    public static void main(String args[]){
        int num=7;
        int count=0;
        for(int i=2;i<=num/2;i++){//for 
            if(num%i==0){
                count++;
            }
        }
        if(count==0){
            System.out.println("given "+num+" is prime number ");
        }
        else{
            System.out.println("given "+num+" is not a prime number ");

        }
    }
}