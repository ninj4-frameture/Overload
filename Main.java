class Parent {
    public void sayHello() {
        System.out.println("How are you from Parent");
    }
}

class Child extends Parent {
    @Override
    public void sayHello() {
        System.out.println("I am fine from Child");
    }
}

class Main {
    public static void main(String[] args) {
        Parent p = new Child(); // for responding I am fine from child
        // Parent p = new Parent(); //for asking how are you from parent
        p.sayHello();
    }
}