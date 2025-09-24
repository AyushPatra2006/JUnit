import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class MyFirstJUnit {

    @Test
    public void testSizeOfList() {
        MyList<Boolean> list = new MyList<>();

//        if(list.size() != 0) {
  //          System.out.println("Newly created list is not empty.");
    //        return false;
      //  }
    	assertTrue(list.size()==0, "Newly created list is not empty.");
        list.add(true);
        list.add(false);
        list.add(true);
        list.add(false);
//        if(list.size() != 4) {
  //          System.out.println("List size is not 4 after calling add 4 times");
    //        return false;
      //  }
	assertTrue(list.size()==4, "List size is not 4 after calling add 4 times");

        list.clear();
//        if(list.size() != 0) {
  //          System.out.println("List size is not 0 after clearing");
    //        return false;
      //  }
	assertEquals(0,list.size(),"List size is not 0 after clearing");
       // return true;
    }
    @Test
    public void testInserting100Numbers() {
        MyList<Integer> list = new MyList<>();
        final int ITERATIONS = 100;
        for(int i=0;i<ITERATIONS;i++)
            list.add(i+1);
        for(int i=0;i<ITERATIONS-1;i++) 
	    assertTrue(list.get(i) <= list.get(i+1),
	"Found non-ascending elements: "+list.get(i)+
           	 ", "+list.get(i+1)+" at indexes "+i+", and "+(i+1));
               // System.out.println(message))
           // if(list.get(i) >= list.get(i+1)) {
             //   String message = "Found non-ascending elements: "+list.get(i)+
               //     ", "+list.get(i+1)+" at indexes "+i+", and "+(i+1);
               // System.out.println(message);
               // return false;
         //   }
	
       // return true;
    }
    @Test
    public void testRemovingFromEnds() {
        MyList<String> list = new MyList<>();
        list.add("apple");
        list.add("banana");
        list.add("cherry");
        list.add("durian");
        
        String threeWas = list.remove(list.size()-1);
        String twoIs = list.get(list.size()-1);
	assertTrue(threeWas.equals("durian") && twoIs.equals("cherry"),"Problem removing " + threeWas + " from the end" +
                "of the list, so that "+twoIs+" is the new final element.");
//        if(!threeWas.equals("durian") || !twoIs.equals("cherry")) {
  //          String message = "Problem removing " + threeWas + " from the end" +
    //            "of the list, so that "+twoIs+" is the new final element.";
      //      System.out.println(message);
        //    return false;
       // }

        String zeroWas = list.remove(0);
        String zeroIs = list.get(0);
        assertTrue(zeroWas.equals("apple") && zeroIs.equals("banana"),"Problem removing " + zeroWas + " from start" +
                "of the list, so that "+zeroIs+" is the new first element.");
//	if(!zeroWas.equals("apple") || !zeroIs.equals("banana")) {
  //          String message = "Problem removing " + zeroWas + " from start" +
    //            "of the list, so that "+zeroIs+" is the new first element.";
      //      System.out.println(message);
        //    return false;
       // }

       // return true;
    }
    @Test
    public void testCapacityExpansionPrecondition() {
        MyList<Integer> list = new MyList<>();

        for (int i = 0; i < 20; i++) {
            list.add(i);
        }
	assertEquals(20,list.size(),"Expected size 20 after adding 20 elements, but got " + list.size() + " - Failed");
//        if (list.size() != 20) {
  //          System.out.println("Expected size 20 after adding 20 elements, but got " + list.size() + " - Failed");
    //        return false; // simulate test abort
      //  }

        list.add(21);
	assertEquals(21,list.size(),"FAILED: Capacity expansion did not work. Size is " + list.size()+ " - Failed");
//        if (list.size() != 21) {
  //          System.out.println("FAILED: Capacity expansion did not work. Size is " + list.size()+ " - Failed");
    //        return false;
      //  }
       // System.out.println("testCapacityExpansionPrecondition passed");
       // return true;
    }
}
