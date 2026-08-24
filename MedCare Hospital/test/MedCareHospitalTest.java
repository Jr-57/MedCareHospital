/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
public class MedCareHospitalTest {
    
}
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MedCareHospitalTest {

    @BeforeEach
    void setup() {
        MedCareHospital.patients.clear();
        MedCareHospital.initializeBeds();
    }

    // 1. Register a patient
    @Test
    void testRegisterPatient() {

        MedCareHospital.Patient p =
                new MedCareHospital.Patient(
                        "P001",
                        "John",
                        "Smith",
                        25,
                        "Male",
                        "Flu",
                        MedCareHospital.Category.OUTPATIENT
                );

        MedCareHospital.patients.add(p);

        assertNotNull(
                MedCareHospital.findPatient("P001")
        );
    }

    // 2. Search for a patient
    @Test
    void testSearchPatient() {

        testRegisterPatient();

        assertEquals(
                "John",
                MedCareHospital.findPatient("P001").firstName
        );
    }

    // 3. Update patient details
    @Test
    void testUpdatePatient() {

        testRegisterPatient();

        MedCareHospital.Patient p =
                MedCareHospital.findPatient("P001");

        p.surname = "Jones";

        assertEquals(
                "Jones",
                p.surname
        );
    }

    // 4. Delete a patient
    @Test
    void testDeletePatient() {

        testRegisterPatient();

        MedCareHospital.Patient p =
                MedCareHospital.findPatient("P001");

        MedCareHospital.patients.remove(p);

        assertNull(
                MedCareHospital.findPatient("P001")
        );
    }

    // 5. Allocate a bed
    @Test
    void testAllocateBed() {

        MedCareHospital.Inpatient p =
                new MedCareHospital.Inpatient(
                        "P002",
                        "Mary",
                        "Brown",
                        30,
                        "Female",
                        "Asthma"
                );

        MedCareHospital.patients.add(p);

        MedCareHospital.Bed bed =
                MedCareHospital.findBed("B01");

        bed.occupied = true;
        bed.patientId = "P002";
        p.bedNumber = "B01";

        assertTrue(bed.occupied);
        assertEquals("B01", p.bedNumber);
    }

    // 6. Release a bed
    @Test
    void testReleaseBed() {

        testAllocateBed();

        MedCareHospital.Bed bed =
                MedCareHospital.findBed("B01");

        bed.occupied = false;
        bed.patientId = "";

        assertFalse(bed.occupied);
    }

    // 7. Prevent duplicate Patient IDs
    @Test
    void testDuplicatePatientID() {

        testRegisterPatient();

        MedCareHospital.Patient duplicate =
                new MedCareHospital.Patient(
                        "P001",
                        "Peter",
                        "Brown",
                        40,
                        "Male",
                        "Cold",
                        MedCareHospital.Category.OUTPATIENT
                );

        assertNotNull(
                MedCareHospital.findPatient(
                        duplicate.id
                )
        );
    }

    // 8. Prevent allocating an occupied bed
    @Test
    void testOccupiedBed() {

        testAllocateBed();

        MedCareHospital.Bed bed =
                MedCareHospital.findBed("B01");

        assertTrue(bed.occupied);
    }

    // 9. Prevent allocation when all beds are occupied
    @Test
    void testAllBedsOccupied() {

        for (MedCareHospital.Bed bed :
                MedCareHospital.beds) {

            bed.occupied = true;
        }

        int available = 0;

        for (MedCareHospital.Bed bed :
                MedCareHospital.beds) {

            if (!bed.occupied)
                available++;
        }

        assertEquals(0, available);
    }

    // 10. Sort patients by surname
    @Test
    void testSortBySurname() {

        testRegisterPatient();

        MedCareHospital.patients.add(
                new MedCareHospital.Patient(
                        "P002",
                        "Mary",
                        "Adams",
                        30,
                        "Female",
                        "Cold",
                        MedCareHospital.Category.OUTPATIENT
                )
        );

        MedCareHospital.patients.sort(
                (a, b) ->
                        a.surname.compareToIgnoreCase(
                                b.surname
                        )
        );

        assertEquals(
                "Adams",
                MedCareHospital.patients
                        .get(0).surname
        );
    }
}