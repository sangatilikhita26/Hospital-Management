package ProjectReview;

class Patient 
{

    int id;
    String name;
    int age;
    int priority;  //priorityqueue
    Patient next; //linkedlist

    Patient(int id, String name, int age, int priority) 
    {
        this.id = id;
        this.name = name;
        this.age = age;
        this.priority = priority;
        this.next = null;
    }

    void display() 
    {
        System.out.println("ID: " + id + " Name: " + name + " Age: " + age);
    }
    
}
