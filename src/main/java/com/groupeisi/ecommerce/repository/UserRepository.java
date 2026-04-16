package com.groupeisi.ecommerce.repository;

import com.groupeisi.ecommerce.entities.User;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class UserRepository extends Repository<User> implements IUserRepository {

    public UserRepository() {
        super(User.class);
    }

    @Override
    public User findByEmail(String email) {
        Session session = com.groupeisi.ecommerce.config.HibernateUtil.getSession();
        try {
            Query<User> q = session.createQuery("from User u where u.email = :email", User.class);
            q.setParameter("email", email);
            return q.uniqueResult();
        } finally {
            session.close();
        }
    }
}
