//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Task 1
        System.out.println("Задача 1");
        //Первый случай
        int age = 19;

        if(age >= 18)
        {
            System.out.println("Если возраст человека равен "+ age + " , то он совершеннолетний");
        }
        else
        {
            System.out.println("Если возраст человека равен " + age + " , то он ещё не достиг совершеннолетия, нужно немного подождать");
        }
        //Второй случай
        age = 15;

        if(age >= 18)
        {
            System.out.println("Если возраст человека равен "+ age + " , то он совершеннолетний");
        }
        else
        {
            System.out.println("Если возраст человека равен " + age + " , то он ещё не достиг совершеннолетия, нужно немного подождать");
        }
    }
}