package ProjectReview;

//Emergency queue implemented using Max Heap

class EmergencyPriorityQueue
{
	Patient[] heap = new Patient[10]; // arr to store patients in heap
	int n = 0; // current no of patients in heap

	// Insert emergency patient into heap
	void insert(Patient p) {
		heap[n] = p; // place new patient at the end of heap
		int i = n; // store index of the inserted patient
		n++; // inc heap size

		// Heapify upward to maintain heap property
		while (i > 0 && heap[(i - 1) / 2].priority < heap[i].priority) 
		{
			// swap child with parent
			Patient temp = heap[i];
			heap[i] = heap[(i - 1) / 2];
			heap[(i - 1) / 2] = temp;

			// move index to parent position
			i = (i - 1) / 2;
		}
	}

	// Remove highest priority patient-root
	Patient remove()
	{
		if (n == 0) // if heap is empty
			return null;

		Patient root = heap[0]; // store highest priority patient

		heap[0] = heap[n - 1]; // move last patient to root
		n--; // red heap size

		heapify(heap, n, 0); // restore heap property

		return root; // return treated patient
	}

	// Heapify method
	public void heapify(Patient[] heap, int n, int i)
	{
		int large = i; // assume current node is largesttt
		int lc = (2*i)+1; // left child index
		int rc = (2*i)+2; // right child index

		// check if left child exists nd has higher priority
		if (lc < n && heap[lc].priority > heap[large].priority) 
		{
			large = lc; // update largest index
		}

		// check if right child exists nd has higher priority
		if (rc < n && heap[rc].priority > heap[large].priority) 
		{
			large = rc; // update largest index
		}

		// if largest element is not the current node
		if (large != i)
		{
			// swap current node with largest child
			Patient temp = heap[i];
			heap[i] = heap[large];
			heap[large] = temp;

			// recursively heapify the affected subtree
			heapify(heap, n, large);
		}
	}
}
