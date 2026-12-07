package ru.job4j.collection;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JobTest {

    @Test
    void combineComparator() {
        Comparator<Job> combine = new JobAscByName()
                .thenComparing(new JobAscByPriority())
                .thenComparing(new JobDescByPriority())
                .thenComparing(new JobDescByName())
                .thenComparing(new JobDescByPriority());
        Job first = new Job("A", 5);
        Job second = new Job("A", 1);
        Job third = new Job("B", 3);
        Job four = new Job("B", 1);
        List<Job> jobs = new ArrayList<>(List.of(third, first, four, second));
        List<Job> expected = List.of(second, first, four, third);
        jobs.sort(combine);
        assertEquals(expected, jobs);
    }

    @Test
        void sortsByNameAscending() {
            Job a = new Job("A", 3);
            Job b = new Job("B", 1);
            Job c = new Job("C", 2);
            List<Job> jobs = new ArrayList<>(List.of(b, c, a));
            List<Job> expected = List.of(a, b, c);

            jobs.sort(new JobAscByName());

            assertEquals(expected, jobs);
        }

    @Test
    void sortsByNameDescending() {
        Job a = new Job("A", 1);
        Job b = new Job("B", 3);
        Job c = new Job("C", 2);
        List<Job> jobs = new ArrayList<>(List.of(b, a, c));
        List<Job> expected = List.of(c, b, a);

        jobs.sort(new JobDescByName());

        assertEquals(expected, jobs);
    }

    @Test
    void sortsByPriorityAscending() {
        Job a = new Job("A", 3);
        Job b = new Job("B", 1);
        Job c = new Job("C", 2);
        List<Job> jobs = new ArrayList<>(List.of(c, a, b));
        List<Job> expected = List.of(b, c, a);

        jobs.sort(new JobAscByPriority());

        assertEquals(expected, jobs);
    }

    @Test
    void sortsByPriorityDescending() {
        Job a = new Job("A", 1);
        Job b = new Job("B", 3);
        Job c = new Job("C", 2);
        List<Job> jobs = new ArrayList<>(List.of(a, b, c));
        List<Job> expected = List.of(b, c, a);

        jobs.sort(new JobDescByPriority());

        assertEquals(expected, jobs);
    }
}