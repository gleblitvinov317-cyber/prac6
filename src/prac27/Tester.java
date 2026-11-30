package prac27;

public class Tester {
    public static void main(String[] args) {

        // ===== Создаём таблицу =====
        HashTab hashTab = new HashTab(10);

        // ===== Задание 2: словарь из 10 элементов =====
        hashTab.hashTabAdd("Apple",  "Яблоко");
        hashTab.hashTabAdd("Banana", "Банан");
        hashTab.hashTabAdd("Cherry", "Вишня");
        hashTab.hashTabAdd("Date",   "Финик");
        hashTab.hashTabAdd("Fig",    "Инжир");
        hashTab.hashTabAdd("Grape",  "Виноград");
        hashTab.hashTabAdd("Kiwi",   "Киви");
        hashTab.hashTabAdd("Lemon",  "Лимон");
        hashTab.hashTabAdd("Mango",  "Манго");
        hashTab.hashTabAdd("Nut",    "Орех");

        System.out.println("=== Словарь из 10 элементов ===");
        System.out.println(hashTab);

        // ===== Задание 3: поиск по ключу =====
        System.out.println("\n=== Поиск по ключу ===");
        System.out.println("Apple  -> " + hashTab.hashTabLookup("Apple"));
        System.out.println("Kiwi   -> " + hashTab.hashTabLookup("Kiwi"));
        System.out.println("Mango  -> " + hashTab.hashTabLookup("Mango"));
        System.out.println("Pear   -> " + hashTab.hashTabLookup("Pear")); // null — нет такого

        // ===== Задание 3: удаление элемента =====
        System.out.println("\n=== Удаление ===");
        System.out.println("Удаляем Banana: " + hashTab.hashTabDelete("Banana")); // Банан
        System.out.println("Удаляем Pear:   " + hashTab.hashTabDelete("Pear"));   // null

        System.out.println("\nПосле удаления Banana:");
        System.out.println("Banana -> " + hashTab.hashTabLookup("Banana")); // null
        System.out.println(hashTab);

        // ===== Проверка обновления существующего ключа =====
        System.out.println("\n=== Обновление значения по существующему ключу ===");
        hashTab.hashTabAdd("Apple", "Зелёное яблоко");
        System.out.println("Apple -> " + hashTab.hashTabLookup("Apple"));
    }
}
