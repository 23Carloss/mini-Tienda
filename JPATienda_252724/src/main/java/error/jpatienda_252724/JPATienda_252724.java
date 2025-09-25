/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package error.jpatienda_252724;

import DAO.ProductoDAO;
import models.Producto;

/**
 *
 * @author HP
 */
public class JPATienda_252724 {

    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();
        //insertar
        Producto p1 = new Producto();
        p1.setNombre("Coca cola");
        p1.setPrecio(15);
        dao.insertar(p1);
        Producto p3 = new Producto();
        p3.setNombre("Takis");
        p3.setPrecio(20);
        dao.insertar(p3);
        Producto p2 = new Producto();
        p2.setNombre("Chettos");
        p2.setPrecio(10);
        dao.insertar(p2);
        //obtener todos
        for(Producto p :dao.obtenerTodos()){
            System.out.println("Lista Productos");
            System.out.println(p.toString());
        }
        //Actualizar
        p1.setNombre("Coca cola - 600ml");
        p1.setPrecio(17);
        dao.actualizar(p1);
        System.out.println("Producto actualizado" + p1);
        
        //Buscar
        Producto productoEncontrado = dao.buscar(1);
        System.out.println("Producto encontrado:    " + productoEncontrado.toString());
        
        //Eliminar
        dao.eliminar(1);
        
    }
}
