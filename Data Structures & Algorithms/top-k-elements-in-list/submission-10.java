class Solution {
  public int[] topKFrequent(int[] nums, int k) {
 int res[]= new int[k];

HashMap<Integer,Integer> map = new HashMap<>();
for(int num:nums){
    map.put(num,map.getOrDefault(num,0)+1);
}
PriorityQueue<Integer>priorityQueue=new PriorityQueue<>((a,b)->map.get(a)-map.get(b));

for(int key:map.keySet()){
    
    priorityQueue.offer(key);//pushing
    if(priorityQueue.size()>k){
        priorityQueue.poll();//poping
    }
}

for(int i=0;i<k;i++){
    res[i]=priorityQueue.poll();
}
return res;
  }
}
// why we initialise PriorityQueue like this:
// new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));
// We are telling Java how to arrange elements inside the PriorityQueue.

// 1. Normal PriorityQueue
// PriorityQueue<Integer> pq = new PriorityQueue<>();


// By default, Java creates a Min Heap.

// For example:
// pq.offer(30);
// pq.offer(10);
// pq.offer(20);


// When you call:
// pq.poll();


// It removes 10 because it is the smallest number.
// Here, Java compares the actual numbers.


// 2. PriorityQueue with Comparator
// PriorityQueue<Integer> pq =
//     new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));


// Now Java does something different.

// Instead of comparing actual numbers, it compares their frequencies in the HashMap.

// Suppose:
// map = {
//     10 -> 5,
//     20 -> 2,
//     30 -> 8
// };


// When Java compares 10 and 20:
// map.get(10) - map.get(20)


// Becomes:
// 5 - 2 = 3


// It uses the frequency to determine priority.

// So when you call:
// pq.poll();


// It removes 20, because its frequency (2) is the smallest.


// what 3 actual denotes here?

// map = {
//     10 -> 5,
//     20 -> 2
// };

// map.get(10) - map.get(20)
// 5 - 2 = 3

// he Comparator follows these rules:
// Result	Meaning
// Negative	a comes before b
// Positive	b comes before a
// Zero	Both have equal priority
// So, when the result is 3 (positive), Java gives 20 higher priority than 10.


















