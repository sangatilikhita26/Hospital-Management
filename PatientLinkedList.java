package ProjectReview;

class PatientLinkedList {

    Patient head;

    public void addPatient(int id, String name, int age, int priority)
    {

        Patient newPatient = new Patient(id, name, age, priority);

        if (head == null) 
        {
            head = newPatient;
            return;
        }

        Patient temp = head;

        while (temp.next != null) 
        {
            temp = temp.next;
        }

        temp.next = newPatient;
    }

    void displayPatients() 
    {
        Patient temp = head;

        while (temp != null) 
        {
            temp.display();
            temp = temp.next;
        }
    }
}
