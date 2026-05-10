package com.s22010004.project;

public class AddBooking {
    private String userName;
    private String contactNumber;
    private String email;
    private String seats;

    public AddBooking(String userName, String contactNumber, String email, String seats) {
        this.userName = userName;
        this.contactNumber = contactNumber;
        this.email = email;
        this.seats = seats;

    }
//return user name
    public String getUserName() {
        return userName;
    }

    // return contact Number
    public String getContactNumber() {
        return contactNumber;
    }

    // return email
    public String getEmail(){
        return email;
    }

    //return seats
    public String getSeats(){
        return seats;
    }


}