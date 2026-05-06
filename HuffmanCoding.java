import java.util.*;

class Solution {

    ArrayList<String> ans;
    static int sequence; // insertion order

    class Node {
        char ch;
        int freq;
        Node left, right;
        int seq;

        Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
            this.seq = sequence++; // assign order
        }
    }

    public ArrayList<String> huffmanCodes(String s, int f[]) {

        ans = new ArrayList<>();
        sequence = 0; // reset for each test case

        PriorityQueue<Node> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (a.freq == b.freq) {
                        return a.seq - b.seq; // stable behavior
                    }
                    return a.freq - b.freq;
                }
        );

        // Create nodes and insert into PQ
        for (int i = 0; i < f.length; i++) {
            pq.add(new Node(s.charAt(i), f[i]));
        }

        // Build Huffman Tree
        while (pq.size() > 1) {

            Node x = pq.poll();
            Node y = pq.poll();

            Node newNode = new Node('\0', x.freq + y.freq);

            newNode.left = x;
            newNode.right = y;

            pq.add(newNode);
        }

        Node root = pq.poll();

        // Generate Huffman Codes
        generate(root, "");

        return ans;
    }

    void generate(Node root, String code) {

        if (root == null)
            return;

        // Leaf node
        if (root.left == null && root.right == null) {

            ans.add(code.length() > 0 ? code : "0");
            return;
        }

        generate(root.left, code + "0");
        generate(root.right, code + "1");
    }

    // Main Method
    public static void main(String[] args) {

        Solution obj = new Solution();

        String s = "abcdef";

        int[] freq = {5, 9, 12, 13, 16, 45};

        ArrayList<String> result = obj.huffmanCodes(s, freq);

        System.out.println("Huffman Codes:");

        for (int i = 0; i < result.size(); i++) {
            System.out.println(s.charAt(i) + " -> " + result.get(i));
        }
    }
}