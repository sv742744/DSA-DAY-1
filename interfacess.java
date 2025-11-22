class whatsapp{
    public static void aa(){
        System.out.println("chatting");
    }
    public static void bb(){
        aa();
        System.out.println("calling");
    }
    public static void cc(){
        bb();
        System.out.println("post status");
    }
    public static void dd(){
        cc();
        System.out.println("meta ai");
    }
}
class interfacess{
    public static void main(String args[]){
        whatsapp w=new whatsapp();
        w.dd();
    }
} 