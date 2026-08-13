package md02_ss01_bai2;

import java.util.Scanner;

public class Vat_suppermarket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double VAT_RATE = 0.08;
        final double DISCOUNT_RATE = 0.05;
        System.out.println("nhập tên mặt hàng 1");
        String product1 = sc.nextLine();
        System.out.println("nhập giá mặt hàng 1");
        double price1 = sc.nextDouble();
        sc.nextLine();
        System.out.println("nhập tên mặt hàng 2");
        String product2 = sc.nextLine();
        System.out.println("nhập giá tiền mặt hàng 2: ");
        double price2 = sc.nextDouble();
        sc.nextLine();

        System.out.println("nhập tên mặt hàng 3");
        String product3 = sc.nextLine();
        System.out.println("nhập giá tiền mặt hàng 3");
        double price3 = sc.nextDouble();
        sc.nextLine();

        // tổng tiền hàng 1, 2, 3

        double subtotal = 0;
        subtotal += price1;
        subtotal += price2;
        subtotal += price3;

        // tiền thuế vat
        double vatamount = subtotal * VAT_RATE;
        // tiền chiết khấu

        double discountamount = subtotal * DISCOUNT_RATE;
        // tổng tiền thanh toán
        double totalamount = subtotal + vatamount - discountamount;

        // in hóa đơn.
        System.out.printf("""
                =====================================================================
                                      HÓA ĐƠN THANH TOÁN MINIMART
                =====================================================================
                STT | Tên mặt hàng                   | Thành tiền (VNĐ)
                ---------------------------------------------------------------------
                1   | %-30s        |                      %,15.2f
                2   | %-30s      |                      %,15.2f
                3   | %-30s      |                      %,15.2f
                ---------------------------------------------------------------------
                TỔNG TIỀN HÀNG (SUBTOTAL)            :                    %,15.2f
                THUẾ GTGT (VAT 8%%)                   :                      %,15.2f
                CHIẾT KHẤU THÀNH VIÊN (5%%)           :                      %,15.2f
                =====================================================================
                TỔNG TIỀN THANH TOÁN (TOTAL)         :                     %,15.2f
                =====================================================================
                       Cảm ơn Quý khách & Hẹn gặp lại tại MiniMart!
                =====================================================================
                """,
                product1, price1,
                product2, price2,
                product3, price3,
                subtotal,
                vatamount,
                discountamount,
                totalamount
        );
    }

}
