/*
 * Hierarchical File System Explorer
 * Developed as part of the CSC301 Data Structures and Algorithms Course
 * Abu Dhabi University
 */

package edu.csc301.fs;
import java.util.List;

/**
 * Partial implementation that shares ONLY name/parent handling and depth().
 * Intentionally leaves children and path logic to students.
 */
public abstract class AbstractTreeNode implements TreeNode {
    private String name;
    private TreeNode parent;

    protected AbstractTreeNode(String name, TreeNode parent) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must be non-empty.");
        }
        this.name = name.trim();
        this.parent = parent;
    }

    // ---- Identity ----
    @Override
    public String getName() { return name; }

    @Override
    public void setName(String newName) {
        if (newName == null || newName.isBlank()) { //name.trim().isEmpty()
            throw new IllegalArgumentException("Name must be non-empty.");
        }
        this.name = newName.trim();
    }

    // ---- Parent ----
    @Override
    public TreeNode getParent() { return parent; }

    @Override
    public void setParent(TreeNode parent) { this.parent = parent; }

    // ---- Children API (left for students to implement in concrete classes) ----
    @Override
    public abstract List<TreeNode> getChildren();

    @Override
    public abstract void addChild(TreeNode child);

    @Override
    public abstract boolean removeChild(String name);

    // ---- Type info ----
    @Override
    public abstract boolean isFolder();

    // ---- Navigation & Info ----
    @Override
    public int depth() {
        int d = 0;
        TreeNode p = getParent();
        while (p != null) {
            d++;
            p = p.getParent();
        }
        return d;
    }

    /**
     * Path building is intentionally NOT provided.
     * Students must implement their own strategy (recursive up to root, etc.).
     */
    @Override
    public abstract String getPath();
}

