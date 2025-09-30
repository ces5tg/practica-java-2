package com.mycompany.mavenproject1;

public class Mavenproject1 {
    public static void main(String[] args) {
        HashTable tabla = new HashTable(5);

        tabla.put("Cesar", "123");
        tabla.put("Pacho", "456");
        tabla.put("teves", "789");
        tabla.put("Ana", "111");
        tabla.put("Jose", "222");

        System.out.println("Contenido de la tabla hash:");
        tabla.printTable();

        System.out.println("\nBuscar 'María': " + tabla.get("María"));
        System.out.println("Buscar 'Jose': " + tabla.get("Jose"));

        System.out.println("\nEliminando 'Pedro'...");
        tabla.remove("Pedro");

        System.out.println("\nTabla después de eliminar:");
        tabla.printTable();
    }
}
