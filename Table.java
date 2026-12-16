class Table {
    private int capacity;
    private boolean isTaken;
    @Override
    public String toString() {
        String s =  "стол рассчитан на " + capacity + " ";
        if (capacity % 10 >= 1 && capacity % 10 <= 4 && !(capacity % 100 >= 11 && capacity % 100 <= 14))
            s = s + "человека";
        else
            s = s + "человек";
        s = s + ", стол ";
        if (isTaken)
            s = s + "занят";
        else
            s = s + "свободен";
        return s;
    }
    public Table(int capacity) {
        if (capacity < 1)
            this.capacity = 1;
        else
            this.capacity = capacity;
        this.isTaken = false;
    }
    public int getTableCapacity() {
        return capacity;
    }
    public boolean getTableStatus() {
        return isTaken;
    }
    public void setTableStatus(boolean isTaken) {
        this.isTaken = isTaken;
    }
}
