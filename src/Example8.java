
public class Example8 {
    public static void main(String[] args) {
        int size = 10;
        char[] result = new char[size];

        char symbol = 'A';
        for (int i =0; i < result.length; symbol++){
            switch (symbol){
                case 'A':
                case 'E':
                case 'I':
                case 'O':
                case 'U':
                case 'Y':
                    break;
                default:
                    result[i] = symbol;
                    System.out.print(result[i]);
                    if (i < (result.length - 1)){
                        System.out.print(", ");
                    }
                    i++;
            }
        }
    }
}
