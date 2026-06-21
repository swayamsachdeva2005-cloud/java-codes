import java.util.*;

class sw {
    int find(int cp) {
        int result = switch (cp) {
            case 1, 2, 3 -> {
                yield 10;
            }
            default -> 0;
        };
        return result;
    }
}
class Tata{

    public static void main(String[] args) {
        sw t1 = new sw();
        System.out.println(t1.find(1) );
    }
}