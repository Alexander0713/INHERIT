import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TasksTest {

    @Test
    public void shouldSimpleTaskMatchQuery() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");
        assertTrue(task.matches("Позвонить"));
        assertFalse(task.matches("Молоко"));
    }

    @Test
    public void shouldEpicMatchQuery() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        assertTrue(epic.matches("Молоко"));
        assertFalse(epic.matches("Сыр"));
    }

    @Test
    public void shouldMeetingMatchQuery() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка приложения",
                "Приложение НетоБанка",
                "Завтра"
        );
        assertTrue(meeting.matches("Выкатка"));
        assertTrue(meeting.matches("НетоБанка"));
        assertFalse(meeting.matches("Молоко"));
    }

    @Test
    public void testTaskGetId() {
        Task task = new Task(5);
        assertEquals(5, task.getId());
    }

    @Test
    public void testTaskMatches() {
        Task task = new Task(5);
        assertFalse(task.matches("anything"));
    }

    @Test
    public void testTaskEqualsSameObject() {
        Task task = new Task(5);
        assertEquals(task, task);
    }

    @Test
    public void testTaskEqualsSameId() {
        Task task1 = new Task(5);
        Task task2 = new Task(5);
        assertEquals(task1, task2);
    }

    @Test
    public void testTaskEqualsDifferentId() {
        Task task1 = new Task(5);
        Task task2 = new Task(10);
        assertNotEquals(task1, task2);
    }

    @Test
    public void testTaskEqualsNull() {
        Task task = new Task(5);
        assertNotEquals(null, task);
    }

    @Test
    public void testTaskEqualsDifferentClass() {
        Task task = new Task(5);
        assertNotEquals(task, "not a task");
    }

    @Test
    public void testTaskHashCodeSameId() {
        Task task1 = new Task(5);
        Task task2 = new Task(5);
        assertEquals(task1.hashCode(), task2.hashCode());
    }

    @Test
    public void testTaskHashCodeDifferentId() {
        Task task1 = new Task(5);
        Task task2 = new Task(10);
        assertNotEquals(task1.hashCode(), task2.hashCode());
    }

    @Test
    public void testTaskHashCodeConsistency() {
        Task task = new Task(5);
        int hashCode1 = task.hashCode();
        int hashCode2 = task.hashCode();
        assertEquals(hashCode1, hashCode2);
    }

    @Test
    public void testSimpleTaskGetTitle() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");
        assertEquals("Позвонить родителям", task.getTitle());
    }

    @Test
    public void testEpicGetSubtasks() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        assertArrayEquals(subtasks, epic.getSubtasks());
    }

    @Test
    public void testMeetingGetters() {
        Meeting meeting = new Meeting(555, "Тема", "Проект", "Время");
        assertEquals("Тема", meeting.getTopic());
        assertEquals("Проект", meeting.getProject());
        assertEquals("Время", meeting.getStart());
    }

    @Test
    public void shouldEpicNotMatchEmptyQuery() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        assertFalse(epic.matches(""));
    }

    @Test
    public void shouldEpicNotMatchNullQuery() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        assertFalse(epic.matches(null));
    }

    @Test
    public void shouldEpicNotMatchWhenSubtasksIsNull() {
        Epic epic = new Epic(55, null);
        assertFalse(epic.matches("Молоко"));
        assertFalse(epic.matches(""));
        assertFalse(epic.matches(null));
    }

    @Test
    public void shouldEpicNotMatchWhenSubtaskIsNull() {
        String[] subtasks = {"Молоко", null, "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        assertTrue(epic.matches("Молоко"));
        assertTrue(epic.matches("Хлеб"));
        assertFalse(epic.matches("Яйца"));
    }

    @Test
    public void shouldEpicMatchPartialWords() {
        String[] subtasks = {"Купить молоко", "Приготовить ужин"};
        Epic epic = new Epic(55, subtasks);
        assertTrue(epic.matches("молоко"));
        assertTrue(epic.matches("ужин"));
        assertTrue(epic.matches("Купить"));
    }

    @Test
    public void shouldEpicNotMatchWithEmptySubtasksArray() {
        String[] subtasks = {};
        Epic epic = new Epic(55, subtasks);
        assertFalse(epic.matches("Молоко"));
        assertFalse(epic.matches(""));
        assertFalse(epic.matches(null));
    }


    @Test
    public void shouldSimpleTaskMatchPartialWord() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");
        assertTrue(task.matches("звонить"));
        assertTrue(task.matches("одител"));
    }

    @Test
    public void shouldSimpleTaskNotMatchWhenQueryNotFound() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");
        assertFalse(task.matches("написать"));
        assertFalse(task.matches("маме"));
    }


    @Test
    public void shouldMeetingNotMatchWhenQueryNotFound() {
        Meeting meeting = new Meeting(555, "Выкатка приложения", "Проект НетоБанк", "Завтра");
        assertFalse(meeting.matches("разработка"));
        assertFalse(meeting.matches("мобильное"));
    }


    @Test
    public void testTaskConstructor() {
        Task task = new Task(10);
        assertEquals(10, task.getId());
    }


    @Test
    public void testTaskEqualsWithNull() {
        Task task = new Task(1);
        assertFalse(task.equals(null));
    }

    @Test
    public void testTaskEqualsWithSameObject() {
        Task task = new Task(1);
        assertTrue(task.equals(task));
    }
    @Test
    public void shouldSimpleTaskReturnFalseWhenQueryIsNull() {
        SimpleTask task = new SimpleTask(1, "Задача");
        assertFalse(task.matches(null));
    }

    @Test
    public void shouldSimpleTaskReturnFalseWhenQueryIsEmpty() {
        SimpleTask task = new SimpleTask(1, "Задача");
        assertFalse(task.matches(""));
    }

    @Test
    public void shouldSimpleTaskReturnFalseWhenTitleIsNull() {
        SimpleTask task = new SimpleTask(1, null);
        assertFalse(task.matches("Задача"));
    }

    @Test
    public void shouldSimpleTaskReturnTrueWhenTitleContainsQuery() {
        SimpleTask task = new SimpleTask(1, "Позвонить родителям");
        assertTrue(task.matches("Позвонить"));
    }

    @Test
    public void shouldSimpleTaskReturnFalseWhenTitleDoesNotContainQuery() {
        SimpleTask task = new SimpleTask(1, "Позвонить родителям");
        assertFalse(task.matches("Написать"));
    }
    @Test
    public void shouldMeetingReturnFalseWhenQueryIsNull() {
        Meeting meeting = new Meeting(1, "Тема", "Проект", "Время");
        assertFalse(meeting.matches(null));
    }

    @Test
    public void shouldMeetingReturnFalseWhenQueryIsEmpty() {
        Meeting meeting = new Meeting(1, "Тема", "Проект", "Время");
        assertFalse(meeting.matches(""));
    }

    @Test
    public void shouldMeetingReturnTrueWhenTopicContainsQuery() {
        Meeting meeting = new Meeting(1, "Совещание по проекту", "Проект А", "Завтра");
        assertTrue(meeting.matches("Совещание"));
    }

    @Test
    public void shouldMeetingReturnTrueWhenProjectContainsQuery() {
        Meeting meeting = new Meeting(1, "Совещание", "Проект НетоБанк", "Завтра");
        assertTrue(meeting.matches("НетоБанк"));
    }

    @Test
    public void shouldMeetingReturnFalseWhenNeitherContainsQuery() {
        Meeting meeting = new Meeting(1, "Совещание", "Проект А", "Завтра");
        assertFalse(meeting.matches("Разработка"));
    }

    @Test
    public void shouldMeetingReturnTrueWhenTopicIsNullButProjectMatches() {
        Meeting meeting = new Meeting(1, null, "Проект НетоБанк", "Завтра");
        assertTrue(meeting.matches("НетоБанк"));
    }

    @Test
    public void shouldMeetingReturnTrueWhenProjectIsNullButTopicMatches() {
        Meeting meeting = new Meeting(1, "Совещание", null, "Завтра");
        assertTrue(meeting.matches("Совещание"));
    }

    @Test
    public void shouldMeetingReturnFalseWhenBothTopicAndProjectAreNull() {
        Meeting meeting = new Meeting(1, null, null, "Завтра");
        assertFalse(meeting.matches("Совещание"));
    }

    @Test
    public void shouldMeetingReturnFalseWhenTopicContainsButIsNull() {
        Meeting meeting = new Meeting(1, null, "Проект", "Завтра");
        assertFalse(meeting.matches("Тема"));
    }

    @Test
    public void shouldMeetingReturnFalseWhenProjectContainsButIsNull() {
        Meeting meeting = new Meeting(1, "Тема", null, "Завтра");
        assertFalse(meeting.matches("Проект"));
    }


}

