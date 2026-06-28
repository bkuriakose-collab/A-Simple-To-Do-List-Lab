package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestTodoList {

    @Test
    public void testNewListStartsEmpty() {
        TodoList list = new TodoList();

        assertEquals("", list.all());
    }

    @Test
    public void testAddOneTask() {
        TodoList list = new TodoList();

        list.add("Do homework");

        assertEquals("1. [ ] Do homework\n", list.all());
    }

    @Test
    public void testCompleteOneTask() {
        TodoList list = new TodoList();

        list.add("Do homework");
        list.complete(1);

        assertEquals("1. [x] Do homework\n", list.all());
    }

    @Test
    public void testIncompleteShowsOnlyIncompleteTasks() {
        TodoList list = new TodoList();

        list.add("Do homework");
        list.add("Study Java");
        list.add("Wash car");

        list.complete(2);

        assertEquals("1. [ ] Do homework\n3. [ ] Wash car\n", list.incomplete());
    }

    @Test
    public void testCompleteShowsOnlyCompleteTasks() {
        TodoList list = new TodoList();

        list.add("Do homework");
        list.add("Study Java");
        list.add("Wash car");

        list.complete(2);

        assertEquals("2. [x] Study Java\n", list.complete());
    }

    @Test
    public void testClearRemovesAllTasks() {
        TodoList list = new TodoList();

        list.add("Do homework");
        list.add("Study Java");
        list.add("Wash car");

        list.clear();

        assertEquals("", list.all());
    }

    @Test
    public void testAddEmptyTaskDoesNothing() {
        TodoList list = new TodoList();

        list.add("");

        assertEquals("", list.all());
    }

    @Test
    public void testAddNullTaskDoesNothing() {
        TodoList list = new TodoList();

        list.add(null);

        assertEquals("", list.all());
    }

    @Test
    public void testCompleteInvalidLowNumberDoesNothing() {
        TodoList list = new TodoList();

        list.add("Do homework");
        list.complete(0);

        assertEquals("1. [ ] Do homework\n", list.all());
    }

    @Test
    public void testCompleteInvalidHighNumberDoesNothing() {
        TodoList list = new TodoList();

        list.add("Do homework");
        list.complete(5);

        assertEquals("1. [ ] Do homework\n", list.all());
    }

    @Test
    public void testCompleteInvalidNumberReturnsFalse() {
        TodoList list = new TodoList();

        list.add("Do homework");

        assertFalse(list.complete(5));
    }

    @Test
    public void testCompleteValidNumberReturnsTrue() {
        TodoList list = new TodoList();

        list.add("Do homework");

        assertTrue(list.complete(1));
    }
}
