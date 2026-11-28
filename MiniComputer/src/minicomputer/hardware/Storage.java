package minicomputer.hardware;
public class Storage
{
    private final String deviceName;
    private final int totalCapacity;
    private int usedCapacity;
    public Storage(String deviceName, int totalCapacity)
    {
        this.deviceName = deviceName;
        if (totalCapacity > 0)
            this.totalCapacity = totalCapacity;
        else
            this.totalCapacity = 128;
        this.usedCapacity = 0;
    }
    public String getDeviceName()
    {
        return this.deviceName;
    }
    public int getTotalCapacity()
    {
        return this.totalCapacity;
    }
    public int getUsedCapacity()
    {
        return this.usedCapacity;
    }
    public int getAvailableSpace()
    {
        return this.totalCapacity - this.usedCapacity;
    }
    public boolean storeData(int size)
    {
        if (size <= 0 || size > getAvailableSpace())
            return false;
        this.usedCapacity = this.usedCapacity + size;
        return true;
    }
    public boolean removeData(int size)
    {
        if (size <= 0 || size > this.usedCapacity)
            return false;
        this.usedCapacity = this.usedCapacity - size;
        return true;
    }
    public void displaySpecifications()
    {
        System.out.println("Storage:");
        System.out.println("  Device   : " + this.deviceName);
        System.out.println("  Total    : " + this.totalCapacity + " GB");
        System.out.println("  Used     : " + this.usedCapacity + " GB");
        System.out.println("  Available: " + getAvailableSpace() + " GB");
    }
}
