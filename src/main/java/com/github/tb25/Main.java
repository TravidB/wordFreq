package com.github.tb25;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        WordFreq happyWord = new WordFreq("happy", 400);
        WordFreq satisfiedWord = new WordFreq("satisfied", 100);
        WordFreq neutralWord = new WordFreq("neutral", 300);
        WordFreq buyAgainWord = new WordFreq("would buy again", 200);
        WordFreq terribleWord = new WordFreq("terrible", 160);
        WordFreq inconvenientWord = new WordFreq("inconvenient", 900);
        WordFreq difficultUseWord = new WordFreq("difficult to use", 100);
        WordFreq easyUseWord = new WordFreq("easy to use", 140);
        WordFreq recommendFriendWord = new WordFreq("would recommend to friends", 800);
        WordFreq visitStoreWord = new WordFreq("visit the store", 700);

        WordFreq[] wordFreqs = {happyWord, satisfiedWord, neutralWord, buyAgainWord, terribleWord,
        inconvenientWord, difficultUseWord, easyUseWord, recommendFriendWord, visitStoreWord};

        buildMaxHeap(wordFreqs);

        System.out.println("Max-Heap (by frequency):");
        for (WordFreq wf : wordFreqs) {
            System.out.println(wf);
        }
    }

    public static void buildMaxHeap(WordFreq[] arr){
        int n =  arr.length;

        for(int i = n/2 - 1; i >= 0; i--){
            maxHeapify(arr, n, i);
        }
    }

    public static void maxHeapify(WordFreq[] arr, int n, int i){
        int largest = i;
        int l = 2*i+1;
        int r = 2*i+2;

        if(l < n && arr[l].frequency  > arr[largest].frequency){
            largest = l;
        }
        if(r < n && arr[r].frequency  > arr[largest].frequency){
            largest = r;
        }
        if(largest != i){
            WordFreq temp = arr[largest];
            arr[i] = arr[largest];
            arr[largest] = temp;

            maxHeapify(arr, n, largest);
        }
    }

    static class WordFreq {
        String word;
        int frequency;

        public WordFreq(String word, int frequency) {
            this.word = word;
            this.frequency = frequency ;
        }

        public String toString(){
            return word +  " (" + frequency + ")";
        }
    }

}