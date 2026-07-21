package com.mycontacts.uc11;

import java.util.HashMap;
import java.util.Map;

public class TagFactory {

    private static Map<String, Tag> tags =
            new HashMap<>();

    public static Tag getTag(String name) {

        if (!tags.containsKey(name)) {

            tags.put(name, new Tag(name));

            System.out.println(
                    "New Tag Created : " + name);

        }

        return tags.get(name);

    }

}