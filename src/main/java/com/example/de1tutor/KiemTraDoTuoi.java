package com.example.de1tutor;
//kiem tra do tuoi hop le tu 18 - 60
public class KiemTraDoTuoi {
    public boolean kiemTraDoTuoi(int tuoi) {
        if (tuoi < 18 || tuoi > 60) {
           throw new  IllegalArgumentException("Độ tuổi ");
        }
        return true;
    }
}
