
package com.company.employee;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class EmployeeAppTest {

    @Test
    void testEmployeeDetails() {

        String details = EmployeeApp.getEmployeeDetails();

        assertTrue(details.contains("Magesh"));
        assertTrue(details.contains("Cloud Infrastructure"));
        assertTrue(details.contains("Cloud Support Engineer"));
    }
}
