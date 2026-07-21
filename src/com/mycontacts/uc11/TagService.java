package com.mycontacts.uc11;

import java.util.ArrayList;
import java.util.List;

public class TagService {

    private List<Tag> tags =
            new ArrayList<>();

    public void addTag(String name) {

        Tag tag =
                TagFactory.getTag(name);

        tags.add(tag);

    }

    public void displayTags() {

        System.out.println("Tags");

        for (Tag tag : tags) {

            System.out.println(tag);

        }

    }

}