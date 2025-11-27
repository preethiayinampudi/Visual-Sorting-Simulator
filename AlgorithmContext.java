public interface AlgorithmContext {
    void swap(int i, int j);
    void compare(int i, int j);
    void setArray(int[] newArr);
    int[] getArray();
    void finished();
}
