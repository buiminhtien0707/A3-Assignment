import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * This UniversityTest class provides different methods of checking the behaviour
 * of the University class and the objects that it uses. It maintains a
 * reference to a University object called 'stirling' and populates it via
 * the loadData method.
 *
 * If you run this class via a call to main, main will create
 * a University object and call the go method which produces some useful output that
 * you can analyse.
 *
 * Implement the unit test methods for
 *
 * (i) tree walk method
 * (ii) tree find method
 * (iii) list search
 * (iv) list sorting
 * (v) graph loop
 * (vi) check enrolment size
 *
 */
public class UniversityTest {
	University stirling = new University();

	public static void main(String[] args) {
		UniversityTest test = new UniversityTest();
		test.go();
	}

	@BeforeEach
	public void loadData() {
		stirling.clear();

		Professor[] prof_list = new Professor[]{ new Professor("Alek Sib", 159, "aleksib@stir.ac.uk", "CSM", 1.0),
				new Professor("Jill Lai", 369, "jl@stir.ac.uk", "CSM", 0.5),
				new Professor("Kevin Jack", 789, "kj@stir.ac.uk", "CSM", 1.0),
				new Professor("Guy F", 654, "gf@stir.ac.uk", "BES/CSM", 0.75),
				new Professor("Loius V", 643, "lv@stir.ac.uk", "CSM", 0.25),
				new Professor("Lett A", 580, "la@stir.ac.uk", "CSM", 0.5),
				new Professor("Stephanie A", 999, "sa@stir.ac.uk", "BES/CSM", 1.0),};

		Student[] list = new Student[]{ new Student("John J", 147, "jj@stir.ac.uk"),
			       					    new Student("Kate K", 565, "kk@stir.ac.uk"),
			       					    new Student("Loius L", 6542, "ll@stir.ac.uk"),
			       					    new Student("Zhang Z", 805, "zz@stir.ac.uk"),
			       					    new Student("Xing L", 100, "xl@stir.ac.uk"),
			       					    new Student("Alma A", 753, "aa@stir.ac.uk"),
			       					    new Student("Borba B", 888, "bb@stir.ac.uk"),
			       					    new Student("Zeus L", 001, "zl@stir.ac.uk"),
			       					    new Student("Laura Q", 075, "lq@stir.ac.uk"),
			       					    new Student("Pierre A", 130, "pa@stir.ac.uk"),
			       					    new Student("Jess Z", 010, "jz@stir.ac.uk"),
			       					    new Student("Hugh J", 101, "hj@stir.ac.uk"),
			       					    new Student("Paul P", 654, "pp@stir.ac.uk")}; // include here some MSc Students

		Module alg1 = new Module(147, "Algorithms 1");
		Module alg2 = new Module(199, "Algorithms 2");
		alg2.addPrerequisites(alg1);
		Module alg3 = new Module(201, "Algorithms 3");
		alg3.addPrerequisites(alg1);
		Module dst = new Module(250, "Data Structure");
		dst.addPrerequisites(alg1);
		dst.addPrerequisites(alg2);
		dst.addPrerequisites(alg3);
		Module ds = new Module(101, "Introduction to Data Science", new ArrayList<Module>(Arrays.asList(alg1)));
		Module ml = new Module(301, "Machine Learning");
		Module dl = new Module(401, "Deep Learning");
		dst.addPrerequisites(dl); //
		ds.addPrerequisites(alg1);
		ds.addPrerequisites(dst);
		ml.addPrerequisites(alg2);
		ml.addPrerequisites(alg3);
		ml.addPrerequisites(ds);
		dl.addPrerequisites(alg1);
		dl.addPrerequisites(ml);
		Module nlp = new Module(450, "Natural Language Processing");
		nlp.addPrerequisites(ml);
		nlp.addPrerequisites(dl);
		nlp.addPrerequisites(ds);
		Module cn = new Module(475, "Computer Networks", new ArrayList<Module>(Arrays.asList(alg1)));
		Module g = new Module(501, "Computer Graphics", new ArrayList<Module>(Arrays.asList(alg2)));

		Cohort a1 = new Cohort(dl,
				new BinaryTree(new Student[]{list[0], list[1], list[2], list[5]}), prof_list[0]);
		stirling.addClass(a1);

		Cohort a2 = new Cohort(ml,
				new BinaryTree(new Student[]{list[3], list[4], list[6]}), prof_list[1]);
		stirling.addClass(a2);

		Cohort a3 = new Cohort(alg3,
				new BinaryTree(new Student[]{list[6], list[10], list[11], list[10]}), prof_list[2]);
		stirling.addClass(a3);

		Cohort a4 = new Cohort(ds,
				new BinaryTree(new Student[]{list[5], list[4], list[0], list[11], list[10]}), prof_list[3]);
		stirling.addClass(a4);

		Cohort a5 = new Cohort(dst,
				new BinaryTree(new Student[]{list[0], list[1], list[6], list[7], list[8]}), prof_list[4]);
		stirling.addClass(a5);

		Cohort a6 = new Cohort(alg2,
				new BinaryTree(new Student[]{list[2], list[5], list[6], list[9]}), prof_list[5]);
		stirling.addClass(a6);

		Cohort a7 = new Cohort(alg1,
				new BinaryTree(new Student[]{list[7], list[8], list[9], list[10], list[11]}), prof_list[6]);
		stirling.addClass(a7);

	}

