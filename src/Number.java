import java.math.BigInteger;

public class Number {
    private int base;
    private String value;

    // Constructor như trên bảng: Number(base, value) : Validate data
    public Number(int base, String value) {
        this.base = base;
        this.value = value.toUpperCase(); // Ensure standard format
    }

    public int getBase() {
        return base;
    }

    public String getValue() {
        return value;
    }

    // Phương thức convert như trên bảng: Number convert(new_base)
    // Logic: Chuyển từ base hiện tại -> Decimal (BigInteger) -> newBase
    // Convert method as above table: Number convert(new_base)
    // Logic: Convert from current base -> Decimal (BigInteger) -> newBase
    public Number convert(int newBase) {
        // Sử dụng BigInteger để xử lý số lớn như ghi chú trên bảng
        // Use BigInteger to handle large numbers as noted on the board
        // 1. Chuyển từ Base hiện tại sang Decimal (Base 10)
        // BigInteger tự động tính tổng lũy thừa cho mình
        // vi du this.value = "2F", this.base = 16
        // BigInteger decimalValue = new BigInteger("2F", 16);
        //Máy tính sẽ đọc chuỗi "2F" từ phải sang trái và nhân với lũy thừa của cơ số 16.
        //Ký tự F (vị trí 0): Trong hệ Hex, F tương ứng với giá trị 15.
        //Tính toán: 15×16^0=15
        //Ký tự 2 (vị trí 1):Giá trị là 2.
        //Tính toán: 2×16^1=32
        //decimalValue = 32+15=47
        //Lúc này biến decimalValue đang nắm giữ giá trị số học là 47 (hệ 10). Nó không còn là chuỗi "2F" nữa.
        BigInteger decimalValue = new BigInteger(this.value, this.base);
        
        // 2. Chuyển từ Decimal sang Base mới (newBase)
        // Hàm toString(radix) tự động thực hiện phép chia lấy dư
        // vi du newBase = 2 (Muốn chuyển sang nhị phân)
        // String newValue = decimalValue.toString(2).toUpperCase();
        //Quy trình chia (từ trên xuống dưới):
        //47÷2=23 (dư 1) Lấy số 1.
        //23÷2=11(dư 1) Lấy số 1.
        //11÷2=5(dư 1) Lấy số 1.
        //5÷2=2 (dư 1) Lấy số 1.
        //2÷2=1 (dư 0) Lấy số 0.
        //1÷2=0(dư 1) Lấy số 1.
        //Java sẽ ghép các số dư theo thứ tự ngược lại .
        //Chuỗi kết quả: "101111"
        String newValue = decimalValue.toString(newBase).toUpperCase();
        
        return new Number(newBase, newValue);
    }
}