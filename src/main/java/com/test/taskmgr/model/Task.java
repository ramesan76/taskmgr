package com.test.taskmgr.model;

/**
 * Task record representing a task entity.
 * 
 * @param id          the unique identifier of the task
 * @param title       the title of the task
 * @param description the description of the task
 * @param status      the status of the task ("pending" & "completed")
 */
public record Task(Integer id, String title, String description, String status) {

}