	/**
	 * Print the contents of the ArrayList 'list' to standard output.
	 * @param list The list to print
	 */
	public void printArrayList(ArrayList<Cohort> list) {
		for (Cohort v:list) {
			System.out.println(v.toString());
		}
	}

	/**
	 * 'go' produces a useful set of output that allows you to see the
	 * initial state of the modules arraylist, the results of doing the
	 * tree walk, an attempt at finding an object in the tree and
	 * the results of doing a sort and a search. Initially,
	 * only the state of the modules list will be correct. As you add
	 * further functionality, you should see the correct output being
	 * printed via this method. You do not need to modify it but you may
	 * want to add your own checks to confirm your code is working as intended.
	 */
	public void go() {
		loadData();
		System.out.println("--Module List--");
		stirling.describeModuleList();
		System.out.println();

		System.out.println("\n--Tree Walk--\n" + stirling.walkTree(5, "inOrder"));
		System.out.println("\n--Tree Walk--\n" + stirling.walkTree(5, "custom"));

		System.out.println("\n--Find--");
		Student mf = stirling.find(0, "John J"); // should be found
		if (mf != null)
			System.out.println("Found: " + mf);
		else
			System.out.println("Could not find John J");

		Student aw = stirling.find(1, "Jack J"); // should not be found
		if (aw != null)
			System.out.println("Found: " + aw);
		else
			System.out.println("Could not find Jack J");

    	System.out.println("\n--Searching module name--");
    	// Reload the data, otherwise it will still be sorted...
    	loadData();
    	Module s = stirling.searchForModule("Natural Language Processing");
		if (s != null)
			System.out.println("Found module: " + s);
		else
			System.out.println("Could not find module");
    	Module sw = stirling.searchForModule("Introduction to Data Science");
		if (sw != null)
			System.out.println("Found module: " + sw);
		else
			System.out.println("Could not find module");

    	System.out.println("\n--Sort ascending name--");
    	ArrayList<Cohort> sorted;
    	// Reload the data, otherwise it will still be sorted...
    	loadData();
    	sorted = stirling.sortMethod(true, "name");
    	printArrayList(sorted);

		System.out.println("\n--Sort descending code--");
    	// Reload the data, otherwise it will still be sorted...
		loadData();
    	sorted = stirling.sortMethod(false, "code");
    	printArrayList(sorted);

	}

	/**
	 * A test for the tree walk
	 */
	@Test
	public void walkTest() {
    	// TODO
        // Test in-order walk
        String inOrder = stirling.walkTree(5, "inOrder");
        assertNotNull(inOrder);
        assertTrue(inOrder.contains("Alma A"));
        assertTrue(inOrder.contains("Borba B"));
        assertTrue(inOrder.contains("Loius L"));
        assertTrue(inOrder.contains("Pierre A"));

        // Test custom walk (level-order)
        String custom = stirling.walkTree(5, "custom");
        assertNotNull(custom);
        assertTrue(custom.contains("Alma A"));

        // Verify that walks produce different orderings
        assertNotEquals(inOrder, custom);

        // Edge case: Test with empty tree
        BinaryTree emptyTree = new BinaryTree();
        assertEquals("Empty Tree!", emptyTree.walkTree("inOrder"));
	}


