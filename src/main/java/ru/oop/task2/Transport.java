package ru.oop.task2;

/**
 * Транспорт
 */
public interface Transport extends Positioned {
    /**
     * Проехать указанный путь
     */
    void moveTo(Person person, Position destination);
}
