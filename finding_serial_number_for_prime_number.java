class finding_serial_number_for_prime_number{
    public static void main(String args[]){
        int sn=5;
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
                if(sn==sln){
                    System.out.println(sln+") "+num);
                }
                sln++;
            }
            
        }
        
    }
}