import java.util.*;

public class Bing {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int searches = in.nextInt();
		
		Trie trie = new Trie();
		for(int i = 0; i < searches; ++i) {
			String search = in.next();
			System.out.println(trie.count(search));
			trie.addKey(search);
		}
	}
}


class Trie {
	TrieNode root;
	
	public Trie() {
		root = new TrieNode();
	}
	
	public void addKey(String key) {
		TrieNode currNode = root;
		for(int currChar = 0; currChar < key.length(); ++currChar) {
			currNode = currNode.getNext(key.charAt(currChar));
		}
		
		currNode.setIsKey(true);
		currNode.setCount(currNode.getCount()+1);
	}
	
	public String toString() {
		return root.toString();
	}
	
	public int count(String key) {
		TrieNode currNode = root;
		for(int currChar = 0; currChar < key.length(); ++currChar) {
			currNode = currNode.getNext(key.charAt(currChar));
		}
		return currNode.count();
	}
}

class TrieNode {
	TrieNode[] nextPtrs;
	boolean isKey;
	int count;
	
	public TrieNode() {
		nextPtrs = new TrieNode[26];
		isKey = false;
		count = 0;
	}
	
	public TrieNode getNext(char nextChar) {
		if(nextPtrs[nextChar-'a'] == null) {
			nextPtrs[nextChar-'a'] = new TrieNode();
		}
		return nextPtrs[nextChar-'a'];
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
				str += nextPtrs[i].toString(prefix + (char)('a'+i));
			}
		}
		return str;
	}
	
	public int getCount() {
		return count;
	}
	
	public void setCount(int newCount) {
		count = newCount;
	}
	
	public int count() {
		int c = 0;
		if(isKey) {
			c += count;
		}
		for(int i = 0; i < nextPtrs.length; ++i) {
			if(nextPtrs[i] != null) {
				c += nextPtrs[i].count();
			}
		}
		return c;
	}
}