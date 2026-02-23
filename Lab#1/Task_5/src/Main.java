public class Main {
    public static void main(String[] args){

        int[] numbers = {1, 2, 3, 2, 4, 1, 5};
        System.out.println("Унікальні елементи масиву: ");

        for (int i = 0; i < numbers.length; i++){
            boolean isUnique = true;

            for (int j = 0; j < numbers.length; j++){
                if (i != j && numbers[i] == numbers[j]){
                    isUnique = false;
                    break;
                }
            }
            if (isUnique){
                System.out.println(numbers[i] + " ");
            }
        }
    }
}
