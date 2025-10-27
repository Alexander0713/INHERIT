import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TodosTest {

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindMultipleTasksByQuery() {
        SimpleTask simpleTask = new SimpleTask(5, "Купить Молоко");
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        Meeting meeting = new Meeting(
                555,
                "Обсуждение проекта Молоко",
                "Проект Молоковоз",
                "Завтра"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.search("Молоко");
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindSingleTaskByQuery() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        Meeting meeting = new Meeting(
                555,
                "Выкатка приложения",
                "НетоБанк",
                "Завтра"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {epic};
        Task[] actual = todos.search("Яйца");
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldNotFindTasksWhenNoMatches() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        Meeting meeting = new Meeting(
                555,
                "Выкатка приложения",
                "НетоБанк",
                "Завтра"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {};
        Task[] actual = todos.search("Сыр");
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldReturnEmptyArrayForEmptyTodos() {
        Todos todos = new Todos();
        Task[] expected = {};
        Task[] actual = todos.search("Молоко");
        assertArrayEquals(expected, actual);

        Task[] expectedFindAll = {};
        Task[] actualFindAll = todos.findAll();
        assertArrayEquals(expectedFindAll, actualFindAll);
    }

    @Test
    public void shouldReturnEmptyArrayForEmptyQuery() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        Todos todos = new Todos();
        todos.add(simpleTask);

        Task[] expected = {};
        Task[] actual = todos.search("");
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldHandleNullQuery() {
        SimpleTask task = new SimpleTask(1, "Задача");

        Todos todos = new Todos();
        todos.add(task);

        Task[] expected = {};
        Task[] actual = todos.search(null);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldAddMultipleSimpleTasks() {
        SimpleTask task1 = new SimpleTask(1, "Задача 1");
        SimpleTask task2 = new SimpleTask(2, "Задача 2");
        SimpleTask task3 = new SimpleTask(3, "Задача 3");

        Todos todos = new Todos();
        todos.add(task1);
        todos.add(task2);
        todos.add(task3);

        Task[] expected = {task1, task2, task3};
        Task[] actual = todos.findAll();
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchInMultipleTasks() {
        SimpleTask task1 = new SimpleTask(1, "Купить молоко");
        SimpleTask task2 = new SimpleTask(2, "Купить хлеб");
        SimpleTask task3 = new SimpleTask(3, "Позвонить другу");

        Todos todos = new Todos();
        todos.add(task1);
        todos.add(task2);
        todos.add(task3);

        Task[] expected = {task1, task2};
        Task[] actual = todos.search("Купить");
        assertArrayEquals(expected, actual);
    }
}