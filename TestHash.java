package com.project;

import org.mindrot.jbcrypt.BCrypt;

public class TestHash {
    public static void main(String[] args) {

        String hashed = BCrypt.hashpw("0852", BCrypt.gensalt());

        System.out.println(hashed);
    }
}