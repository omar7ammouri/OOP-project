package minicomputer.hardware;
public class RAM
{
    private final int totalCapacity;
    private int usedMemory;
    public RAM(int totalCapacity)
    {
        if (totalCapacity > 0)
            this.totalCapacity = totalCapacity;
        else
            this.totalCapacity = 1024;
        this.usedMemory = 0;
    }
    public int getTotalCapacity()
    {
        return this.totalCapacity;
    }
    public int getUsedMemory()
    {
        return this.usedMemory;
    }
    public int getAvailableMemory()
    {
        return this.totalCapacity - this.usedMemory;
    }
    public boolean allocate(int amount)
    {
        if (amount <= 0)
            return false;
        if (amount > getAvailableMemory())
            return false;
        this.usedMemory = this.usedMemory + amount;
        return true;
    }
    public boolean release(int amount)
    {
        if (amount <= 0)
            return false;
        if (amount > this.usedMemory)
            return false;
        this.usedMemory = this.usedMemory - amount;
        return true;
    }
    public void clear()
    {
        this.usedMemory = 0;
    }
    public void displayStatus()
    {
        System.out.println("RAM:");
        System.out.println("  Total    : " + this.totalCapacity + " MB");
        System.out.println("  Used     : " + this.usedMemory + " MB");
        System.out.println("  Available: " + getAvailableMemory() + " MB");
    }
}
