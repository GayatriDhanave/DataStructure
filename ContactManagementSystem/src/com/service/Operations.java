package com.service;

import com.datastructure.ContactBST;
import com.entity.Contact;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class Operations {
    Map<String, Contact> contactMap = new LinkedHashMap<>();
    Stack<Contact> stack = new Stack<>();
    Queue<Contact> queue = new LinkedList<>();

    public void addContact (String name, Long contactNumber) {
        Contact contact = new Contact(name, contactNumber);
        contactMap.put(name, contact);
        queue.add(contact);
        System.out.println("Contact Added!");
    }

    public void updateContact (String name, Long contactNumber) {
        if (contactMap.containsKey(name)) {
            contactMap.get(name).setContactNum(contactNumber);
            System.out.println("Contact Updated!");
        }
    }

    public void deleteContact (String name) {
        if (contactMap.containsKey(name)) {
            contactMap.remove(name);
            System.out.println("Contact deleted!");
        }
    }

    public Contact searchContact (String type, String data) {
        Contact contact = null;
        if (type.equalsIgnoreCase("name")) {
            contact = contactMap.get(data);
        } else if (type.equalsIgnoreCase("number")) {
            Long num = Long.valueOf(data);
            Set<Map.Entry<String, Contact>> entries = contactMap.entrySet();
            for (Map.Entry<String, Contact> entry : entries) {
                if (entry.getValue().getContactNum().equals(num)) {
                    contact = contactMap.get(entry.getKey());
                }
            }
        } else {
            return null;
        }
        stack.push(contact);
        return contact;
    }

    public void displayAllContact () {
        Set<String> strings = contactMap.keySet();
        for (String name : strings) {
            System.out.println("Name: " + name);
            System.out.println("Contact: " + contactMap.get(name).getContactNum());
            System.out.println("---------------------");
        }
    }

    public void recentSearch () {
        if (!stack.isEmpty()) {
            System.out.println("Recent searches:");
            System.out.println(stack.toString());
            System.out.println("---------------------------------------------------------------");
        }
    }

    public void recentlyAddedContacts () {
        if (!queue.isEmpty()) {
            System.out.println("Recently added: ");
            System.out.println(queue.toString());
        }
    }

    public void displayContactsUsingRecursion () {
        List<Contact> contacts = contactMap.values().stream().collect(Collectors.toList());
        displayContactsRecursive(contacts, contacts.size() - 1);
    }

    private void displayContactsRecursive (List<Contact> contacts, int i) {
        if (i < 0) {
            return;
        }
        System.out.println(contacts.get(i));
        displayContactsRecursive(contacts, i - 1);
    }

    public void displayInAplhabeticalOrder () {
//        LocalDateTime time1 = LocalDateTime.now();
//        System.out.println("Time started: " + time1);
        ContactBST bst = new ContactBST();
        for (Map.Entry<String, Contact> entry : contactMap.entrySet()) {
            bst.insert(entry.getKey(), entry.getValue());
        }
        bst.inorder();
//        LocalDateTime time2 = LocalDateTime.now();
//        System.out.println("Time ended: " + time2);
    }
}
