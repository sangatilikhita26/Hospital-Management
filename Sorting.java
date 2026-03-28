package ProjectReview;

class Sorting 
{
    static void bubbleSort(Patient[] arr, int n) 
    {

        for (int i = 0; i < n - 1; i++) 
        {
            for (int j = 0; j < n - i - 1; j++) 
            {
                if (arr[j].id > arr[j + 1].id) 
                {
                    Patient temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}