package com.jpa.test;

import java.util.Date;
import java.util.List;

import java.text.SimpleDateFormat;

import com.jpa.dao.ClassCrudProductoT2Imp;
import com.jpa.modelo.TblProductoT2;

public class TestProductoT2 {
public static void main(String[] args) {
        
        // Instanciamos el CRUD y el modelo
        ClassCrudProductoT2Imp crud = new ClassCrudProductoT2Imp();
        TblProductoT2 producto = new TblProductoT2();

        // *************************************
        //  REGISTRAR PRODUCTO
        // *************************************
        
        producto.setNombret2("Paracetamol 500mg");
        producto.setPreciot2(2.50);
        producto.setCantidadt2(150);
        producto.setNrolotet2("Lote-2025A");
        producto.setDescripciont2("Tabletas para el dolor y la fiebre");
        producto.setEstadot2("Activo");
        
        // Fechas (puedes ajustar según el formato)
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date venc = sdf.parse("2026-05-20");
            Date fabri = sdf.parse("2024-11-10");
            producto.setFechavencimt2(venc);
            producto.setFechafabrit2(fabri);
        } catch (Exception e) {
            e.printStackTrace();
        }

        crud.registrarProducto(producto);
        System.out.println(" Producto registrado correctamente en la BD.");
        

        // *************************************
        // ACTUALIZAR PRODUCTO
        // *************************************
        /*
        producto.setIdproductot2(1); // ID del producto a actualizar
        producto.setNombret2("Paracetamol 650mg");
        producto.setPreciot2(3.00);
        producto.setCantidadt2(200);
        producto.setNrolotet2("Lote-2026B");
        producto.setDescripciont2("Analgésico actualizado");
        producto.setEstadot2("Activo");
        
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");
        try {
            producto.setFechavencimt2(sdf2.parse("2026-12-10"));
            producto.setFechafabrit2(sdf2.parse("2024-10-15"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        crud.actualizarProducto(producto);
        System.out.println(" Producto actualizado correctamente en la BD.");
        */

        //
        //  ELIMINAR PRODUCTO
        // 
        /*
        producto.setIdproductot2(2); // ID del producto que quieres eliminar
        crud.eliminarProducto(producto);
        System.out.println(" Producto eliminado correctamente de la BD.");
        */

        //
        //  LISTAR PRODUCTOS
        // 
        List<TblProductoT2> lista = crud.listadoProducto();
        SimpleDateFormat sdfList = new SimpleDateFormat("dd/MM/yyyy");

        for (TblProductoT2 p : lista) {
            System.out.println(
                "ID: " + p.getIdproductot2() +
                " | Nombre: " + p.getNombret2() +
                " | Precio: " + p.getPreciot2() +
                " | Cantidad: " + p.getCantidadt2() +
                " | N° Lote: " + p.getNrolotet2() +
                " | Descripción: " + p.getDescripciont2() +
                " | Estado: " + p.getEstadot2() +
                " | F.Venc: " + (p.getFechavencimt2() != null ? sdfList.format(p.getFechavencimt2()) : "N/A") +
                " | F.Fab: " + (p.getFechafabrit2() != null ? sdfList.format(p.getFechafabrit2()) : "N/A")
            );
        }

        //
        //  BUSCAR PRODUCTO POR ID
        // 
        /*
        producto.setIdproductot2(1);
        TblProductoT2 encontrado = crud.buscarProducto(producto);
        if (encontrado != null) {
            System.out.println(" Producto encontrado:");
            System.out.println("Nombre: " + encontrado.getNombret2());
            System.out.println("Precio: " + encontrado.getPreciot2());
            System.out.println("Cantidad: " + encontrado.getCantidadt2());
        } else {
            System.out.println(" Producto no encontrado.");
        }
        */
    }
}
