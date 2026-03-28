package ProjectReview;

class HashTable 
{
    Patient[] table = new Patient[20];

    int hash(int key) 
    {
        return key % 20;
    }

    void insert(Patient p)
    {

        int index = hash(p.id);

        while (table[index] != null) {
            index = (index + 1) % 20;
        }

        table[index] = p;
    }

    Patient search(int id) 
    {

        int index = hash(id);

        while (table[index] != null) 
        {

            if (table[index].id == id)
                return table[index];

            index = (index + 1) % 20;
        }

        return null;
    }
}
