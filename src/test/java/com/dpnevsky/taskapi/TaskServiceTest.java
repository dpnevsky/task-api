package com.dpnevsky.taskapi;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {
    private final TaskService service = new TaskService();

    @Test
    void createsTasksInOrder() {
        Task first = service.create("  Купить хлеб ");
        Task second = service.create("Забрать заказ");

        assertEquals("Купить хлеб", first.title());
        assertFalse(first.done());
        assertNotEquals(first.id(), second.id());
        assertEquals(List.of(first, second), service.list());
    }

    @Test
    void rejectsBlankTitle() {
        assertThrows(IllegalArgumentException.class, () -> service.create("  "));
        assertTrue(service.list().isEmpty());
    }

    @Test
    void marksTaskAsDone() {
        Task task = service.create("Написать письмо");
        service.complete(task.id());

        assertEquals(List.of(new Task(task.id(), task.title(), true)), service.list());
    }

    @Test
    void deletedTaskCannotBeCompleted() {
        Task task = service.create("Купить билет");
        service.delete(task.id());

        assertTrue(service.list().isEmpty());
        assertThrows(NoSuchElementException.class, () -> service.complete(task.id()));
    }
}
