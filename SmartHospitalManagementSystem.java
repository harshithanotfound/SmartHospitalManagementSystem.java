import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class SmartHospitalManagementSystem {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        HospitalService hospital = new HospitalService();

        while (true) {
            System.out.println("\n===== SMART HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. Add Emergency Patient");
            System.out.println("5. Medicine Inventory");
            System.out.println("6. Generate Report");
            System.out.println("7. Show All Patients");
            System.out.println("8. Process Background Threads");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> hospital.registerPatient();
                    case 2 -> hospital.addDoctor();
                    case 3 -> hospital.scheduleAppointment();
                    case 4 -> hospital.addEmergencyPatient();
                    case 5 -> hospital.manageMedicine();
                    case 6 -> hospital.generateReport();
                    case 7 -> hospital.showPatients();
                    case 8 -> hospital.runThreads();
                    case 9 -> {
                        System.out.println("Thank you!");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

class Patient {
    int id;
    String name;
    int age;
    String disease;
    int emergencyLevel;

    Patient(int id, String name, int age, String disease, int emergencyLevel) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.emergencyLevel = emergencyLevel;
    }

    @Override
    public String toString() {
        return "Patient ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Disease: " + disease +
                ", Emergency Level: " + emergencyLevel;
    }
}

class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return "Doctor ID: " + id +
                ", Name: " + name +
                ", Specialization: " + specialization;
    }
}

class Medicine {
    String name;
    int quantity;

    Medicine(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return name + " - Quantity: " + quantity;
    }
}

class Repository<T> {
    private final List<T> data = new ArrayList<>();

    public void add(T item) {
        data.add(item);
    }

    public List<T> getAll() {
        return data;
    }
}

class HospitalService {

    Scanner sc = new Scanner(System.in);

    Repository<Patient> patientRepo = new Repository<>();
    Repository<Doctor> doctorRepo = new Repository<>();

    HashMap<Integer, Patient> patientMap = new HashMap<>();
    TreeMap<Integer, Doctor> doctorSchedule = new TreeMap<>();
    LinkedList<String> notifications = new LinkedList<>();
    Deque<String> recentActivities = new ArrayDeque<>();

    PriorityQueue<Patient> emergencyQueue = new PriorityQueue<>(
            (p1, p2) -> p2.emergencyLevel - p1.emergencyLevel
    );

    HashMap<String, Medicine> medicines = new HashMap<>();

    int patientId = 1;
    int doctorId = 1;

    public void registerPatient() {
        System.out.print("Enter patient name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive.");
        }

        System.out.print("Enter disease: ");
        String disease = sc.nextLine();

        Patient patient = new Patient(patientId++, name, age, disease, 0);

        patientRepo.add(patient);
        patientMap.put(patient.id, patient);

        recentActivities.add("Registered patient: " + name);
        notifications.add("New patient registered: " + name);

