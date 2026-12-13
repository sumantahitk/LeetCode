/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
 ListNode* mid(ListNode* head){
    if(!head || !head->next) return head;
    ListNode*fast=head,*prev=NULL,*slow=head;
    while(fast && fast->next){
        prev=slow;
        slow=slow->next;
        fast=fast->next->next;
    } 
    if(prev) prev->next=NULL;
    return slow;
 } 
 ListNode* merge(ListNode*l1 ,ListNode*l2){
    ListNode* dummy=new ListNode(0);
    ListNode* temp=dummy;
    while(l1 && l2){
        if(l1->val >l2->val){
            temp->next=l2;
            l2=l2->next;
        }
        else{
             temp->next=l1;
            l1=l1->next;
        }
        temp=temp->next;
    }
    if(l1) temp->next=l1;
    if(l2)temp->next=l2;
    // ListNode* temp1=dummy;
    // dummy=dummy->next;
    // temp1->next=NULL;
    // delete temp1;
    // ListNode* a=dummy;
   
    return dummy->next;
 }
    ListNode* sortList(ListNode* head) {
        if(!head || !head->next) return head;
      
       ListNode * midl=mid(head);
       ListNode* left=sortList(head);
       ListNode* right=sortList(midl);
        ListNode* ans=merge(left,right);
        return ans;
    }
};