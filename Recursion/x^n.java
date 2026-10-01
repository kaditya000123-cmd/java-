//order complexity analysis
//amount of space or time taken by  an algorithm/code is function of input size
//not for actual time taken


//Master's theorem
//master's theorem or master;s theorem is a directly way to get the solution for a recursive codes time complexity.master;sealedtheorem works 
//only for the folloeing type of recurrences . 
//master's only for the following type of recurrences that can be transformed into the following type

/*
T(n)=aT(n/b)+f(n) where a>=1 and b>1
there are the following three cases:
if f(n) =0(n^c) where c<log b^a then T(n)=0(n*logb^a)
if f(n) =0(n^c) where c = log b^a then T(n) = 0(n^c *log n)
if f(n) = 



how does it work ?
this is how a recursive tree for such problem will be like :














in the recurrence tree method we calculate the total work done .
case 1: if the work at leaves is polynomial more then leave are the dominant part and result become the work done at leaves.
case 2: it work done at leaves and root is asymptotically the same then our result becomes height multiplied by work at any level.
case 3: if work done at the root is asymptotically more then our result becomes work at the root .

example of some standard algorithm whose time complexity can be evaluated using the master theorem .
* Merge Sort: T(n)=T(n/2)+0(1).it also falls in case 2 as c is 0and log b^a is also 0.so the solution is 0(log n)


*/