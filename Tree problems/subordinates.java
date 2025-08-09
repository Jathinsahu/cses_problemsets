import java.io.*;
import java.util.*;

class subordinates {
    static List<List<Integer>> g; // Adjacency list to store subordinates of each employee
    static int[] subCount;        // subCount[i] = number of subordinates under employee i

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine()); // Number of employees (0 is the CEO)
        g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        subCount = new int[n];

        // Reading boss information and building the subordinate graph
        StringTokenizer st = new StringTokenizer("");
        for (int i = 1; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int boss = Integer.parseInt(st.nextToken()) - 1; // Convert to 0-index
            g.get(boss).add(i); // Employee i is a subordinate of 'boss'
        }

        // We will store DFS order for later bottom-up processing
        int[] order = new int[n];
        int idx = 0;

        // Iterative DFS to avoid stack overflow in deep trees
        // (Recursive DFS could cause a StackOverflowError for large N)
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0); // Start DFS from the CEO (0)
        while (!stack.isEmpty()) {
            int u = stack.pop();
            order[idx++] = u;
            for (int v : g.get(u)) stack.push(v);
        }

        // Process nodes in reverse DFS order to calculate subordinates count
        for (int i = n - 1; i >= 0; i--) {
            int u = order[i];
            int total = 0;
            for (int v : g.get(u)) total += 1 + subCount[v]; // 1 for the child + their subordinates
            subCount[u] = total;
        }

        // Output all subordinate counts
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(subCount[i]).append(' ');
        System.out.println(sb);
    }
}
