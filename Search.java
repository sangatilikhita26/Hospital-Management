package ProjectReview;

class Search 
{

    static Patient linearSearch(Patient[] arr, int n, int id) {

        for (int i = 0; i < n; i++) {

            if (arr[i].id == id)
                return arr[i];
        }

        return null;
    }
}
