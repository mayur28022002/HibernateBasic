package hibernateconnection2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

public class ProductDao {

    static EntityManager em = Connection.getEntityManager();

   
    public static void insert(Product p) {
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(p);
        et.commit();
    }

    // FIND BY ID
    public static void findById(int id) {
        Product p = em.find(Product.class, id);
        System.out.println(p);
    }

    // FIND BY QUANTITY
    public static void findByQuantity(int quantity) {
        String jpql = "SELECT p FROM Product p WHERE p.quantity = :quantity";
        TypedQuery<Product> query = em.createQuery(jpql, Product.class);
        query.setParameter("quantity", quantity);

        List<Product> list = query.getResultList();
        list.forEach(System.out::println);
    }

    // FIND BY QUANTITY AND PRICE
    public static void findByQuantityAndPrice(int quantity, Double price) {
        String jpql = "SELECT p FROM Product p WHERE p.quantity = :quantity AND p.price = :price";
        TypedQuery<Product> query = em.createQuery(jpql, Product.class);
        query.setParameter("quantity", quantity);
        query.setParameter("price", price);

        List<Product> list = query.getResultList();
        list.forEach(System.out::println);
        }
    
    //sortByPriceAsc
    
    public static void sortByPriceAsc(Double minPrice) {
        String jpql = "SELECT p FROM Product p WHERE p.price >= :price ORDER BY p.price ASC";
        TypedQuery<Product> query = em.createQuery(jpql, Product.class);
        query.setParameter("price", minPrice);

        List<Product> list = query.getResultList();
        list.forEach(System.out::println);
    }
    
    //sortByPriceDesc
    
    public static void sortByPriceDesc() {
        String jpql = "SELECT p FROM Product p ORDER BY p.price DESC";
        TypedQuery<Product> query = em.createQuery(jpql, Product.class);

        List<Product> list = query.getResultList();
        list.forEach(System.out::println);
    }
    
   public static void Bill() {
   String jpql="select price from Product p";
   Query query=em.createQuery(jpql);
   List<Product> al=query.getResultList();
   
   try {
	FileWriter fw=new FileWriter("Bill.txt");
	BufferedWriter bw = new BufferedWriter(fw);
	 bw.write("Medicine Bill "+LocalDate.now());
	  bw.newLine();
	  bw.write("==================");
	  bw.newLine();
	  double total=0;
	  for(Product i:al) {
		  double amt=i.getPrice*i.getQuantity();
		  total=total+amt;
		  bw.write(i.getName()+"|"+i.getPrice+" * "+i.getQuantity()+" ="+amt);
		  bw.newLine();
	  }
	  
	 bw.write("==================");
	 bw.newLine();
	 bw.write("Total amount"+total);
	 bw.newLine();
	 bw.write("==========================");
	 bw.close();
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
   
   }
    



    }

