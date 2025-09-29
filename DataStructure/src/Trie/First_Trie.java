public class First_Trie {
    static class Node {
        Node[] children;
        boolean eow;

        public Node() {
            children = new Node[26]; // 26 array size
            for (int i = 0; i < 26; i++) {
                children[i] = null; // initial keeping all as null
            }
            eow=false; //initial keeping all as false
        }
    }

    static Node root=new Node();

    public static void insert(String word){
        for(int i=0;i<word.length();i++){
//            find the index
            int idx=word.charAt(i) - 'a';
//            Check if its null
            if(root.children[idx]==null){
                root.children[idx]=new Node();
            }
//            if its last letter then make it true
            if(i==word.length()-1){
                root.children[idx].eow=true;
            }
            root=root.children[idx];
        }
    }

    public static void main(String[] args){
        String words[]={"the","a","there","their","any"};
        for(int i=0;i< words.length;i++){
            insert(words[i]);
        }
    }

}