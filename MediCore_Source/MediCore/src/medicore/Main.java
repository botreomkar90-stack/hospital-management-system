package medicore;

import medicore.auth.AuthManager;
import medicore.auth.User;
import medicore.managers.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static AuthManager auth = new AuthManager();
    static PatientManager patientMgr = new PatientManager();
    static DoctorManager doctorMgr = new DoctorManager();
    static AppointmentManager appointmentMgr = new AppointmentManager();
    static WardManager wardMgr = new WardManager();
    static PharmacyManager pharmacyMgr = new PharmacyManager();
    static BillingManager billingMgr = new BillingManager();

    public static void main(String[] args) {
        printBanner();
        while (true) {
            if (!auth.isLoggedIn()) {
                loginMenu();
            } else {
                showMainMenu();
            }
        }
    }

    static void printBanner() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║     MEDICORE — Hospital Management System    ║");
        System.out.println("║              Built in Java | OOP             ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    static void loginMenu() {
        System.out.println("\n1. Login    0. Exit");
        System.out.print("Choice: ");
        String ch = sc.nextLine().trim();
        if (ch.equals("0")) { System.out.println("Goodbye! 👋"); System.exit(0); }
        System.out.print("Username: "); String user = sc.nextLine().trim();
        System.out.print("Password: "); String pass = sc.nextLine().trim();
        auth.login(user, pass);
    }

    static void showMainMenu() {
        User.Role role = auth.getCurrentUser().getRole();
        System.out.println("\n╔══════════════ MAIN MENU ══════════════╗");
        System.out.println("║  1. Patient Management                ║");
        System.out.println("║  2. Doctor Management                 ║");
        System.out.println("║  3. Appointment System                ║");
        System.out.println("║  4. Ward / Room Management            ║");
        System.out.println("║  5. Pharmacy / Medicine               ║");
        System.out.println("║  6. Billing System                    ║");
        if (role == User.Role.ADMIN) {
        System.out.println("║  7. User Management (Admin)           ║");
        }
        System.out.println("║  0. Logout                            ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.print("Choice: ");

        switch (sc.nextLine().trim()) {
            case "1" -> patientMenu();
            case "2" -> doctorMenu();
            case "3" -> appointmentMenu();
            case "4" -> wardMenu();
            case "5" -> pharmacyMenu();
            case "6" -> billingMenu();
            case "7" -> { if (role == User.Role.ADMIN) userMenu(); else System.out.println("❌ Access denied."); }
            case "0" -> auth.logout();
            default -> System.out.println("Invalid option.");
        }
    }

    static void patientMenu() {
        System.out.println("\n--- Patient Management ---");
        System.out.println("1.Register  2.View All  3.Search  4.Update  5.Delete  0.Back");
        System.out.print("Choice: ");
        switch (sc.nextLine().trim()) {
            case "1" -> patientMgr.registerPatient(sc);
            case "2" -> patientMgr.viewAllPatients();
            case "3" -> patientMgr.searchPatient(sc);
            case "4" -> patientMgr.updatePatient(sc);
            case "5" -> { if (auth.hasRole(User.Role.ADMIN)) patientMgr.deletePatient(sc); else System.out.println("❌ Admins only."); }
            case "0" -> {}
            default -> System.out.println("Invalid.");
        }
    }

    static void doctorMenu() {
        System.out.println("\n--- Doctor Management ---");
        System.out.println("1.Add Doctor  2.View All  3.By Department  4.Update  5.Remove  0.Back");
        System.out.print("Choice: ");
        switch (sc.nextLine().trim()) {
            case "1" -> { if (auth.hasRole(User.Role.ADMIN)) doctorMgr.addDoctor(sc); else System.out.println("❌ Admins only."); }
            case "2" -> doctorMgr.viewAllDoctors();
            case "3" -> doctorMgr.viewByDepartment(sc);
            case "4" -> { if (auth.hasRole(User.Role.ADMIN)) doctorMgr.updateDoctor(sc); else System.out.println("❌ Admins only."); }
            case "5" -> { if (auth.hasRole(User.Role.ADMIN)) doctorMgr.removeDoctor(sc); else System.out.println("❌ Admins only."); }
            case "0" -> {}
            default -> System.out.println("Invalid.");
        }
    }

    static void appointmentMenu() {
        System.out.println("\n--- Appointment System ---");
        System.out.println("1.Book  2.View All  3.By Patient  4.Cancel  5.Reschedule  6.Mark Complete  0.Back");
        System.out.print("Choice: ");
        switch (sc.nextLine().trim()) {
            case "1" -> appointmentMgr.bookAppointment(sc, patientMgr, doctorMgr);
            case "2" -> appointmentMgr.viewAllAppointments(doctorMgr, patientMgr);
            case "3" -> appointmentMgr.viewByPatient(sc, patientMgr);
            case "4" -> appointmentMgr.cancelAppointment(sc);
            case "5" -> appointmentMgr.rescheduleAppointment(sc, doctorMgr);
            case "6" -> appointmentMgr.markCompleted(sc);
            case "0" -> {}
            default -> System.out.println("Invalid.");
        }
    }

    static void wardMenu() {
        System.out.println("\n--- Ward / Room Management ---");
        System.out.println("1.View Wards  2.Admit Patient  3.Discharge  4.Add Ward  0.Back");
        System.out.print("Choice: ");
        switch (sc.nextLine().trim()) {
            case "1" -> wardMgr.viewAllWards();
            case "2" -> wardMgr.admitPatient(sc, patientMgr);
            case "3" -> wardMgr.dischargePatient(sc);
            case "4" -> { if (auth.hasRole(User.Role.ADMIN)) wardMgr.addWard(sc); else System.out.println("❌ Admins only."); }
            case "0" -> {}
            default -> System.out.println("Invalid.");
        }
    }

    static void pharmacyMenu() {
        System.out.println("\n--- Pharmacy ---");
        System.out.println("1.View Inventory  2.Add Medicine  3.Restock  4.Update  5.Low Stock Alert  0.Back");
        System.out.print("Choice: ");
        switch (sc.nextLine().trim()) {
            case "1" -> pharmacyMgr.viewInventory();
            case "2" -> pharmacyMgr.addMedicine(sc);
            case "3" -> pharmacyMgr.restockMedicine(sc);
            case "4" -> pharmacyMgr.updateMedicine(sc);
            case "5" -> pharmacyMgr.checkLowStock();
            case "0" -> {}
            default -> System.out.println("Invalid.");
        }
    }

    static void billingMenu() {
        System.out.println("\n--- Billing ---");
        System.out.println("1.Generate Bill  2.View Bill  3.Patient Bills  4.Make Payment  5.Unpaid Bills  6.Export Bill  0.Back");
        System.out.print("Choice: ");
        switch (sc.nextLine().trim()) {
            case "1" -> billingMgr.generateBill(sc, patientMgr, wardMgr, pharmacyMgr);
            case "2" -> billingMgr.viewBill(sc);
            case "3" -> billingMgr.viewPatientBills(sc);
            case "4" -> billingMgr.makePayment(sc);
            case "5" -> billingMgr.viewUnpaidBills();
            case "6" -> billingMgr.exportBill(sc);
            case "0" -> {}
            default -> System.out.println("Invalid.");
        }
    }

    static void userMenu() {
        System.out.println("\n--- User Management ---");
        System.out.println("1.Add User  2.List Users  3.Change Password  0.Back");
        System.out.print("Choice: ");
        switch (sc.nextLine().trim()) {
            case "1" -> {
                System.out.print("Username: "); String u = sc.nextLine().trim();
                System.out.print("Password: "); String p = sc.nextLine().trim();
                System.out.println("Role: 1.ADMIN  2.DOCTOR  3.RECEPTIONIST");
                System.out.print("Choice: ");
                User.Role r = switch (sc.nextLine().trim()) {
                    case "1" -> User.Role.ADMIN;
                    case "2" -> User.Role.DOCTOR;
                    default -> User.Role.RECEPTIONIST;
                };
                auth.addUser(u, p, r);
            }
            case "2" -> auth.listUsers();
            case "3" -> {
                System.out.print("Username: "); String u = sc.nextLine().trim();
                System.out.print("New Password: "); String p = sc.nextLine().trim();
                auth.changePassword(u, p);
            }
            case "0" -> {}
        }
    }
}
