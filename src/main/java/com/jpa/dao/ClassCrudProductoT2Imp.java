package com.jpa.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.jpa.interfaces.IProductoT2;
import com.jpa.modelo.TblProductoT2;

public class ClassCrudProductoT2Imp implements IProductoT2 {

	@Override
	public void registrarProducto(TblProductoT2 tblproducto) {
		// Establecemos conexión con la unidad de persistencia
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("exament2app");
		// Manejador de entidades según unidad de persistencia
		EntityManager em = conex.createEntityManager();
		
		// ***** Proceso de registro *****
		em.getTransaction().begin();
		em.persist(tblproducto); // Inserta el registro
		em.getTransaction().commit();
		em.close();
		
		System.out.println(" Producto registrado correctamente.");
	}

	@Override
	public void actualizarProducto(TblProductoT2 tblproducto) {
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("exament2app");
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		em.merge(tblproducto); // Actualiza el registro
		em.getTransaction().commit();
		em.close();
		
		System.out.println(" Producto actualizado correctamente.");
	}

	@Override
	public void eliminarProducto(TblProductoT2 tblproducto) {
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("exament2app");
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		TblProductoT2 elim = em.merge(tblproducto); // Se busca el producto antes de eliminar
		em.remove(elim);
		em.getTransaction().commit();
		em.close();
		
		System.out.println(" Producto eliminado correctamente.");
	}

	@Override
	public List<TblProductoT2> listadoProducto() {
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("exament2app");
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		List<TblProductoT2> listado = em.createQuery("select p from TblProductoT2 p", TblProductoT2.class).getResultList();
		em.getTransaction().commit();
		em.close();
		
		return listado;
	}

	@Override
	public TblProductoT2 buscarProducto(TblProductoT2 tblproducto) {
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("exament2app");
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		TblProductoT2 buscar = em.find(TblProductoT2.class, tblproducto.getIdproductot2());
		em.getTransaction().commit();
		em.close();
		
		return buscar;
	}
}
