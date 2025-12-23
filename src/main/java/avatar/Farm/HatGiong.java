package avatar.Farm;

import avatar.lib.KeyValue;

import java.util.Vector;

public class HatGiong {
    private int id;          
    private int soluong;    

    public HatGiong(int id, int soluong) {
        this.id = id;
        this.soluong = soluong;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setSoluong(int soluong) {
        this.soluong = soluong;
    }

    public void printInfo() {
        System.out.println("ID Hạt giống: " + id + ", Số lượng: " + soluong);
    }
}
