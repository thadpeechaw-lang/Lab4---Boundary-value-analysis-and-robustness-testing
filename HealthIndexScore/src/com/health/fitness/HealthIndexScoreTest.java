package com.health.fitness;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class HealthIndexScoreTest {

    @DisplayName("Lab 4.1: Normal Boundary Value Testing")
    @ParameterizedTest(name = "{0}: VO2Max={1}, RHR={2}, HRR={3} -> Expected={4}")
    @CsvSource({
        "TC001, 35,  70, 15, STANDARD",
        "TC002,  0,  70, 15, STANDARD",
        "TC003,  1,  70, 15, STANDARD",
        "TC004, 99,  70, 15, STANDARD",
        "TC005, 100, 70, 15, STANDARD",
        "TC006, 35,  40, 15, STANDARD",
        "TC007, 35,  41, 15, STANDARD",
        "TC008, 35, 219, 15, STANDARD",
        "TC009, 35, 220, 15, STANDARD",
        "TC010, 35,  70,  0, STANDARD",
        "TC011, 35,  70,  1, STANDARD",
        "TC012, 35,  70, 29, STANDARD",
        "TC013, 35,  70, 30, STANDARD"
    })
    void testNormalBoundaryValues(String tcId, double vo2Max, int rhr, int hrr, HealthIndexScore.FitnessLevel expectedResult) {
        // สร้าง Object ผ่าน Constructor เพื่อจำลองการส่งค่าตาม Test Case
        HealthIndexScore fitness = new HealthIndexScore(vo2Max, rhr, hrr);
        
        // เปรียบเทียบผลลัพธ์จริงกับค่า Enum ที่คาดหวัง
        assertEquals(expectedResult, fitness.getFitnessLevel(), "พังที่ข้อ " + tcId);
    }

    @DisplayName("Lab 4.2: Robustness Testing")
    @ParameterizedTest(name = "{0}: VO2Max={1}, RHR={2}, HRR={3} -> Expected Exception")
    @CsvSource({
        "TC014,  -1,  70, 15",
        "TC015, 101,  70, 15",
        "TC016,  35,  39, 15",
        "TC017,  35, 221, 15",
        "TC018,  35,  70, -1",
        "TC019,  35,  70, 31"
    })
    void testRobustnessInvalidValues(String tcId, double vo2Max, int rhr, int hrr) {
        // ทดสอบว่าระบบจะโยน IllegalArgumentException ออกมาหรือไม่ เมื่อเจอค่าผิดขอบเขต
        assertThrows(IllegalArgumentException.class, () -> {
            new HealthIndexScore(vo2Max, rhr, hrr);
        }, "ข้อ " + tcId + " ระบบไม่ยอมโยน Exception ออกมาตามเงื่อนไข");
    }
}
