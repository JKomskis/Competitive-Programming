import java.util.*;

public class Buzzwords {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String line = in.nextLine().trim().toLowerCase();
		while(line.length() > 0) {
			if(line.length() == 1) {
				System.out.println();
				line = in.nextLine().trim().toLowerCase();
				continue;
			}
			
			Trie t = new Trie();
			int nextSpace = line.indexOf(" ");
			while(nextSpace != -1) {
				line = line.substring(0, nextSpace) + line.substring(nextSpace+1);
				nextSpace = line.indexOf(" ");
			}
			
			int mostCommon = 0;
			Queue<TrieNode> leaves = new LinkedList<>();
			for(int i = 0; i < line.length(); ++i) {
				TrieNode node = t.addKey(line.substring(i, i+1));
				++node.occurences;
				//if(node.occurences == 1) {
					leaves.add(node);
				//}
				mostCommon = Math.max(mostCommon, node.occurences);
			}
			System.out.println( (mostCommon>1) ? mostCommon : "");
			if(mostCommon <= 1) {
				line = in.nextLine().trim().toLowerCase();
				continue;
			}
			
			int length = 2;
			while(length < line.length()) {
				mostCommon = 0;
				Queue<TrieNode> newLeaves = new LinkedList<>();
				for(int i = length-1; i < line.length(); ++i) {
					TrieNode node = leaves.poll();
					TrieNode newNode = node.getNext(line.charAt(i));
					++newNode.occurences;
					newLeaves.add(newNode);
					mostCommon = Math.max(mostCommon, newNode.occurences);
				}
				
				System.out.println( (mostCommon>1) ? mostCommon : "");
				if(mostCommon <= 1) {
					break;
				}
				++length;
				leaves = newLeaves;
			
			}
			
			line = in.nextLine().trim().toLowerCase();
		}
	}
}

class Trie {
	TrieNode root;
	
	public Trie() {
		root = new TrieNode();
	}
	
	public TrieNode addKey(String key) {
		TrieNode currNode = root;
		for(int currChar = 0; currChar < key.length(); ++currChar) {
			currNode = currNode.getNext(key.charAt(currChar));
		}
		
		currNode.setIsKey(true);
		return currNode;
	}
	
	public String toString() {
		return root.toString();
	}
}

class TrieNode {
	TrieNode[] nextPtrs;
	boolean isKey;
	char alphabetStart = 'a';
	int alphabetLength = 26;
	public int occurences;
	
	public TrieNode() {
		nextPtrs = new TrieNode[alphabetLength];
		isKey = false;
		occurences = 0;
	}
	
	public TrieNode getNext(char nextChar) {
		if(nextPtrs[nextChar-alphabetStart] == null) {
			nextPtrs[nextChar-alphabetStart ] = new TrieNode();
		}
		return nextPtrs[nextChar-alphabetStart ];
	}
	
	public boolean getIsKey() {
		return isKey;
	}
	
	public void setIsKey(boolean newValue) {
		isKey = newValue;
	}
	
	public String toString() {
		return toString("");
	}
	
	public String toString(String prefix) {
		String str = "";
		if(isKey) {
			str += "\"" + prefix + "\" ";
		}
		for(int i = 0; i < nextPtrs.length; ++i) {
			if(nextPtrs[i] != null) {
				str += nextPtrs[i].toString(prefix + (char)(alphabetStart+i));
			}
		}
		return str;
	}
}