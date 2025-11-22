class fibonaci_series{
    public static void main(String arg[]){
        int a=0;
        int b=1;
        System.out.println("fibbonacci series");
        for(int i=0;i<=10;i++){
            System.out.print(a+" ");
            int temp=a+b;
            a=b;
            b=temp;
        }
    }
}