package Generics;

public class StackDemo {

    public static void main(String[] args){

        Stack <Integer>stack = new StackImpl();
        stack.push(1);
        stack.push(5);
        stack.push(6);
        stack.push(9);
        stack.push(2);
        stack.push(3);

        System.out.printf(stack.toList().toString());
        Stack<Integer> stackA = new StackImpl<>();
        stackA.push(3);
        stackA.push(4);
        stackA.push(5);
        System.out.printf(stackA.toList().toString());


        stack.addAll(stackA);
        int total = 0;
        while(!stack.empty()){
        total += stack.pop();

        }

        System.out.printf("Total: " + total);
        System.out.println(stack.toList());



    }
}