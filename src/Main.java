public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        int bmiIndex = service.calculate(56, 1.69);
        System.out.println(bmiIndex);
    }
}
