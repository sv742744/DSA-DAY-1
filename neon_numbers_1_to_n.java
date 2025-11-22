class neon_numbers_1_to_n {
    public static void main(String args[]){
        for(int k=1;k<=1000;k++){
        int num=k;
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
            sum=sum+exp;
            num=num/10;
        }
        if(sum==temp){
            System.out.println(temp);
        }
    }
    }
}