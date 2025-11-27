public interface RunnableAlgorithm {
    void setContext(AlgorithmContext ctx, int defaultDelay);
    void run(int[] arr) throws Exception;
    String getName();
}
