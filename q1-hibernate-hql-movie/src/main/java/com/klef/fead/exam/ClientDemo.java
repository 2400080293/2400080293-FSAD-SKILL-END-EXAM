package com.klef.fead.exam;

import java.time.LocalDate;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClientDemo {

    public static void main(String[] args) {
        insertMovies();
        updateMovieById(101, "Updated Movie Name", "Available");
        displayMovies();
        HibernateUtil.shutdown();
    }

    private static void insertMovies() {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            session.merge(new Movie(101, "Pushpa", LocalDate.of(2021, 12, 17), "Released", "Action", 8.0));
            session.merge(new Movie(102, "RRR", LocalDate.of(2022, 3, 25), "Released", "Drama", 8.8));
            session.merge(new Movie(103, "Kalki", LocalDate.of(2024, 6, 27), "Released", "Sci-Fi", 7.5));

            transaction.commit();
            System.out.println("Movie records inserted successfully.");
        } catch (Exception exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            exception.printStackTrace();
        }
    }

    private static void updateMovieById(int id, String name, String status) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            String hql = "update Movie set name = ?1, status = ?2 where id = ?3";
            int rows = session.createMutationQuery(hql)
                    .setParameter(1, name)
                    .setParameter(2, status)
                    .setParameter(3, id)
                    .executeUpdate();

            transaction.commit();
            System.out.println(rows + " movie record updated successfully.");
        } catch (Exception exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            exception.printStackTrace();
        }
    }

    private static void displayMovies() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Movie> movies = session.createQuery("from Movie", Movie.class).list();
            movies.forEach(System.out::println);
        }
    }
}

