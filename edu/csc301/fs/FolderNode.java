/*
 * Hierarchical File System Explorer
 * Developed as part of the CSC301 Data Structures and Algorithms Course
 * Abu Dhabi University
 */

package edu.csc301.fs;

import java.util.ArrayList;
import java.util.List;

public class FolderNode extends AbstractTreeNode {
	private ArrayList<TreeNode> children;

	public FolderNode(String name, TreeNode parent) {
		super(name, parent);
		this.children = new ArrayList<>();
	}

	@Override
	public List<TreeNode> getChildren() {
		return children;
	}

	@Override
	public void addChild(TreeNode child) {
		if (child == null) {
			throw new IllegalArgumentException("Child cannot be null.");
		}

		// Check for duplicate name (case-insensitive)
		for (TreeNode c : children) {
			if (c.getName().equalsIgnoreCase(child.getName())) {
				throw new IllegalArgumentException("A node with this name already exists in this folder.");
			}
		}

		child.setParent(this); // Set the parent of this child

		children.add(child); // Add child to folder
	}

	@Override
	public boolean removeChild(String name) {
		for (int i = 0; i < children.size(); i++) {
			if (children.get(i).getName().equalsIgnoreCase(name)) {
				children.remove(i);
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean isFolder() {
		return true; // This (node) is a folder
	}

	@Override
	public String getPath() {
		if (getParent() == null) { // Root has no parent so just return its name
			return getName();
		}
		return getParent().getPath() + "/" + getName(); // Recursively build the full path
	}
}

