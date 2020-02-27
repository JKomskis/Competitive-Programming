import java.util.*;

public class Phonelist {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int cases = in.nextInt();
		
		while(cases --> 0) {
		
			TernarySearchTree tst = new TernarySearchTree();
			int numbers = in.nextInt();
			boolean consistent = true;
			for(int i = 0; i < numbers; ++i) {
				String number = in.next();
				if(consistent) {
					consistent = tst.addKey(number);
				}
			}
			
			System.out.println(consistent ? "YES" : "NO");
		}
	}
}

class TernarySearchTree {
	TSTNode root;
	
	public boolean addKey(String key) {
		if(root == null) {
			root = new TSTNode(key.charAt(0));
		}
		
		TSTNode currNode = root;
		boolean consistent = true;
		int currChar = 0;
		while(currChar < key.length()) {
			if(currNode.getNodeValue() < key.charAt(currChar)) {
				if(currNode.loChild == null) {
					currNode.loChild = new TSTNode(key.charAt(currChar));
				}
				currNode = currNode.loChild;
			} else if(currNode.getNodeValue() > key.charAt(currChar)) {
				if(currNode.hiChild == null) {
					currNode.hiChild = new TSTNode(key.charAt(currChar));
				}
				currNode = currNode.hiChild;
			} else {
				++currChar;
				if(currChar == key.length()) break;
				if(currNode.equalChild == null) {
					currNode.equalChild = new TSTNode(key.charAt(currChar));
				}
				if(currNode.getIsKey()) {
					consistent = false;
				}
				currNode = currNode.equalChild;
			}
		}
		
		consistent &= currNode.isLeaf();
		currNode.setIsKey(true);
		return consistent;
	}
	
	public String toString() {
		if(root == null) return "";
		return root.toString();
	}
}

class TSTNode {
	public TSTNode loChild;
	public TSTNode equalChild;
	public TSTNode hiChild;
	char nodeValue;
	boolean isKey;
	
	public TSTNode(char value) {
		this.nodeValue = value;
	}
	
	public boolean getIsKey() {
		return isKey;
	}
	
	public void setIsKey(boolean newValue) {
		isKey = newValue;
	}
	
	public char getNodeValue() {
		return nodeValue;
	}
	
	public String toString() {
		return toString("");
	}
	
	public String toString(String prefix) {
		String str = "";
		if(isKey) {
			str += "\"" + (prefix+nodeValue) + "\" ";
		}
		
		if(loChild != null)
			str += loChild.toString(prefix);
		if(equalChild != null)
			str += equalChild.toString(prefix + nodeValue);
		if(hiChild != null)
			str += hiChild.toString(prefix);
		
		return str;
	}
	
	public boolean isLeaf() {
		return equalChild == null;
	}
	
}


class Trie {
	TrieNode root;
	
	public Trie() {
		root = new TrieNode();
	}
	
	public boolean addKey(String key) {
		TrieNode currNode = root;
		boolean consistent = true;
		for(int currChar = 0; currChar < key.length(); ++currChar) {
			currNode = currNode.getNext(key.charAt(currChar));
			if(currNode.getIsKey()) {
				consistent = false;
			}
		}
		
		consistent &= currNode.isLeaf();
		currNode.setIsKey(true);
		return consistent;
	}
	
	public String toString() {
		return root.toString();
	}
}

class TrieNode {
	TrieNode[] nextPtrs;
	boolean isKey;
	
	public TrieNode() {
		nextPtrs = new TrieNode[10];
		isKey = false;
	}
	
	public TrieNode getNext(char nextChar) {
		if(nextPtrs[nextChar-'0'] == null) {
			nextPtrs[nextChar-'0'] = new TrieNode();
		}
		return nextPtrs[nextChar-'0'];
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
	
	public boolean isLeaf() {
		for(TrieNode tn: nextPtrs) {
			if(tn != null) {
				return false;
			}
		}
		return true;
	}
}