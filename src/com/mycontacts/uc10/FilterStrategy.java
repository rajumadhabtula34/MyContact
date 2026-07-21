package com.mycontacts.uc10;

import java.util.List;
import com.mycontacts.uc4.Contact;

public interface FilterStrategy {

    void sort(List<Contact> contacts);

}