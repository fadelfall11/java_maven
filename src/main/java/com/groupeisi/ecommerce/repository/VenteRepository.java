package com.groupeisi.ecommerce.repository;

import com.groupeisi.ecommerce.config.HibernateUtil;
import com.groupeisi.ecommerce.entities.Vente;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class VenteRepository extends Repository<Vente> implements IVenteRepository {

    public VenteRepository() {
        super(Vente.class);
    }

    @Override
    public Vente get(Long id) {
        Session session = HibernateUtil.getSession();
        try {
            Query<Vente> q = session.createQuery(
                    "select v from Vente v join fetch v.user join fetch v.product where v.id = :id",
                    Vente.class
            );
            q.setParameter("id", id);
            return q.uniqueResult();
        } finally {
            session.close();
        }
    }

    @Override
    public List<Vente> getAll() {
        Session session = HibernateUtil.getSession();
        try {
            Query<Vente> q = session.createQuery(
                    "select distinct v from Vente v join fetch v.user join fetch v.product",
                    Vente.class
            );
            return q.list();
        } finally {
            session.close();
        }
    }
}
