package com.example.interview_preparation;

import java.io.Serializable;

import java.io.*;

class Singleton implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final Singleton INSTANCE =
            new Singleton();

    Singleton() {
    }

    public static Singleton getInstance() {
        return INSTANCE;
    }

    // Prevent Singleton breaking during deserialization
    protected Object readResolve() {
        return INSTANCE;
    }
}

public class SingletonSerializationDemo {

    public static void main(String[] args) throws Exception {

        Singleton s1 = Singleton.getInstance();

        // Serialization
        ObjectOutputStream oos =
                new ObjectOutputStream(
                        new FileOutputStream("singleton.ser"));

        oos.writeObject(s1);
        oos.close();

        // Deserialization
        ObjectInputStream ois =
                new ObjectInputStream(
                        new FileInputStream("singleton.ser"));

        Singleton s2 =
                (Singleton) ois.readObject();

        ois.close();

        System.out.println("S1 HashCode : " + s1.hashCode());
        System.out.println("S2 HashCode : " + s2.hashCode());

        System.out.println(s1 == s2);
    }
}
