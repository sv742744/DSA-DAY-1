class neon_number_or_not{
    public static void main(String args[]){
        int num=135;
        int temp =num;
        int count=0;
        while(num!=0){
            int digit=num%10;
            num=num/10;
            count++;
        }
        num=temp;
        int sum=0;
        while(num!=0){
            int digit=num%10;
            int exp=1;
            for(int i=1;i<=count;i++){
                    exp=exp*digit;
            }
            count--;
            sum=sum+exp;
            num=num/10;
        }
        if(sum==temp){
            System.out.println(temp+"  is neon number");
        }
        else{
            System.out.println(temp+"  is not neon number");
        }
    }
}