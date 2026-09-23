package main;

public class Main {
    public static void main(String[] args) {

        int[] test = {1, 2, 3};
        System.out.println(bezpecnyIndex(test, 1));
        System.out.println(bezpecnyIndex(test, 10));
    }

        static int bezpecnyIndex(int[] pole, int index){
            try{return pole[index];
                }catch (ArrayIndexOutOfBoundsException e){
                System.out.println("neplatný index");
                return -1;
            }
        }
    }