package Task2;

@FunctionalInterface //добавьте аннотацию
interface Summator {
    int sum(int n1, int n2);
}

public class Practicum {

    public static void main(String[] args) {
        // сохраните лямбду в переменную
        // лямбда должна складывать два целых числа
        Summator summator = (n1, n2) -> n1 + n2;
        // допишите код, использующий лямбду
        //Лямбду нужно сохранить в переменную Summator summator, а затем вызвать у неё метод sum с аргументами 23 и 65.n`
        System.out.println("Сумма 23 и 65 равна " + summator.sum(23,65));
    }
}

