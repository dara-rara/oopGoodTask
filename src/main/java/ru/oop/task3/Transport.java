package ru.oop.task3;

/**
 * Транспорт
 */
public interface Transport extends Positioned {
    /**
     * Проехать указанный путь
     */
    void moveTo(Position positionPerson, Position destination);
}
