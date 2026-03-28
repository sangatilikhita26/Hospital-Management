package ProjectReview;

class AppointmentQueue
{

    int front = -1; //1st patient
    int rear = -1; //last patient 

    Patient[] queue = new Patient[10];

    void enqueue(Patient p)
    {
        if (rear == 9) 
        {
            System.out.println("Queue Full");
            return;
        }

        if (front == -1)
            front = 0;

        queue[++rear] = p;
    }

    Patient dequeue() 
    {
        if (front == -1 || front > rear) 
        {
            System.out.println("Queue Empty");
            return null;
        }

        return queue[front++];
    }
}