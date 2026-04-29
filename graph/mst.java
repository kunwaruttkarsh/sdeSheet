package sdeSheet.graph;

public class mst {
    
}
//a spanning tree is a tree which has n nodes and n-1 edges in which every nodes is reachable from each other
// minmum spanning tree is spanning tree with minimu sum od edge weigths
//prim algo
// in prim
// 1. vis[] , edges[][], priorityq <tuple(weight, node, parent)>, sum
// vis is marked after popping out of queue
//if not visited add edge to edges add sum += weight
//kruskals based on disjoint set