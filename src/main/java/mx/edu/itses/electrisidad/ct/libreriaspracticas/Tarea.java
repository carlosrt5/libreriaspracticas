/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.libreriaspracticas;

/**
 *
 * @author cr430
 */
public class Tarea {
   public int id;
   public String name ;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTaskComleted(boolean taskComleted) {
        this.taskComleted = taskComleted;
    }

    public String getDescription() {
        return description;
    }

    public boolean isTaskComleted() {
        return taskComleted;
    }

    public Tarea(int id, String name, String description, boolean taskComleted) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.taskComleted = taskComleted;
    }
   public String description;
   public boolean taskComleted;

    @Override
    public String toString() {
        return "Tarea{" + "id=" + id + ", name=" + name + ", description=" 
                + description + ", taskComleted=" + taskComleted + '}';
    }
   
}
