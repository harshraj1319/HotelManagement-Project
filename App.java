package com.jdbcconnectivity.HotelManagement;

import com.jdbcconnectivity.HotelManagement.model.*;
import com.jdbcconnectivity.HotelManagement.service.*;
import com.jdbcconnectivity.HotelManagement.service.impl.*;

import java.sql.Date;
import java.util.Scanner;

public class App {

    static Scanner sc = new Scanner(System.in);

    static CustomerService customerService = new CustomerServiceImpl();
    static RoomService roomService = new RoomServiceImpl();
    static BookingService bookingService = new BookingServiceImpl();
    static PaymentService paymentService = new PaymentServiceImpl();
    static StaffService staffService = new StaffServiceImpl();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Add Room");
            System.out.println("4. View All Rooms");
            System.out.println("5. View Available Rooms");
            System.out.println("6. Book Room");
            System.out.println("7. View Bookings");
            System.out.println("8. Make Payment");
            System.out.println("9. Add Staff");
            System.out.println("10. View Staff");
            System.out.println("11. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // ---------------- CUSTOMER ----------------
                case 1:
                    sc.nextLine();
                    Customer c = new Customer();
                    System.out.print("Customer Name: ");
                    c.setName(sc.nextLine());
                    System.out.print("Phone: ");
                    c.setPhone(sc.nextLine());
                    System.out.print("Email: ");
                    c.setEmail(sc.nextLine());
                    customerService.addCustomer(c);
                    System.out.println("✅ Customer Added");
                    break;

                case 2:
                    for (Customer cust : customerService.getCustomers()) {
                        System.out.println(
                                cust.getCustomerId() + " " +
                                cust.getName() + " " +
                                cust.getPhone()
                        );
                    }
                    break;

                // ---------------- ROOM ----------------
                case 3:
                    sc.nextLine();
                    Room r = new Room();
                    System.out.print("Room Number: ");
                    r.setRoomNumber(sc.nextLine());
                    System.out.print("Room Type: ");
                    r.setRoomType(sc.nextLine());
                    System.out.print("Price Per Day: ");
                    r.setPricePerDay(sc.nextDouble());
                    r.setStatus("AVAILABLE");
                    roomService.addRoom(r);
                    System.out.println("✅ Room Added");
                    break;

                case 4:
                    for (Room room : roomService.getAllRooms()) {
                        System.out.println(
                                room.getRoomId() + " " +
                                room.getRoomNumber() + " " +
                                room.getRoomType() + " " +
                                room.getStatus()
                        );
                    }
                    break;

                case 5:
                    for (Room room : roomService.getAvailableRooms()) {
                        System.out.println(
                                room.getRoomId() + " " +
                                room.getRoomNumber() + " " +
                                room.getPricePerDay()
                        );
                    }
                    break;

                // ---------------- BOOKING ----------------
                case 6:
                    Booking b = new Booking();
                    System.out.print("Customer ID: ");
                    b.setCustomerId(sc.nextInt());
                    System.out.print("Room ID: ");
                    b.setRoomId(sc.nextInt());
                    System.out.print("Check-in (yyyy-mm-dd): ");
                    b.setCheckIn(Date.valueOf(sc.next()));
                    System.out.print("Check-out (yyyy-mm-dd): ");
                    b.setCheckOut(Date.valueOf(sc.next()));
                    bookingService.addBooking(b);
                    roomService.updateRoomStatus(b.getRoomId(), "BOOKED");
                    System.out.println("✅ Room Booked");
                    break;

                case 7:
                    for (Booking bk : bookingService.getBookings()) {
                        System.out.println(
                                bk.getBookingId() + " " +
                                bk.getCustomerId() + " " +
                                bk.getRoomId() + " " +
                                bk.getCheckIn()
                        );
                    }
                    break;

                // ---------------- PAYMENT ----------------
                case 8:
                    Payment p = new Payment();
                    System.out.print("Booking ID: ");
                    p.setBookingId(sc.nextInt());
                    System.out.print("Amount: ");
                    p.setAmount(sc.nextDouble());
                    p.setPaymentDate(new Date(System.currentTimeMillis()));
                    sc.nextLine();
                    System.out.print("Payment Mode: ");
                    p.setPaymentMode(sc.nextLine());
                    paymentService.addPayment(p);
                    System.out.println("✅ Payment Successful");
                    break;

                // ---------------- STAFF ----------------
                case 9:
                    sc.nextLine();
                    Staff s = new Staff();
                    System.out.print("Staff Name: ");
                    s.setName(sc.nextLine());
                    System.out.print("Role: ");
                    s.setRole(sc.nextLine());
                    System.out.print("Salary: ");
                    s.setSalary(sc.nextDouble());
                    staffService.addStaff(s);
                    System.out.println("✅ Staff Added");
                    break;

                case 10:
                    for (Staff st : staffService.getStaff()) {
                        System.out.println(
                                st.getStaffId() + " " +
                                st.getName() + " " +
                                st.getRole()
                        );
                    }
                    break;

                case 11:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid Choice");
            }
        }
    }
}
