package com;

public class Demo_28 {
    public void publicAccessModifier() {
        System.out.println("This is a PUBLIC access modifier — it can be accessed anywhere.");
    }

 
    private void privateAccessModifier() {
        System.out.println("This is a PRIVATE access modifier — accessible only within this class.");
    }

    
    protected void protectedAccessModifier() {
        System.out.println("This is a PROTECTED access modifier — accessible in the same package and subclasses.");
    }

  
    void defaultAccessModifier() {
        System.out.println("This is a DEFAULT  access modifier — accessible within the same package.");
    }

    public static void main(String[] args) {
        Demo_28 obj = new Demo_28();
        obj.publicAccessModifier();
        obj.privateAccessModifier();
        obj.protectedAccessModifier();
        obj.defaultAccessModifier();
    }
    
}
