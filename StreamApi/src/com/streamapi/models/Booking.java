package com.streamapi.models;

public class Booking {
    public String checkIn, checkOut, roomType, guestName;
    public double pricePerNight;
    public int nights;

    public Booking(String checkIn, String checkOut, String roomType, String guestName,
                    double pricePerNight, int nights) {
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.roomType = roomType;
        this.guestName = guestName;
        this.pricePerNight = pricePerNight;
        this.nights = nights;
    }

    public double revenue() {
        return pricePerNight * nights;
    }
}
