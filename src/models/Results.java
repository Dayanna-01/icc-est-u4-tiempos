package models;

public class Results {
    private int sampleSize;
    private String funtionName;
    private double timeResult;
    
    public Results(int sampleSize, String funtionName, double timeResult) {
        this.sampleSize = sampleSize;
        this.funtionName = funtionName;
        this.timeResult = timeResult;
    }

    public int getSampleSize() {
        return sampleSize;
    }

    public String getFuntionName() {
        return funtionName;
    }

    public double getTimeResult() {
        return timeResult;
    }

    @Override
    public String toString() {
        return "La funcion " + funtionName + " ejecutada " + sampleSize +
               " veces tardo un tiempo de " + timeResult + " segundos.";
    }
}
