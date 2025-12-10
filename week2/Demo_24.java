// Write a program with public, protected, and private methods and
//  access them from subclasses and other classes.
 class  Demo_24  {
    public void display(){
        System.out.println("this is public method");
    }
    private void display1(){
        System.out.println("this is private method");
    }
    protected void display2(){
        System.out.println("this is protected method");
    }
    public static void main(String[] args) {
        Demo_24 obj=new Demo_24();
      obj.display();
      obj.display1();
      obj.display2();
    }
    
    
}
