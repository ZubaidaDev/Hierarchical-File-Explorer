/*
 * Hierarchical File System Explorer
 * Developed as part of the CSC301 Data Structures and Algorithms Course
 * Abu Dhabi University
 */

package edu.csc301.fs;
import java.util.List;

/**
 * Core contract for a general (n-ary) tree node used in the File System Explorer.
 * IMPLEMENTATION IS REQUIRED by students in concrete classes (e.g., FolderNode, FileNode).
 */
public interface TreeNode {
    // ---- Identity ----
    String getName();
    void setName(String newName);

    // ---- Type info ----
    boolean isFolder(); // FolderNode: true, FileNode: false

    // ---- Parent / Child relationships ----
    TreeNode getParent() ;
    void setParent(TreeNode parent);

    /**
     * Returns direct children. For files (leaves), this should be an empty list.
     * For folders, this should be a modifiable or unmodifiable view per your design.
     */
    List<TreeNode> getChildren();

    /**
     * Adds a direct child to this node.
     * REQUIREMENTS (students implement/enforce):
     * - Only folders can accept children.
     * - Names must be unique among siblings (case-insensitive).
     * - Child's parent must be set to this node.
     */
    void addChild(TreeNode child);

    /**
     * Removes a direct child by name.
     * Return true if a child was removed, false otherwise.
     */
    boolean removeChild(String name);

    // ---- Navigation & Info ----
    /**
     * Depth from root (root has depth 0).
     * Implementations may compute directly or delegate to a shared base.
     */
    int depth();

    /**
     * Full absolute path from root (e.g., root/Documents/Notes.txt).
     * Students must implement the logic.
     */
    String getPath();
}

