//© A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date -
//Class - 
//Lab  -

import static java.lang.System.*;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class SinglyLinkedList
{
   private ListNode front;
   private ListNode back;
   private int size;

	public SinglyLinkedList()	{
		front = null;
		back = null;
	}

   //MODIFIER METHODS - methods that can change the list
	public void add(Comparable insertItem) {

	}

	public void addFirst( Comparable insertItem)	{

	}

	public void addLast(Comparable insertItem ) {

	}

   // Should throw an IndexOutOfBoundsException with a message that  
   // shows the offending index as well as the size of the list.
	public Comparable remove(int index) {
      // if (???)
      //    throw new ???


		return null;
	}

	public boolean remove(Comparable o) {


		return false;
	}

   // Should throw a NoSuchElementException is the list doesn't exist.
	public Comparable removeFirst( ) {
      Comparable temp = front.getValue();

		return temp;
	}

   // Should throw a NoSuchElementException is the list doesn't exist.
	public Comparable removeLast( ) {

		return null;
	}

   // Should throw an IndexOutOfBoundsException with a message that  
   // shows the offending index as well as the size of the list.
	public Comparable set(int index, Comparable element)
	{

		return null;
	}

	public void clear() {

	}


   //ACCESSOR METHODS - methods that do not change the list
   public boolean isEmpty() {
      return front==null;
   }

	public boolean equals(Object someList) {

		return false;
	}

	public boolean contains(Comparable searchValue) {

		return false;
	}

   // Should throw an IndexOutOfBoundsException with a message that  
   // shows the offending index as well as the size of the list.
  	public Comparable get(int index) {

		return null;
	}

   // Should throw a NoSuchElementException is the list doesn't exist.
	public Comparable getFirst() {

		return null;
	}

   // Should throw a NoSuchElementException is the list doesn't exist.
	public Comparable getLast() {

		return null;
	}

	public int size() {
		return 0;
	}

	public String toString() {
		String output = "";

		return output;
	}
   
   //ITERATOR METHOD AND CLASS
   
   /* The state of the iterator after three calls to the next() method:
   
                      +----+---+    +----+---+    +----+---+    +----+---+    +----+---+    +-----+------+
           front -->  | 5  | *-|--> | 6  | *-|--> | 7  | *-|--> | 8  | *-|--> | 9  | *-|--> | 10  | null | 
                      +----+---+    +----+---+    +----+---+    +----+---+    +----+---+    +-----+------+
                                         ^             ^             ^
                                         |             |             |
                                     beforeLast   lastReturned   nextNode
    */
   public Iterator<Comparable> iterator() {
      return null;
   }

   private class Itr implements Iterator<Comparable> {
      private ListNode nextNode = front;    // the node whose value next() will return
      private ListNode lastReturned = null; // the node most recently returned by next()
      private ListNode beforeLast = null;   // the node just before lastReturned
   
      public boolean hasNext() {
         return false;
      }
   
      public Comparable next() {
          return null;
      }
   
      // Removes the value most recently returned by next()
      public void remove() {
      
      }
   
      // Replaces the value most recently returned by next()
      public void set(Comparable element) {

      }
   }

}
