// TODO: Entender melhor Generics
import java.util.function.Predicate;

class Calculator {

    static boolean validarIdade(Integer idade)  {
        return idade >= 18;
    
    }
}

class Main {

    public static void main(String[] args) {

    Predicate<Integer> ehMaiorDeIdade = Calculator::validarIdade;
       System.out.println(ehMaiorDeIdade.test(18));
    }
}
