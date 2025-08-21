package com.datastructure;

import com.entity.Contact;

public class ContactBST {

    private BSTNode root;

    public void insert(String name, Contact contact){
        root=insertRec(root, name, contact);
    }

    private BSTNode insertRec (BSTNode root, String name, Contact contact) {
        if(root==null){
            root=new BSTNode(name,contact);
            return  root;
        }
        if(name.compareToIgnoreCase(root.name)<0){
            root.left=insertRec(root.left, name, contact);
        }else {
            root.right=insertRec(root.right, name, contact);
        }
        return  root;
    }

    public void inorder(){
        inorderRec(root);
    }

    private void inorderRec (BSTNode root) {
       if(root!=null){
           inorderRec(root.left);
           System.out.println("Name: "+root.contact.getName());
           System.out.println("Contact: "+root.contact.getContactNum());
           System.out.println("----------------------");
           inorderRec(root.right);
       }
    }

}
