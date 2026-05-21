
public class javaBasicLab3 {
    public static void main(String [] args){
        hinhChuNhat cn = new hinhChuNhat(3.55, 2.660);
        System.out.println("Chu vi hinh chu nhat cn la:" + cn.chuVi());
        System.out.println("Dien tich hinh chu nhat cn la:" + cn.dienTich());

        System.out.println("------------------------------");
        HinhTron tron = new HinhTron(5.99);
        System.out.println("Chu vi hinh tron la:" + tron.chuVi());
        System.out.println("Dien tich hinh tron la:" + tron.dienTich());

        System.out.println("--------------------------------");
        Family f = new Family();
        f.showAge();
    }

    public static class hinhChuNhat{
        private double chieuDai;
        public void setChieuDai(double d){
            this.chieuDai = d;
        }
        public double getChieuDai(){
            return this.chieuDai;
        }
        
        private double chieuRong;
        public void setChieuRong(double r){
            this.chieuRong = r;
        }
        public double getChieuRong(){
            return this.chieuRong;
        }

        public hinhChuNhat(double d, double r){
            this.chieuDai = d;
            this.chieuRong = r;
        }

        public double chuVi(){
            return (this.chieuDai + this.chieuRong)* 2;
        }

        public double dienTich(){
            return (this.chieuDai * this.chieuRong);
        }
    }

    public static class HinhTron{
        private double r;

        public HinhTron(double r) {
            this.r = r;
        }

        public double chuVi(){
            return (this.r * 2 * Math.PI);
        }

        public double dienTich(){
            return (Math.pow(r, 2) * Math.PI);
        }
        
    }

    public static class Family{
        public void showAge(){
            int dadAge = 50;
            int monAge = 45;
            int first = 16;
            int second = 14;
            int last = 12;
    
            double avgAge = (double)(dadAge + monAge + first + second + last) / 5;

            System.out.println("Tuoi trung binh cua gia dinh la:" + avgAge);
        }
    }
}

