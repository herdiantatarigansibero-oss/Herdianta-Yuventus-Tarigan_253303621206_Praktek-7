public class Main {
    public static void main(String[] args) {

        StudentRegistration reg = new StudentRegistration();

        try {
            // 1. Uji coba sukses
            reg.register("Andi", 20);

            // 2. Nama kosong
            reg.register("", 25);

            // 3. Umur di bawah 16
            reg.register("Budi", 14);

        } catch (InvalidNameException e) {
            System.out.println("Error Nama: " + e.getMessage());

        } catch (InvalidAgeException e) {
            System.out.println("Error Umur: " + e.getMessage());
        }
    }
}