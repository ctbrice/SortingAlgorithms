
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Random;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Main class for Quicksorter
 * 
 * @author cooper brice ctb220006
 */
public class Main {
    
    /**
     * Main method to run Quicksorter
     * Takes in size of list to be sorted, file of report, file of unsorted list, and file of sorted list
     * 
     * @param args
     */
    public static void main(String args[]) throws IOException
    {
        int arraySize = Integer.parseInt(args[0]);
        String reportFileName = args[1];
        String unsortedFileName = args[2];
        String sortedFileName = args[3];
        
        ArrayList<Integer> list = QuickSorter.generateRandomList(arraySize);
        
        writeListToFile(list, unsortedFileName);
        
        ArrayList<String> reportLines = new ArrayList<>();
        reportLines.add("Array Size = " + arraySize);
        
        ArrayList<Integer> sortedList = null;
        
        for (QuickSorter.PivotStrategy strategy : QuickSorter.PivotStrategy.values()) {
            ArrayList<Integer> copy = new ArrayList<>(list);
            Duration duration = QuickSorter.timedQuickSort(copy, strategy);
            reportLines.add(strategy + " : " + duration);
            
            sortedList = copy;
        }
        
        Files.write(Paths.get(reportFileName), reportLines);
        
        writeListToFile(sortedList, sortedFileName);
    }
    
    private static void writeListToFile(ArrayList<Integer> list, String filePath) throws IOException
    {
        List<String> lines = list.stream()
                                 .map(String::valueOf)
                                 .collect(Collectors.toList());
        Files.write(Paths.get(filePath), lines);
    }
    
}
