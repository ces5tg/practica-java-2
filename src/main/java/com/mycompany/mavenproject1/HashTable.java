/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

/**
 *
 * @author cesar
 */
import java.util.LinkedList;

public class HashTable {
    // Cada posición del arreglo es una lista (para manejar colisiones)
    private LinkedList<Entry>[] buckets;
    private int size;


    public HashTable(int size) {
        this.size = size;
        buckets = new LinkedList[size];

        // Inicializamos cada posición con una lista vacía
        for (int i = 0; i < size; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    // guardamos la calve y el valor en esta clase
    private static class Entry {
        String key;
        String value;

        Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }


    private int hash(String key) {
        return Math.abs(key.hashCode() % size);
    }


    public void put(String key, String value) {
        int index = hash(key);
        LinkedList<Entry> bucket = buckets[index];

        for (Entry e : bucket) {
            if (e.key.equals(key)) {
                e.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value)); 
    }


    public String get(String key) {
        int index = hash(key);
        LinkedList<Entry> bucket = buckets[index];

        for (Entry e : bucket) {
            if (e.key.equals(key)) {
                return e.value;
            }
        }
        return null;
    }


    public void remove(String key) {
        int index = hash(key);
        LinkedList<Entry> bucket = buckets[index];

        bucket.removeIf(e -> e.key.equals(key));
    }


    public void printTable() {
        for (int i = 0; i < size; i++) {
            System.out.print("Bucket " + i + ": ");
            for (Entry e : buckets[i]) {
                System.out.print("[" + e.key + " → " + e.value + "] ");
            }
            System.out.println();
        }
    }
}
