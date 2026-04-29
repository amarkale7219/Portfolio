package com.jsp.portfolio.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.jsp.portfolio.dto.Contact;
import com.jsp.portfolio.util.HibernateUtil;

public class ContactDao {

    public void save(Contact contact) {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(contact);

        tx.commit();
        session.close();
    }
}