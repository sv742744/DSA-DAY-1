class prime_number_with_serial_number{
    public static void main(String args[]){
        int sln=1;
        for(int j=2;j<=50;j++){
            int num=j;
            int count=0;
            for(int i=2;i<=num/2;i++){//for 
                if(num%i==0){
                    count++;
                }
            }
            if(count==0){
                System.out.println(sln+") "+num);
                sln++;
            }
        }
        
    }
}