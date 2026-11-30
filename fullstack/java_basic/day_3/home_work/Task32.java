import java.util.Scanner;
class AppointmentBooking {
    String patientName = "Rahul";
    int age = 25;
    String appointmentTime = "10:30 AM";
    String[] availableSlots = {"09:00 AM", "10:30 AM", "12:00 PM"};
    void bookAppointment(Scanner scanner) {
        try {
            if (patientName == null) {
                throw new NullPointerException("Missing patient information");
            }
            patientName.length();
            if (age <= 0) {
                throw new IllegalArgumentException("Invalid age");
            }
            System.out.print("Enter appointment slot position: ");
            int position = scanner.nextInt();
            appointmentTime = availableSlots[position];
            System.out.println("Patient Name: " + patientName);
            System.out.println("Age: " + age);
            System.out.println("Appointment Time: " + appointmentTime);
            System.out.println("Appointment Booked Successfully");
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: Missing patient information");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: Invalid age");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Invalid appointment slot");
        } finally {
            System.out.println("Appointment Booking Process Completed");
        }
    }
}
public class Task32 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AppointmentBooking b1 = new AppointmentBooking();
        b1.bookAppointment(scanner);
        AppointmentBooking b2 = new AppointmentBooking();
        b2.patientName = null;
        b2.bookAppointment(scanner);
        AppointmentBooking b3 = new AppointmentBooking();
        b3.age = -5;
        b3.bookAppointment(scanner);
        scanner.close();
    }
}