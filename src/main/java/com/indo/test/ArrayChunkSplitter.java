package com.indo.test;

import java.util.ArrayList;
import java.util.List;

public class ArrayChunkSplitter {

    
    public static List<List<Integer>> splitArrayIntoChunks(int[] array, int chunkSize) {
        List<List<Integer>> chunks = new ArrayList<>();
        
        if (array == null || chunkSize <= 0) {
            return chunks;  
        }

        for (int i = 0; i < array.length; i += chunkSize) {
            List<Integer> chunk = new ArrayList<>();
            for (int j = i; j < i + chunkSize && j < array.length; j++) {
                chunk.add(array[j]);
            }
            chunks.add(chunk);
        }
        
        return chunks;
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        int chunkSize = 3;

        List<List<Integer>> chunks = splitArrayIntoChunks(array, chunkSize);

        // Printing each chunk
        for (List<Integer> chunk : chunks) {
            System.out.println(chunk);
        }
    }
}

