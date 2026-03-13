import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class hwss0602 {
    public static String fullName, email, phone, password;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("******************** QUẢN LÝ NGƯỜI DÙNG ********************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int n = Integer.parseInt(sc.nextLine());
            switch (n) {
                case 1:
                    System.out.println("Nhập thông tin người dùng:");
                    System.out.print("Full name: ");
                    fullName = sc.nextLine();
                    System.out.print("Email: ");
                    email = sc.nextLine();
                    System.out.print("Phone number: ");
                    phone = sc.nextLine();
                    System.out.print("Password: ");
                    password = sc.nextLine();
                    break;
                case 2:
                    if (fullName != null && !fullName.trim().isEmpty()) {
                        StringTokenizer st = new StringTokenizer(fullName.trim().toLowerCase());
                        StringBuilder sb = new StringBuilder();
                        while (st.hasMoreTokens()) {
                            String w = st.nextToken();
                            sb.append(Character.toUpperCase(w.charAt(0)));
                            sb.append(w.substring(1));
                            sb.append(" ");
                        }
                        fullName = sb.toString().trim();
                        System.out.println("Họ tên sau khi chuẩn hóa: "+fullName);
                    }
                    else {
                        System.out.println("Vui lòng cập nhật đầy đủ thông tin người dùng!");
                    }
                    break;
                case 3:
                    if (email != null && !email.trim().isEmpty()) {
                        Pattern p;
                        Matcher m;
                        p = Pattern.compile("^[a-zA-Z][._\\w]*@\\w{3,}\\.\\w{2,5}(.\\w{2,5})?$");
                        m = p.matcher(email);
                        if (m.find()) {
                            System.out.println("Email này hợp lệ!");
                        } else {
                            System.out.println("Email này không hợp lệ!");
                        }
                    }
                    else {
                        System.out.println("Vui lòng cập nhật thông tin email cần kiểm tra!");
                    }
                    break;
                case 4:
                    if (phone != null && !phone.trim().isEmpty()) {
                        Pattern p1;
                        Matcher m1;
                        p1 = Pattern.compile("^0[0-9]{9}$");
                        m1 = p1.matcher(phone);
                        if (m1.find()) {
                            System.out.println("Số điện thoại hợp lệ!");
                        } else {
                            System.out.println("Số điện thoaị không hợp lệ!");
                        }
                    }
                    else {
                        System.out.println("Vui lòng cập nhật thông tin số điện thoại cần kiểm tra!");
                    }
                    break;
                case 5:
                    if (password != null && !password.trim().isEmpty()) {
                        Pattern p2;
                        Matcher m2;
                        p2 = Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&+=]).{8,}$");
                        m2 = p2.matcher(password);
                        if (m2.find()) {
                            System.out.println("Mật khẩu hợp lệ!");
                        } else {
                            System.out.println("Mật khẩu không hợp lệ!");
                        }
                    }
                    else {
                        System.out.println("Vui lòng cập nhật thông tin mật khẩu cần kiểm tra!");
                    }
                    break;
                case 6:
                    System.out.println("Tạm biệt!");
                    System.exit(0);
                default:
                    System.out.println("Vui lòng nhập đúng trong danh sách trên!");
            }
        }
    }
}
