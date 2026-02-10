package com.company.ems.service;

import java.util.HashMap;
import java.util.Map;

public class AttendanceService {

    private Map<Integer, Integer> attendanceMap = new HashMap<>();

    public void markAttendance(int empId) {
        attendanceMap.put(empId, attendanceMap.getOrDefault(empId, 0) + 1);
        System.out.println("Attendance marked for employee ID: " + empId);
    }

    public void viewAttendance(int empId) {
        int days = attendanceMap.getOrDefault(empId, 0);
        System.out.println("Employee ID " + empId + " attended " + days + " days");
    }
}
