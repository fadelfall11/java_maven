package com.groupeisi.ecommerce.repository;

import com.groupeisi.ecommerce.config.HibernateUtil;
import com.groupeisi.ecommerce.entities.Produit;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class ProduitRepository extends Repository<Produit> implements IProduitRepository {

    public ProduitRepository() {
        super(Produit.class);
    }

    @Override
    public Produit get(Long id) {
        Session session = HibernateUtil.getSession();
        try {
            Query<Produit> q = session.createQuery(
                    "select p from Produit p join fetch p.user where p.id = :id",
                    Produit.class
            );
            q.setParameter("id", id);
            return q.uniqueResult();
        } finally {
            session.close();
        }
    }

    @Override
    public List<Produit> getAll() {
        Session session = HibernateUtil.getSession();
        try {
            Query<Produit> q = session.createQuery(
                    "select distinct p from Produit p join fetch p.user",
                    Produit.class
            );
            return q.list();
        } finally {
            session.close();
        }
    }

    @Override
    public Produit findByRef(String ref) {
        Session session = HibernateUtil.getSession();
        try {
            Query<Produit> q = session.createQuery("from Produit p where p.ref = :ref", Produit.class);
            q.setParameter("ref", ref);
            return q.uniqueResult();
        } finally {
            session.close();
        }
    }
}
