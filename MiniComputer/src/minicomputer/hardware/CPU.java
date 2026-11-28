package minicomputer.hardware;
public class CPU
{
    private final String model;
    private final int cores;
    private final double clockSpeed;
    private int accumulator;
    private int programCounter;
    public CPU(String model, int cores, double clockSpeed)
    {
        this.model = model;
        if (cores > 0)
            this.cores = cores;
        else
            this.cores = 1;
        if (clockSpeed > 0)
            this.clockSpeed = clockSpeed;
        else
            this.clockSpeed = 1.0;
        this.accumulator = 0;
        this.programCounter = 0;
    }
    public String getModel()
    {
        return this.model;
    }
    public int getCores()
    {
        return this.cores;
    }
    public double getClockSpeed()
    {
        return this.clockSpeed;
    }
    public int getAccumulator()
    {
        return this.accumulator;
    }
    public int getProgramCounter()
    {
        return this.programCounter;
    }
    public void setAccumulator(int accumulator)
    {
        this.accumulator = accumulator;
    }
    public boolean setProgramCounter(int programCounter)
    {
        if (programCounter < 0)
            return false;
        this.programCounter = programCounter;
        return true;
    }
    public void incrementProgramCounter()
    {
        this.programCounter = this.programCounter + 1;
    }
    public void resetRegisters()
    {
        this.accumulator = 0;
        this.programCounter = 0;
    }
    public void displaySpecifications()
    {
        System.out.println("CPU:");
        System.out.println("  Model           : " + this.model);
        System.out.println("  Cores           : " + this.cores);
        System.out.println("  Clock speed     : " + this.clockSpeed + " GHz");
        System.out.println("  Accumulator(ACC): " + this.accumulator);
        System.out.println("  Program Counter : " + this.programCounter);
    }
}
