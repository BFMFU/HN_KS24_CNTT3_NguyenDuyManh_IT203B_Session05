import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductManager {
	List<Product> products= new ArrayList<Product>();
	public void addNewProduct(Product product){
		for(Product p:products){
			if(p.getId()==product.getId()){
				throw new InvalidProductException("Product already exists");
			}
		}
		if(product.getName().isBlank()){
			throw new InvalidProductException("Product name is empty");
		} else if(product.getPrice()<=0){
			throw new InvalidProductException("Price is empty");
		} else if(product==null){
			throw new InvalidProductException("Product is null");
		}
		products.add(product);
	}
	public void displayAllProducts(){
		if(products.isEmpty()){
			System.out.println("There are no products");
		}
		for(Product p:products){
			System.out.println(p);
		}
	}
	public void updateQuantityById(int id, int quantity){
		Optional<Product> product= products.stream().filter(p->p.getId()==id).findFirst();
		if(product.isPresent()){
			product.get().setQuantity(quantity);
			System.out.println("Cập nhật số lượng thành công. ");
		} else{
			throw new InvalidProductException("Product not found");
		}
	}
	public void deleteProductByQuantity(){
		products = products.stream()
				           .filter(product -> product.getQuantity() > 0)
				           .collect(Collectors.toList());
	}
}
