package com.lukmanov.collection.test;

import com.lukmanov.collection.hashmap.MyHashMap;

public class main {
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);
        map.put("David", 40);

        System.out.println("\n2. Получение элементов:");
        System.out.println("Alice: " + map.get("Alice"));
        System.out.println("Bob: " + map.get("Bob"));
        System.out.println("Несуществующий ключ: " + map.get("Eve"));

        System.out.println("\n3. Обновление элемента:");
        Integer oldValue = map.put("Alice", 26);
        System.out.println("Старое значение Alice: " + oldValue);
        System.out.println("Новое значение Alice: " + map.get("Alice"));

        System.out.println("\n4. Удаление элемента:");
        Integer removedValue = map.remove("Bob");
        System.out.println("Удаленное значение Bob: " + removedValue);
        System.out.println("Bob после удаления: " + map.get("Bob"));
    }
}
