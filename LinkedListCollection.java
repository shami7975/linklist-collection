/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


import java.util.LinkedList;
import java.util.Collection;

import java.util.Collection;

public class LinkedListCollection {
    public static void main(String[] args) {
        // LinkedList used as a Collection
        Collection<String> names = new LinkedList<>();

        // Adding elements
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("Diana");

        // Display all elements
        System.out.println("Names in the collection:");
        for (String name : names) {
            System.out.println(name);
        }

        // Check if the collection contains an element
        System.out.println("\nContains 'Bob'? " + names.contains("Bob"));

        // Remove an element
        names.remove("Alice");

        // Display size
        System.out.println("Size after removal: " + names.size());

        // Clear the collection
        names.clear();

        // Check if empty
        System.out.println("Is collection empty? " + names.isEmpty());
    }
}

