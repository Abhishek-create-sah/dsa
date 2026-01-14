class Solution {
  public Node flatten(Node head){
    if(head == null) return head ;

    Node cur = head ;
    while(cur != null){
      //humlog check karenge kii iska child hai ki nhi 
      if(cur.child != null){ // agar koi val hai toh
        Node temp = cur.next ; // ye store kar rahe hai nhi toh loss ho jayaga qki humlog ko cur ke next mai uska child rakhna hai 
        cur.next = flatten(cur.child) ;
        
        //aab humlog ko doubly relation bana hai , jo cur aya hai uske prev mai phele wala cur rakhna hai
        cur.next.prev = cur ;
        //or cur ke child ko null kar dena hai 
        cur.child = null ;

        //aab humlog ko jo new cur aaya hai uska tail ko cur ke matlab temp se connect karna hai

        while(cur.next != null){
          cur = cur.next ;
        }

        if(temp != null){ // aisa bhi ho sakta hai ki temp mai null ho qki tail ka bhi child tha
          cur.next = temp ;
          temp.prev = cur ;
        } // iska else mai kuch nhi agar temp == null hai toh
      }
      //if there is no child 
      cur = cur.next ;
    }
    return head ; //after every iteration return head 
  }
}