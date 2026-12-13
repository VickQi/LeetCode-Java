package tech.qihaizhi.leetcode.linkedlist.copyrandom;

import tech.qihaizhi.leetcode.common.Node;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }
        Map<Node,Node> copiedNodes = new HashMap<>();
        Node current = head;
        while(current!=null){
            copiedNodes.put(current, new Node(current.val));
            current = current.next;
        }
        current = head;
        while(current!=null){
            Node copied = copiedNodes.get(current);
            copied.next = copiedNodes.get(current.next);
            copied.random = copiedNodes.get(current.random);
            current = current.next;
        }
        return copiedNodes.get(head);
    }
}
