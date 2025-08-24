Created by Cooper Brice ctb220006

Project 3: Quicksort

Developed on Apache NetBeans IDE 25 using JDK 23

To run:
1. Open terminal. Navigate to directory that contains files.
2. Compile main.java
	javac Main.java
3. Run:
	java Main 10000 report.txt unsorted.txt sorted.txt
-first argument is size of array
-second argument is file for report
-third argument is file for unsorted list
-fourth argument is file for sorted list

Samples:

Array Size = 100
FIRST_ELEMENT : PT0.0004974S
RANDOM_ELEMENT : PT0.0002209S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0001968S
MEDIAN_OF_THREE_ELEMENTS : PT0.0001611S

Array Size = 5000
FIRST_ELEMENT : PT0.0053995S
RANDOM_ELEMENT : PT0.0016327S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0022242S
MEDIAN_OF_THREE_ELEMENTS : PT0.0011597S

Array Size = 10000
FIRST_ELEMENT : PT0.0095783S
RANDOM_ELEMENT : PT0.0040723S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0038026S
MEDIAN_OF_THREE_ELEMENTS : PT0.0018063S

Array Size = 500000
FIRST_ELEMENT : PT0.2211116S
RANDOM_ELEMENT : PT0.2120341S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.2047185S
MEDIAN_OF_THREE_ELEMENTS : PT0.1837052S


Samples for sorted lists:

Array Size = 100
FIRST_ELEMENT : PT0.0006783S
RANDOM_ELEMENT : PT0.0002683S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0002114S
MEDIAN_OF_THREE_ELEMENTS : PT0.0001511S

Array Size = 5000
FIRST_ELEMENT : PT0.0221095S
RANDOM_ELEMENT : PT0.0045501S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0022123S
MEDIAN_OF_THREE_ELEMENTS : PT0.0007833S

Array Size = 10000
FIRST_ELEMENT : PT0.0529152S
RANDOM_ELEMENT : PT0.0052335S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0032357S
MEDIAN_OF_THREE_ELEMENTS : PT0.0022507S


Samples for almost sorted lists:

Array Size = 100
FIRST_ELEMENT : PT0.0004115S
RANDOM_ELEMENT : PT0.0001746S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0001663S
MEDIAN_OF_THREE_ELEMENTS : PT0.0001066S

Array Size = 5000
FIRST_ELEMENT : PT0.0078251S
RANDOM_ELEMENT : PT0.0011955S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0023344S
MEDIAN_OF_THREE_ELEMENTS : PT0.0019765S

Array Size = 10000
FIRST_ELEMENT : PT0.0105284S
RANDOM_ELEMENT : PT0.0030867S
MEDIAN_OF_THREE_RANDOM_ELEMENTS : PT0.0041351S
MEDIAN_OF_THREE_ELEMENTS : PT0.0033827S

The fastest pivot selection strategy on a purely random array is the median of three elements. This is because it gives the best chance of picking an element in the middle of the list. The first element and random element strategies only pick one element, so their chances of finding a suboptimal element is high. The median of three random elements is the next best method, but because there is no guarantee that it will pick three different elements, it can also produce less optimal numbers. (For example, if a partition contains three elements, the median of three will use all three to correctly pick the median element to be the pivot, but the three random may pick the same element two or three times, which may not produce the median element of the partition.)

When the list is fully sorted, the median of three is still the best pivot selection strategy because it will always pick the median to be the pivot. The first element method is the worst because it will always pick the worst element to be the pivot.

When the list is almost sorted, the random element pivot strategy was the fastest. The median of three elements on an almost sorted array can pick skewed pivots if one of the elements it chooses is misplaced. Random avoids this by choosing a single purely random element.