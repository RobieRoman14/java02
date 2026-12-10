public class HolaMundo {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Es obligatorio dar dos argumentos.");
            return;
        }

        System.out.println(
            "Hola " + args[0] + " " +
            "Tu color favorito es " + args[1]
        );
    }
}