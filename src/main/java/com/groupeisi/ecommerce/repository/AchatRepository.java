package com.groupeisi.ecommerce.repository;

import com.groupeisi.ecommerce.config.HibernateUtil;
import com.groupeisi.ecommerce.entities.Achat;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class AchatRepository extends Repository<Achat> implements IAchatRepository {

    public AchatRepository() {
        super(Achat.class);
    }

    @Override
    public Achat get(Long id) {
        Session session = HibernateUtil.getSession();
        try {
            Query<Achat> q = session.createQuery(
                    "select a from Achat a join fetch a.user join fetch a.product where a.id = :id",
                    Achat.class
            );
            q.setParameter("id", id);
            return q.uniqueResult();
        } finally {
            session.close();
        }
    }

    @Override
    public List<Achat> getAll() {
        Session session = HibernateUtil.getSession();
        try {
            Query<Achat> q = session.createQuery(
                    "select distinct a from Achat a join fetch a.user join fetch a.product",
                    Achat.class
            );
            return q.list();
        } finally {
            session.close();
        }
    }
}
