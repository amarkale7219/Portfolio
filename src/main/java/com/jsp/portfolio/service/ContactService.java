package com.jsp.portfolio.service;

import com.jsp.portfolio.dao.ContactDao;
import com.jsp.portfolio.dto.Contact;

public class ContactService {

    ContactDao dao = new ContactDao();

    public void saveContact(Contact contact) {
        dao.save(contact);
    }
}
