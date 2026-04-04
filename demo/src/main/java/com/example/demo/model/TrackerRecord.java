package com.example.demo.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrackerRecord {
    private Long id;
    private Long tracker_id;
    private LocalDate recordDate;
    private boolean isChecked;

}
