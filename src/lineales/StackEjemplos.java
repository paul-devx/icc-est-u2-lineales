package lineales;

import java.util.Stack;

import models.Person;

public class StackEjemplos {
    
    public StackEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplos3();
        runEjemplo4();
    }

    private void runEjemplo4() {
        System.out.println("\nE4 -> Validador");
        //(a+b) - > TRUE
        //(a+b} - > TRUE
        //[a+b) - > TRUE
        //{(a)+(a+b)} - > TRUE
        //{(a)+(a+b)] - > FALSE
        //({a]+{a+b}) - > TRUE
        //{[a+(a+b)} - > FALSE

        String c = "([]{})";
        Stack<Character> s = new Stack<>();
        boolean valido = true;
        
        for (char c1 : c.toCharArray()) {
            if (c1 == '(' || c1 == '[' || c1 == '{') 
                s.push(c1);
            else if (c1 == ')' || c1 == ']' || c1 == '}') {
                if (s.empty()) {
                valido = false;
                break;
                }
                char u = s.pop();
                if ((c1 == ')' && u != '(') || (c1 == ']' && u != '[') || (c1 == '}' && u != '{')) {
                    valido = false;
                    break;
                }
            }
        }
        if (!s.empty()) valido = false;
    }
    
    private void runEjemplos3() {
        System.out.println("\nE3 -> Stack de Objetos");

        Stack<Person> stack = new Stack<>();

        stack.push(new Person(1, "Juan", 20));
        stack.push(new Person(2, "Maria", 22));
        stack.push(new Person(3, "Ana", 24));
        stack.push(new Person(4, "Pedro", 25));
        stack.push(new Person(5, "Juan", 30));

        System.out.println("Pila\t" + stack);
        Person p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamanio\t" + stack.size());

    }

    private void runEjemplo2() {
        System.out.println("\nE2 -> Stack");

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.pop());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t" + stack);
    }

    private void runEjemplo1() {
        System.out.println("E1- Stack con arreglo");

        int[] stack = new int[5];
        int size = 0; 
        
        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        //peek 
        System.out.println("top:" + stack[size-1]);

        //pop
        int value = stack[--size];

        System.out.println("Saque    -> " + value);
        System.out.println("New top  -> " + stack[size-1]);
        System.out.println("Tamanio: -> " + size);
        System.out.println("Tamanio: -> " + stack.length);
    }
}