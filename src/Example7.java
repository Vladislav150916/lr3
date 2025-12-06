
public class Example7 {
    public static void main(String[] args) {
        int size = 10;
        char[] result = new char[size];

        char symbol = 'a';
        for (int i = 0; i < result.length; i++){
            result[i] = symbol;
            System.out.print(result[i]);
            if (i < (result.length - 1)){
                System.out.print(", ");
            }
            symbol += 2;
        }
        System.out.println("");
        for (int i = (result.length - 1); i >= 0; i--){
            System.out.print(result[i]);
            if (i > 0){
                System.out.print(", ");
            }
        }
    }
}
