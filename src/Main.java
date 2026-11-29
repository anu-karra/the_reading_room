import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();
        String message = gson.toJson("Welcome to The Reading Room!");
        System.out.println(message);
    }
}
