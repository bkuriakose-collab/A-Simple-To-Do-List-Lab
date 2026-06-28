package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class TestTask {

        @Test
        public void testTaskStoresDescription() {
            Task task = new Task("Do homework");

            assertEquals("Do homework", task.getDescription());
        }

        @Test
        public void testTaskStartsIncomplete() {
            Task task = new Task("Do homework");

            assertFalse(task.isComplete());
        }

        @Test
        public void testTaskCanBeMarkedComplete() {
            Task task = new Task("Do homework");

            task.markComplete();

            assertTrue(task.isComplete());
        }
}