        System.out.println("Patient registered successfully.");
    }

    public void addDoctor() {
        System.out.print("Enter doctor name: ");
        String name = sc.nextLine();

        System.out.print("Enter specialization: ");
        String specialization = sc.nextLine();

        Doctor doctor = new Doctor(doctorId++, name, specialization);

        doctorRepo.add(doctor);
        doctorSchedule.put(doctor.id, doctor);

        recentActivities.add("Added doctor: " + name);

        System.out.println("Doctor added successfully.");
    }

    public void scheduleAppointment() {
        if (patientRepo.getAll().isEmpty() || doctorRepo.getAll().isEmpty()) {
            System.out.println("Need at least one patient and one doctor.");
            return;
        }

        System.out.print("Enter patient ID: ");
        int pid = Integer.parseInt(sc.nextLine());

        Patient patient = patientMap.get(pid);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("Available Doctors:");
        doctorRepo.getAll().forEach(System.out::println);

        System.out.print("Enter doctor ID: ");
        int did = Integer.parseInt(sc.nextLine());

        Doctor doctor = doctorSchedule.get(did);

        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }

        String message = "Appointment scheduled: " + patient.name + " with Dr. " + doctor.name;
        notifications.add(message);
        recentActivities.add(message);

        System.out.println(message);
    }

    public void addEmergencyPatient() {
        System.out.print("Enter patient name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter emergency level 1-10: ");
        int level = Integer.parseInt(sc.nextLine());

        if (level < 1 || level > 10) {
            throw new IllegalArgumentException("Emergency level must be between 1 and 10.");
        }

        Patient patient = new Patient(patientId++, name, age, disease, level);

        patientRepo.add(patient);
        patientMap.put(patient.id, patient);
        emergencyQueue.add(patient);

        notifications.add("Emergency patient added: " + name);
        recentActivities.add("Emergency case: " + name);

        System.out.println("Emergency patient added successfully.");
    }

    public void manageMedicine() {
        System.out.println("1. Add Medicine");
        System.out.println("2. Show Medicine Inventory");
        System.out.print("Choose: ");

        int choice = Integer.parseInt(sc.nextLine());

        if (choice == 1) {
            System.out.print("Enter medicine name: ");
            String name = sc.nextLine();

            System.out.print("Enter quantity: ");
            int qty = Integer.parseInt(sc.nextLine());

            if (qty < 0) {
                throw new IllegalArgumentException("Quantity cannot be negative.");
            }

            medicines.put(name, new Medicine(name, qty));
            recentActivities.add("Medicine added: " + name);

            System.out.println("Medicine added successfully.");

        } else if (choice == 2) {
            medicines.values().forEach(System.out::println);
        } else {
            System.out.println("Invalid option.");
        }
    }

    public void generateReport() {
        try {
            File folder = new File("reports");
            if (!folder.exists()) {
                folder.mkdir();
            }

            FileWriter writer = new FileWriter("reports/hospital_report.txt");

            writer.write("SMART HOSPITAL MANAGEMENT REPORT\n");
            writer.write("Generated at: " + LocalDateTime.now() + "\n\n");

            writer.write("Total Patients: " + patientRepo.getAll().size() + "\n");
            writer.write("Total Doctors: " + doctorRepo.getAll().size() + "\n");
            writer.write("Total Medicines: " + medicines.size() + "\n\n");

            writer.write("Patients:\n");
            for (Patient p : patientRepo.getAll()) {
                writer.write(p + "\n");
            }

            writer.write("\nDoctors:\n");
            for (Doctor d : doctorRepo.getAll()) {
                writer.write(d + "\n");
            }

            writer.write("\nMedicines:\n");
            for (Medicine m : medicines.values()) {
                writer.write(m + "\n");
            }

            writer.close();

            System.out.println("Report generated: reports/hospital_report.txt");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    public void showPatients() {
        if (patientRepo.getAll().isEmpty()) {
            System.out.println("No patients found.");
            return;
        }

        List<Patient> sortedPatients = patientRepo.getAll()
                .stream()
                .sorted(Comparator.comparing(p -> p.name))
                .collect(Collectors.toList());

        sortedPatients.forEach(System.out::println);
    }

    public void runThreads() {
        ExecutorService executor = Executors.newFixedThreadPool(5);

        executor.submit(new PatientQueueThread(emergencyQueue));
        executor.submit(new EmergencyThread(emergencyQueue));
        executor.submit(new MedicineRestockThread(medicines));
        executor.submit(new BackupThread(patientRepo.getAll()));
        executor.submit(new NotificationThread(notifications));

        executor.shutdown();

        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
            System.out.println("All background threads completed.");
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }
    }
}

class PatientQueueThread implements Runnable {
    PriorityQueue<Patient> emergencyQueue;

    PatientQueueThread(PriorityQueue<Patient> emergencyQueue) {
        this.emergencyQueue = emergencyQueue;
    }

    @Override
    public void run() {
        System.out.println("[Patient Queue Thread] Checking emergency queue...");
        if (emergencyQueue.isEmpty()) {
            System.out.println("No emergency patients.");
        } else {
            System.out.println("Next emergency patient: " + emergencyQueue.peek().name);
        }
    }
}

class EmergencyThread implements Runnable {
    PriorityQueue<Patient> emergencyQueue;

    EmergencyThread(PriorityQueue<Patient> emergencyQueue) {
        this.emergencyQueue = emergencyQueue;
    }

    @Override
    public void run() {
        System.out.println("[Emergency Thread] Processing emergency cases...");
        if (!emergencyQueue.isEmpty()) {
            Patient patient = emergencyQueue.poll();
            System.out.println("Emergency handled for: " + patient.name);
        }
    }
}

class MedicineRestockThread implements Runnable {
    HashMap<String, Medicine> medicines;

    MedicineRestockThread(HashMap<String, Medicine> medicines) {
        this.medicines = medicines;
    }

    @Override
    public void run() {
        System.out.println("[Medicine Restock Thread] Checking low stock...");

        medicines.values()
                .stream()
                .filter(m -> m.quantity < 10)
                .forEach(m -> {
                    m.quantity += 50;
                    System.out.println("Restocked: " + m.name);
                });
    }
}

class BackupThread implements Runnable {
    List<Patient> patients;

    BackupThread(List<Patient> patients) {
        this.patients = patients;
    }

    @Override
    public void run() {
        System.out.println("[Backup Thread] Creating backup...");

        try {
            File folder = new File("backup");
            if (!folder.exists()) {
                folder.mkdir();
            }

            FileWriter writer = new FileWriter("backup/patient_backup.txt");

            for (Patient p : patients) {
                writer.write(p + "\n");
            }

            writer.close();
            System.out.println("Backup completed.");

        } catch (IOException e) {
            System.out.println("Backup failed: " + e.getMessage());
        }
    }
}

class NotificationThread implements Runnable {
    LinkedList<String> notifications;

    NotificationThread(LinkedList<String> notifications) {
        this.notifications = notifications;
    }

    @Override
    public void run() {
        System.out.println("[Notification Thread] Sending notifications...");

        while (!notifications.isEmpty()) {
            System.out.println("Notification: " + notifications.removeFirst());
        }
    }
}