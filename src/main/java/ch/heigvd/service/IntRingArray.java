package ch.heigvd.service;

public class IntRingArray{

    int capacity;
    int[] data;

    public IntRingArray(int capacity) {
        this.capacity = capacity;
        data = new int[capacity];
    }

    public int getCapacity() {
        return capacity;
    }

    public int getFirst() {
        return getValue(0);
    }

    public int getData(int index) {
        return getValue(index);
    }

    public void setData(int index, int value) {
        setValue(index, value);
    }

    private int getValue(int index) {
        return data[cycleIndex(index)];
    }

    private void setValue(int index, int value) {
        data[cycleIndex(index)] = value;
    }

    private int cycleIndex(int index){
        return index % capacity;
    }
}
