class Main{
    public static void main(String[] args) {
        Account tk1 = new Account("B132", "Huynh Nhat Tan", 900);
        System.out.println(tk1);
        Account tk2 = new Account("G343", "Huynh Nhat Linh", 800);
        System.out.println(tk2);
        tk1.credit(100);
        System.out.println(tk1);
        tk1.debit(200);
        System.out.println(tk1);
        tk1.transferTo(tk2, 500);
        System.out.println(tk2);
        System.out.println(tk1);
    }
}
