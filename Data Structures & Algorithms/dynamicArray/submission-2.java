class DynamicArray {

     Object[] dynArray = null;
    int occupiedCount = 0;
    int capacityCurr = 0;

    public DynamicArray(int capacity) {
        dynArray = new Object[capacity];
        capacityCurr = capacity;
    }

        public Object get(int i) {
            return dynArray[i];
        }

        public void set(int i, int n) {
            dynArray[i] = n;
        }

        public void pushback(int n) {
            if(occupiedCount >= getCapacity() ) {
                resize();
            }
            dynArray[occupiedCount++] = n;
        }

        public Object popback() {
            Object obj = dynArray[--occupiedCount];
            return obj;
        }

        private void resize() {
            int currLength = getCapacity();
            Object[] newDynArray = new Object[currLength*2];
            IntStream.range(0, dynArray.length).forEach(i -> newDynArray[i] = dynArray[i]);
            dynArray = newDynArray;
            capacityCurr = newDynArray.length;
        }

        public int getSize() {
            return occupiedCount;
        } // Array occupied upto this index

        public int getCapacity() {
            return capacityCurr;
        } // total capacity
   
}
