package com.github.tb25;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        WordFreq happyWord = new WordFreq("happy",400);
        WordFreq satisfiedWord = new WordFreq("satisfied",100);
        WordFreq neutralWord = new WordFreq("neutral",300);
        WordFreq buyAgainWord = new WordFreq("would buy again",200);
        WordFreq terribleWord = new WordFreq("terrible",160);
        WordFreq inconvenientWord = new WordFreq("inconvenient",900);
        WordFreq difficultUseWord = new WordFreq("difficult to use",100);
        WordFreq easyUseWord = new WordFreq("easy to use",140);
        WordFreq recommendFriendWord = new WordFreq("would recommend to friends",800);
        WordFreq visitStoreWord = new WordFreq("visit the store",700);

        WordFreq[] wordFreqs = {happyWord, satisfiedWord, neutralWord, buyAgainWord, terribleWord,
        inconvenientWord, difficultUseWord, easyUseWord, recommendFriendWord, visitStoreWord};


    }
}

class WordFreq {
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