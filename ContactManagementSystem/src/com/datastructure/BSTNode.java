package com.datastructure;

import com.entity.Contact;

public class BSTNode {
    String name;
    Contact contact;
    BSTNode left, right;

    public BSTNode (String name, Contact contact) {
        this.name = name;
        this.contact = contact;
        this.left  = null;
        this.right = null;
    }
}
