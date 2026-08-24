package org.example.hackathon_de04.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.hackathon_de04.repository.BookingHourRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PitchBookingService {
    //tool tra cứu sân theo tên / loại sân và thông tin khu thể thao
    @Tool(name = "searchPitch", description = "Tra cứu sân theo tên / loại sân và thông tin khu thể thao")
    public String searchPitchByName(String pitchName, String pitchType, String sportsComplexInfo) {
        // logic tra cứu sân bóng
        return "Kết quả tra cứu sân bóng: " + pitchName + ", loại sân: " + pitchType + ", thông tin khu thể thao: " + sportsComplexInfo;
    }




}
