package ch.heigvd.service;

/**
 * Class for array of int that loops on itself when reaching for out of bound indexes.
 */
public class IntRingArray{

    int capacity; // Length of array
    int[] data; // Array of int

    public IntRingArray(int capacity) { // Constructor with known capacity
        this.capacity = capacity;
        data = new int[capacity];
    }

    public int getCapacity() { // Returns array capacity
        return capacity;
    }

    public int getData(int index) { // Returns int value at given index of array
        return getValue(index);
    }

    public void setData(int index, int value) { // Sets int value at given index of array
        setValue(index, value);
    }

    private int getValue(int index) { // Getter for int value at given index of array
        return data[cycleIndex(index)];
    }

    private void setValue(int index, int value) { // Setter for int value at given index of array
        data[cycleIndex(index)] = value;
    }

    private int cycleIndex(int index){ // Returns equivalent inbound int value of a given int that is out of bounds for the array
        return index % capacity;
    }
}
