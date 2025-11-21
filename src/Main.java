import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
        System.out.print("pr Введите автора которого ищете\n");
        Scanner input = new Scanner(System.in);
        Library[] libs =
                {
                        new Library("Александрийская библиотека", new Book[]
                                {
                                        new Book("Теория вероятностей", "А. А. Гусак", "1999 г"),
                                        new Book("Справочник по строительству в Minecraft", "Mojang", "2023 г")
                                }),
                        new Library("Минская Библиотека", new Book[]
                                {
                                        new Book("Высшая математика том 1", "А. А. Гусак", "1970 г"),
                                        new Book("Руководство по мобам", "Mojang", "2015")
                                })
                };
        String findedAuthor = input.nextLine();
        for (int i = 0; i < libs.length; i++)
            for (int j = 0; j < libs[i].books.size(); j++)
                if (libs[i].books.get(j).author.equals(findedAuthor))
                    System.out.print(libs[i].books.get(j) + "\n");
        //System.out.print(findedAuthor);
        System.out.print("\nПока не будет введена пустая строка, будут вводиться книги\n");
        String loop = input.nextLine();
        while (!loop.equals(""))
        {
            int k;
            System.out.print("Выберите номер библиотеки\n");
            for (int i = 0; i < libs.length; i++)
            {
                System.out.print(i + ". " + libs[i].name + "\n");
            }
            k = Integer.parseInt(input.nextLine());
            System.out.print("Введите название книги\n");
            String name = input.nextLine();
            System.out.print("Введите автора книги\n");
            String author = input.nextLine();
            System.out.print("Введите дату выхода книги\n");
            String date = input.nextLine();
            libs[k].books.add(new Book(name, author, date));
            System.out.print("Ещё?\n");
            loop = input.nextLine();
        }
        for (int i = 0; i < libs.length; i++)
            System.out.print(libs[i] + "\n");
    }
}
