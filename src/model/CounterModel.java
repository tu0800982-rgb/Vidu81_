package model;
//Trong mô hình MVC thì model = phần xử lý dữ liệu
// Nhớ tra MVC là mô hình gì thì nó sẽ nói rõ 3 công dụng của MODEL, VIEW, CONTROLLER ( Quan trọng )

public class CounterModel {
private int value; // private = chỉ dùng ở bên trong class
public CounterModel() { //Đây là construcor (hàm khởi tạo)
	this.value = 0;
}
public int getValue() { //Get: xem số
	return value;
}
public void setValue(int value) { //Set: chỉnh số
	this.value = value;
}
public void increment() { //tăng giá trị lên 1
	this.value++;
}
public void decrement() { //giảm giá trị đi 1
	this.value--;
}
public void reset() { //Đặt lại về 0
	this.value = 0;
}
}
// Viết đúng thứ tự Model => View => Controller => test
// CounterModel: Lưu và xử lý dữ liệu
// CounterView: Hiển thị giao diện
// CounterListener: Xử lý khi bấm nút
// Test: Chạy chương trình

//🔥 Tổng kết MVC (cực quan trọng):User bấm → Controller → View → Model → View update

/*🧠 MVC là gì?
👉 MVC = Model – View – Controller
Nó là một mô hình thiết kế (design pattern) giúp bạn: Tách code ra thành 3 phần riêng biệt → dễ quản lý, dễ sửa, dễ mở rộng

🔷 1. Model (Dữ liệu + logic)
👉 Model = phần xử lý dữ liệu

Ví dụ trong calculator của bạn:
phép tính: 1 + 2
kết quả: 3

👉 Model sẽ làm:
int result = a + b;

💡 Hiểu đơn giản:
Model = “não”

🔷 2. View (Giao diện)
👉 View = phần hiển thị UI
Trong code của bạn:
JFrame
JButton
JTextField

👉 Tất cả cái bạn đang viết chính là View

💡 Hiểu:
View = “mặt ngoài”

🔷 3. Controller (Điều khiển)
👉 Controller = phần nhận sự kiện + xử lý
Ví dụ:
bấm nút 1
bấm +
bấm =

👉 Controller sẽ:
lấy dữ liệu từ View
gửi cho Model
trả kết quả về View

💡 Hiểu:
Controller = “người điều khiển”
*/