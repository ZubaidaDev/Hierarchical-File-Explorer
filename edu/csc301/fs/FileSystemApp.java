/*
 * Hierarchical File System Explorer
 * Developed as part of the CSC301 Data Structures and Algorithms Course
 * Abu Dhabi University
 */

package edu.csc301.fs;

import java.util.List;
import java.util.Scanner;

public class FileSystemApp {

	private static int singleChildCount = 0; // used by menu option 8 to count folders with exactly one child

	public static void main(String[] args) {
		// initialize root node and a "current" pointer here
		TreeNode root = new FolderNode("root", null);
		TreeNode current = root;

		Scanner in = new Scanner(System.in);
		while (true) {
			System.out.println("\n-- File System Explorer --");
			System.out.println("1) Add Folder");
			System.out.println("2) Add File");
			System.out.println("3) Display Contents (Current)");
			System.out.println("4) Navigate to Subfolder");
			System.out.println("5) Go Back to Parent");
			System.out.println("6) Search (Recursive)");
			System.out.println("7) Display Full Tree");
			System.out.println("8) Show folders that have exactly one item"); // and total count
			System.out.println("9) Delete item from current directory");
			System.out.println("10) Search files by Extension");
			System.out.println("11) Exit");
			System.out.print("Choose: ");

			String choice = in.nextLine().trim();

			try {
				switch (choice) {
				case "1":
					// -------------1. Add Folder
					if (!current.isFolder()) {
						System.out.println("Cannot add a folder inside a file.");
						break;
					}

					System.out.print("Enter folder name: ");
					String folderName = in.nextLine().trim();

					TreeNode newFolder = new FolderNode(folderName, current);

					current.addChild(newFolder); // addChild() in FolderNode will check for duplicate names

					System.out.println("Folder created: " + newFolder.getPath());
					break;
				case "2":
					// -------------2. Add File
					if (!current.isFolder()) {
						System.out.println("Cannot add a file inside a file.");
						break;
					}
					System.out.print("Enter file name: ");
					String fileName = in.nextLine().trim();

					TreeNode newFile = new FileNode(fileName, current);

					// addChild in FolderNode check unique names too
					current.addChild(newFile);

					System.out.println("File created: " + newFile.getPath());
					break;
				case "3":
					// -------------3. Display contents of current directory
					System.out.println("Current directory: " + current.getPath());

					// For files, there is nothing to list
					if (!current.isFolder()) {
						System.out.println("This is a file. It has no contents.");
						break;
					}

					List<TreeNode> children = current.getChildren();

					if (children.isEmpty()) {
						System.out.println("(empty)");
					} else {
						System.out.println("Contents:");
						for (TreeNode child : children) {
							String type = child.isFolder() ? "[Folder]" : "[File]";
							System.out.println(" - " + type + " " + child.getName());
						}
					}
					break;
				case "4":
					// -------------4. Navigate to Subfolder
					if (!current.isFolder()) {
						System.out.println("Cannot navigate inside a file.");
						break;
					}

					System.out.print("Enter folder name to navigate into: ");
					String target = in.nextLine().trim();

					// Search among children of the current folder
					TreeNode next = null;

					for (TreeNode child : current.getChildren()) {
						// Match folder name (case-insensitive) AND must be a folder
						if (child.getName().equalsIgnoreCase(target) && child.isFolder()) {
							next = child;
							break;
						}
					}

					if (next == null) {
						System.out.println("No such subfolder.");
					} else {
						current = next; // Move the pointer into the selected folder
						System.out.println("Moved to: " + current.getPath());
					}
					break;
				case "5":
					// -------------5. Go Back to Parent
					if (current.getParent() == null) {
						System.out.println("Already at root. Cannot go back.");
					} else {
						current = current.getParent();
						System.out.println("Moved to: " + current.getPath());
					}
					break;
				case "6":
					// -------------6. Search (Recursive)
					System.out.print("Enter name to search for: ");
					String searchName = in.nextLine().trim();

					System.out.println("Searching for \"" + searchName + "\"...");
					searchTree(root, searchName); // start search from the root node
					break;
				case "7":
					// -------------7. Display Full Tree
					System.out.println("a print of the Tree of the system:");
					printAllTree(root, 0);
					break;
				case "8":
					// -------------8. Show folders that have exactly one item and total count
					singleChildCount = 0;
					listSingleChildFolders(root);

					if (singleChildCount == 0) {
						System.out.println("No folders with exactly one item found.");
					} else {
						System.out.println("Total folders with exactly one item: " + singleChildCount);
					}
					break;
				case "9":
					// -------------9. Delete item from current directory
					if (!current.isFolder()) {
						System.out.println("You are inside a file. Go back to a folder to delete.");
						break;
					}
					System.out.print("Enter name of file/folder to delete: ");
					String deleteName = in.nextLine().trim();

					// Find the matching child in the current folder
					TreeNode toDelete = null;
					for (TreeNode child : current.getChildren()) {
						if (child.getName().equalsIgnoreCase(deleteName)) {
							toDelete = child; // store reference so we can get its path later
							break;
						}
					}
					if (toDelete == null) { // If not found
						System.out.println("No such file or folder in the current directory.");
						break;
					}

					String deletedPath = toDelete.getPath(); // remember path before deletion cuz reference is lost then

					boolean removed = current.removeChild(toDelete.getName()); // removeChild to delete from children
																				// list

					if (removed) { // Print result
						System.out.println("Deleted: " + deletedPath);
					} else {
						System.out.println("Could not delete \"" + deleteName + "\".");
					}
					break;
				case "10":
					// -------------10. Search files by extension
					System.out.print("Enter file extension (example: .txt): ");
					String ext = in.nextLine().trim().toLowerCase();

					if (ext.isEmpty()) {
						System.out.println("Extension cannot be empty.");
						break;
					}

					System.out.println("Searching for files with extension \"" + ext + "\"...");
					searchByExtension(root, ext); // start at root like normal search
					break;
				case "11":
					System.out.println("Goodbye!");
					return;
				default:
					System.out.println("Invalid option.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}

	}

	public static void searchTree(TreeNode node, String target) {
		// Check current node
		if (node.getName().equalsIgnoreCase(target)) {
			System.out.println("Found: " + node.getPath());
		}

		// If node is a folder, recursively search children
		if (node.isFolder()) {
			for (TreeNode child : node.getChildren()) {
				searchTree(child, target);
			}
		}
	}

	// Print entire tree from root, pre-order - print folders before children
	public static void printAllTree(TreeNode node, int SpacesBefore) {

		// Print spaces for indentation
		for (int i = 0; i < SpacesBefore; i++) {
			System.out.print("  "); // printing 2 spaces over and over, to help us visualize the depth of the tree
		}

		// Print node type + name
		if (node.isFolder()) {
			System.out.println("[Folder] " + node.getName());
		} else {
			System.out.println("[File] " + node.getName());
		}

		// If it's a folder, print its children
		if (node.isFolder()) {
			for (TreeNode child : node.getChildren()) {
				printAllTree(child, SpacesBefore + 1);// recursion and increasing indent by 1
				// for when another folder has folders which contain files and so on
			}
		}
	}

	public static void listSingleChildFolders(TreeNode node) {

		if (node.isFolder()) {
			List<TreeNode> children = node.getChildren();

			// Folder has exactly one direct child
			if (children.size() == 1) {
				TreeNode onlyChild = children.get(0);
				System.out.println(node.getPath() + " (only child: " + onlyChild.getName() + ")");
				singleChildCount++;
			}

			// Recurse into all children
			for (TreeNode child : children) {
				listSingleChildFolders(child);
			}
		}
	}

	public static void searchByExtension(TreeNode node, String ext) {

		// Only check files
		if (!node.isFolder()) {
			String name = node.getName().toLowerCase();

			int dotIndex = name.lastIndexOf('.');
			if (dotIndex != -1) {
				String fileExt = name.substring(dotIndex);
				if (fileExt.equalsIgnoreCase(ext)) {
					System.out.println("Found: " + node.getPath());
				}
			}
		}

		// Recurse through children if folder
		if (node.isFolder()) {
			for (TreeNode child : node.getChildren()) {
				searchByExtension(child, ext);
			}
		}
	}
}