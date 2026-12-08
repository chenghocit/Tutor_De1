package com.example.de1tutor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraDoTuoiTest {
    private KiemTraDoTuoi kiemTraDoTuoi;
    @BeforeEach
    void setUp() {
        kiemTraDoTuoi = new KiemTraDoTuoi();
    }
    //ap dung ky thuat bien HL: 18,19,59, 60 KHL: 17, 61
    @Test
    public void HL_bien18(){
        assertTrue(kiemTraDoTuoi.kiemTraDoTuoi(18));
    }

}