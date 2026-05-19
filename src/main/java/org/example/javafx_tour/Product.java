package org.example.javafx_tour;

import java.io.Serializable;
import java.util.Scanner;

public class Product implements Serializable {
    private String product_id;
    private String product_name;
    private double product_price;
    private int product_total; // Dùng làm số lượng (slots)

    public Product() {}

    public Product(String product_id, String product_name, double product_price, int product_total) {
        this.product_id = product_id;
        this.product_name = product_name;
        this.product_price = product_price;
        this.product_total = product_total;
    }

    public String getProduct_id() { return product_id; }
    public void setProduct_id(String product_id) { this.product_id = product_id; }

    public String getProduct_name() { return product_name; }
    public void setProduct_name(String product_name) { this.product_name = product_name; }

    public double getProduct_price() { return product_price; }
    public void setProduct_price(double product_price) { this.product_price = product_price; }

    public int getProduct_total() { return product_total; }
    public void setProduct_total(int product_total) { this.product_total = product_total; }

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ID: "); product_id = sc.nextLine();
        System.out.print("Nhap ten: "); product_name = sc.nextLine();
        System.out.print("Nhap gia: "); product_price = sc.nextDouble(); sc.nextLine();
        System.out.print("Nhap so luong: "); product_total = sc.nextInt();
    }
}