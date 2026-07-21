package com.mycontacts.uc11;

public class Main {

    public static void main(String[] args) {

        TagService service =
                new TagService();

        service.addTag("Work");

        service.addTag("Family");

        service.addTag("Work");

        service.addTag("Friends");

        service.addTag("Family");

        service.displayTags();

    }

}