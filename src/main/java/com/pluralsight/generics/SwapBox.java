package com.pluralsight.generics;

public class SwapBox<T> {
   private T leftItem;
   private T rightItem;

    public SwapBox(T leftItem, T rightItem) {
        this.leftItem = leftItem;
        this.rightItem = rightItem;
    }

    public T getLeftItem() {
        return leftItem;
    }

    public void setLeftItem(T leftItem) {
        this.leftItem = leftItem;
    }

    public T getRightItem() {
        return rightItem;
    }

    public void setRightItem(T rightItem) {
        this.rightItem = rightItem;
    }

    public void swap() {
        T temporaryleft = this.leftItem;
        leftItem = rightItem;
        rightItem = temporaryleft;
    }

    public String describe() {
        return String.format("Left: %s Right: %s", this.leftItem, this.rightItem);
    }
}
