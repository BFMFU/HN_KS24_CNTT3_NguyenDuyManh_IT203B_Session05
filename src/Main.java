import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ProductManager pm = new ProductManager();
		int choice =0;
		do {
			System.out.print("""
					================PRODUCT MANAGEMENT SYSTEM================
					1. Thêm sản phẩm mới 
					2. Hiển thị danh sách sản phẩm 
					3. Cập nhật số lượng theo ID
					4. Xóa sản phẩm đã hết hàng
					5. Thoát chương trình
					=========================================================
					Lựa chọn của bạn: 
					""");
			choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
				case 1:
					try {
						System.out.println("Nhập vào số lượng sản phẩm muốn thêm: ");
						int number = Integer.parseInt(sc.nextLine());

						for(int i = 0; i < number; i++){
							Product p = new Product();

							System.out.println("Nhập id: ");
							p.setId(Integer.parseInt(sc.nextLine()));

							System.out.println("Nhập tên: ");
							p.setName(sc.nextLine());

							System.out.println("Nhập giá: ");
							p.setPrice(Double.parseDouble(sc.nextLine()));

							System.out.println("Nhập số lượng: ");
							p.setQuantity(Integer.parseInt(sc.nextLine()));

							System.out.println("Nhập category: ");
							p.setCategory(sc.nextLine());

							pm.addNewProduct(p);
						}
					} catch (InvalidProductException e){
						System.out.println("Lỗi: " + e.getMessage());
					}
					break;
				case 2:
					pm.displayAllProducts();
					break;
				case 3:
					System.out.println("Nhập vào id muốn cập nhật số lượng: ");
					int id = Integer.parseInt(sc.nextLine());
					System.out.println("Nhập vào số lượng muốn thay đổi: ");
					int quantity = Integer.parseInt(sc.nextLine());
					pm.updateQuantityById(id, quantity);
					break;
				case 4:
					pm.deleteProductByQuantity();
					break;
				case 5:
					System.out.println("Thoát chương trình !!!");
					break;
				default:
					System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại!!!");
			}
		}while(choice!=5);
	}
}
