class C {
    public void disp() {
        System.out.println("C");
    }
}

class A extends C {
    public void disp() {
        System.out.println("A");
    }
}

class B extends C {
    public void disp() {
        System.out.println("B");
    }
}

class D extends A {
    public void disp() {
        System.out.println("D");
    }

    public static void main(String[] args) {
        D obj = new D();
        obj.disp();
        B Obj1 = new B();
        Obj1.disp();
        A obj2 = new A();
        obj2.disp();
        C obj3 = new C();
        obj3.disp();
    }
}