	/**
	 * A test for the graph loop
	 */
	@Test
	public void loopSearchTest() {
    	// TODO
        // The current graph should have cycles (dst -> dl and dl -> ml -> ds -> dst)
        boolean hasCycle = stirling.checkForCycles();
        assertTrue(hasCycle, "Graph should contain cycles");

        // Test graph without cycles
        University noCycleUni = new University();
        Professor p = new Professor("Test Prof", 100, "test@stir.ac.uk", "CSM", 1.0);

        Module m1 = new Module(1, "Module 1");
        Module m2 = new Module(2, "Module 2");
        m2.addPrerequisites(m1);
        Module m3 = new Module(3, "Module 3");
        m3.addPrerequisites(m2);

        noCycleUni.addClass(new Cohort(m1, new BinaryTree(), p));
        noCycleUni.addClass(new Cohort(m2, new BinaryTree(), p));
        noCycleUni.addClass(new Cohort(m3, new BinaryTree(), p));

        assertFalse(noCycleUni.checkForCycles(), "Graph should not contain cycles");
	}

	/**
	 * A test for the tree find method
	 */
	@Test
	public void findTest() {
        // Test finding existing students
        Student found = stirling.find(0, "John J");
        assertNotNull(found, "Should find John J");
        assertEquals("John J", found.getFullName());

        Student found2 = stirling.find(0, "Kate K");
        assertNotNull(found2, "Should find Kate K");
        assertEquals("Kate K", found2.getFullName());

        // Test student that doesn't exist
        Student notFound = stirling.find(0, "Nonexistent Student");
        assertNull(notFound, "Should not find nonexistent student");

        // Edge case: Test with empty tree
        Cohort emptyCohort = new Cohort(new Module(999, "Empty"), new BinaryTree(),
                new Professor("Test", 1, "test@test.com", "CSM", 1.0));
        assertNull(emptyCohort.find("Anyone"), "Empty tree should return null");
	}

	/**
	 * A test for the tree find method, demonstrating a bug!
	 */
	@Test
	public void findTestBugDemo() {
		stirling.getCohort().get(0).getBtree().printTree(); // Shows that Loius L is in the tree
		assertNotNull(stirling.getCohort().get(0).getBtree().find("Loius L")); // not found!
	}

	/**
	 * A test for the search method
	 */
	@Test
	public void searchTest() {
    	// TODO
        // Test finding existing modules
        Module found = stirling.searchForModule("Machine Learning");
        assertNotNull(found, "Should find Machine Learning");
        assertEquals("Machine Learning", found.getName());

        Module found2 = stirling.searchForModule("Deep Learning");
        assertNotNull(found2, "Should find Deep Learning");
        assertEquals("Deep Learning", found2.getName());

        // Test module that doesn't exist
        Module notFound = stirling.searchForModule("Nonexistent Module");
        assertNull(notFound, "Should not find nonexistent module");

        // Edge case: Empty search
        Module nullSearch = stirling.searchForModule("");
        assertNull(nullSearch, "Should not find empty string");
	}


	/**
	 * A test for the sorting method
	 */
	@Test
	public void sortingTest() {
		// TODO
        // Test ascending sort by name
        ArrayList<Cohort> sortedAscName = stirling.sortMethod(true, "name");
        assertTrue(isSortedByName(sortedAscName, true), "Should be sorted ascending by name");

        // Test descending sort by name
        loadData();
        ArrayList<Cohort> sortedDescName = stirling.sortMethod(false, "name");
        assertTrue(isSortedByName(sortedDescName, false), "Should be sorted descending by name");

        // Test ascending sort by code
        loadData();
        ArrayList<Cohort> sortedAscCode = stirling.sortMethod(true, "code");
        assertTrue(isSortedByCode(sortedAscCode, true), "Should be sorted ascending by code");

        // Test descending sort by code
        loadData();
        ArrayList<Cohort> sortedDescCode = stirling.sortMethod(false, "code");
        assertTrue(isSortedByCode(sortedDescCode, false), "Should be sorted descending by code");

        // Edge case: Single element list
        University singleUni = new University();
        Professor p = new Professor("Test", 1, "test@test.com", "CSM", 1.0);
        singleUni.addClass(new Cohort(new Module(1, "Single"), new BinaryTree(), p));
        ArrayList<Cohort> single = singleUni.sortMethod(true, "name");
        assertEquals(1, single.size());
    }

