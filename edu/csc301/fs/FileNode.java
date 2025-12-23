/*
 * Hierarchical File System Explorer
 * Developed as part of the CSC301 Data Structures and Algorithms Course
 * Abu Dhabi University
 */

package edu.csc301.fs;

import java.util.List;

public class FileNode extends AbstractTreeNode {

	public FileNode(String name, TreeNode parent) {
		super(name, parent);
	}

	@Override
	public List<TreeNode> getChildren() {
		return new java.util.ArrayList<>(); // always empty, file has no children
	}

	@Override
	public void addChild(TreeNode child) {
	    throw new IllegalArgumentException("Cannot add a child to a file node.");
	}

	@Override
	public boolean removeChild(String name) {
		return false; // Files dont have children
	}

	@Override
	public boolean isFolder() {
		return false; // THIS node represents a file
	}

	@Override
	public String getPath() {
		// Same as FolderNode method
		if (getParent() == null) {
			return getName();
		}
		return getParent().getPath() + "/" + getName();
	}
}

