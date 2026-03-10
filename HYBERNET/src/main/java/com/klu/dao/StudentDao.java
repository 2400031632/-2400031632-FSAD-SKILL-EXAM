package com.klu.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.Entity.Students;
import com.klu.util.StudentUtil;

public class StudentDao {
	public void saveStudent(Students st) {
		try (Session s = StudentUtil.getSessionFactory().openSession()) {
			Transaction tx = s.beginTransaction();
			s.save(st);
			tx.commit();

		} catch (Exception e) {
			System.out.print(e);
		}
	}

	public List<Students> getAllStudents() {
		try (Session s = StudentUtil.getSessionFactory().openSession()) {
			return s.createQuery("from Students", Students.class).list();
		}
	}

	public Students getById1(int id) {
		try (Session s = StudentUtil.getSessionFactory().openSession()) {
			return s.get(Students.class, id);
		}
	}

	public void updateStudents(Students st) {
		Transaction tx = null;
		try (Session s = StudentUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			s.merge(st);
			tx.commit();

		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		}
	}

	public void deleteStudents(int id) {
		Transaction tx = null;
		try (Session s = StudentUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			s.delete(id);
			tx.commit();

		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		}

	}

}
