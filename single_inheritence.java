class single_inheritence{
    public static void main(String arg[]){
        dog d=new dog();
        d.eat();
        d.bark();
    }
}
    class animal{
        public void eat(){
            System.out.println("animals eat food ");
        }
    }
    class dog extends animal{
        public void bark(){
            System.out.println("dog will bark");
        }
    }