    /**
     * Helper method to check if list is sorted by name
     */
    private boolean isSortedByName(ArrayList<Cohort> list, boolean ascending) {
        for (int i = 0; i < list.size() - 1; i++) {
            String curr = list.get(i).getModule().getName();
            String next = list.get(i + 1).getModule().getName();
            int cmp = curr.compareTo(next);
            if (ascending && cmp > 0) return false;
            if (!ascending && cmp < 0) return false;
        }
        return true;
    }

    /**
     * Helper method to check if list is sorted by code
     */
    private boolean isSortedByCode(ArrayList<Cohort> list, boolean ascending) {
        for (int i = 0; i < list.size() - 1; i++) {
            int curr = list.get(i).getModule().getCode();
            int next = list.get(i + 1).getModule().getCode();
            if (ascending && curr > next) return false;
            if (!ascending && curr < next) return false;
        }
        return true;
	}

	/**
	 * A test for the sorting method
	 */
    @Test
    public void sortingSpeedTest() {
        // 1. USE LARGER SIZES so we get real numbers
        int[] sizes = { 2000, 4000, 8000, 16000, 32000 };

        System.out.println("\n=== QuickSort Performance Analysis ===");
        System.out.println("Size\tAvg Time (ms)");

        for (int size : sizes) {
            // Setup data
            Student[] students = new Student[size];
            Random r = new Random(1);
            for (int i = 0; i < students.length; i++) students[i] = new Student(r);
            Professor prof = new Professor("Test", 1, "t@t.com", "CSM", 1.0);

            long totalTimeNs = 0;
            // 2. RUN FEWER TIMES (but with larger data)
            int runs = 5;

            for (int run = 0; run < runs; run++) {
                // Re-create the list freshly for every run so it's unsorted
                University temp = new University();
                for (int i = 0; i < size; i++) {
                    Module m = new Module(i, "Module" + i);
                    BinaryTree bt = new BinaryTree();
                    bt.addNode(students[i]);
                    temp.addClass(new Cohort(m, bt, prof));
                }

                long start = System.nanoTime();
                temp.sortMethod(true, "name");
                long end = System.nanoTime();

                totalTimeNs += (end - start);
            }

            // 3. USE DOUBLE FOR PRECISION (Fixes the "0" issue)
            double avgTimeMs = (totalTimeNs / (double) runs) / 1_000_000.0;

            // Print with 3 decimal places
            System.out.printf("%d\t%.3f ms%n", size, avgTimeMs);
        }
    }

	/**
	 * A test for the module enrolment
	 */
	@Test
	public void checkModuleEnrolment() {
    	// TODO
        // Create test student and module
        Student student = new Student("Test Student", 12345, "test@stir.ac.uk");
        Module module1 = new Module(100, "Test Module 1");
        Module module2 = new Module(200, "Test Module 2");
        Module module3 = new Module(300, "Test Module 3");
        Module module4 = new Module(400, "Test Module 4");
        Module module5 = new Module(500, "Test Module 5");
        Module module6 = new Module(600, "Test Module 6");

        // Test adding modules
        assertTrue(student.addModule(module1), "Should add first module");
        assertTrue(student.addModule(module2), "Should add second module");
        assertTrue(student.addModule(module3), "Should add third module");
        assertTrue(student.addModule(module4), "Should add fourth module");
        assertTrue(student.addModule(module5), "Should add fifth module");

        // Edge case: Test max enrollment limit (5 modules)
        assertFalse(student.addModule(module6), "Should not add sixth module (max is 5)");

        // Edge case: Test duplicate enrollment
        assertFalse(student.addModule(module1), "Should not add duplicate module");

        // Test removal
        assertTrue(student.removeModule(module1), "Should remove existing module");
        assertFalse(student.removeModule(module1), "Should not remove already removed module");

        // After removal, should be able to add another module
        assertTrue(student.addModule(module6), "Should add module after removal");
	}
}
