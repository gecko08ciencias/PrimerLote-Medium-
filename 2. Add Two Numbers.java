
//2. Add Two Numbers
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode inicio = new ListNode(0);
        ListNode actual = inicio;
        int acarreo = 0;

        while (l1 != null || l2 != null || acarreo > 0) {
            int suma = acarreo;

            if (l1 != null) {
                suma += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                suma += l2.val;
                l2 = l2.next;
            }

           if (suma >= 10) {
            suma = suma - 10;
            acarreo = 1;
            } else {
            acarreo = 0;
            }
             actual.next = new ListNode(suma);  
            actual = actual.next;    
        }

        return inicio.next;
    }
}
