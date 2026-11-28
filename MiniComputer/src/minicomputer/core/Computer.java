package minicomputer.core;
import minicomputer.hardware.CPU;
import minicomputer.hardware.RAM;
import minicomputer.hardware.Storage;
public class Computer
{
    private final String name;
    private final CPU cpu;
    private final RAM ram;
    private final Storage storage;
    private boolean poweredOn;
    public Computer(String name, CPU cpu, RAM ram, Storage storage)
    {
        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.poweredOn = false;
    }
    public Computer(String name, String cpuModel, int cores, double clockSpeed, int ramSize, String deviceName, int storageSize)
    {
        this.name = name;
        this.cpu = new CPU(cpuModel, cores, clockSpeed);
        this.ram = new RAM(ramSize);
        this.storage = new Storage(deviceName, storageSize);
        this.poweredOn = false;
    }
    public boolean powerOn()
    {
        if (this.poweredOn)
            return false;
        this.poweredOn = true;
        this.cpu.resetRegisters();
        return true;
    }
    public boolean shutDown()
    {
        if (!this.poweredOn)
            return false;
        this.ram.clear();
        this.cpu.resetRegisters();
        this.poweredOn = false;
        return true;
    }
    public boolean isPoweredOn()
    {
        return this.poweredOn;
    }
    public String getPowerStatus()
    {
        if (this.poweredOn)
            return "ON";
        else
            return "OFF";
    }
    public boolean allocateMemory(int amount)
    {
        if (!this.poweredOn)
            return false;
        return this.ram.allocate(amount);
    }
    public boolean releaseMemory(int amount)
    {
        if (!this.poweredOn)
            return false;
        return this.ram.release(amount);
    }
    public boolean storeData(int size)
    {
        if (!this.poweredOn)
            return false;
        return this.storage.storeData(size);
    }
    public boolean removeData(int size)
    {
        if (!this.poweredOn)
            return false;
        return this.storage.removeData(size);
    }
    public String getName()
    {
        return this.name;
    }
    public CPU getCpu()
    {
        return this.cpu;
    }
    public RAM getRam()
    {
        return this.ram;
    }
    public Storage getStorage()
    {
        return this.storage;
    }
    public void displayPowerStatus()
    {
        System.out.println("Computer '" + this.name + "' is " + getPowerStatus() + ".");
    }
    public void displaySpecifications()
    {
        System.out.println(this.name);
        System.out.println("Power: " + getPowerStatus());
        this.cpu.displaySpecifications();
        this.ram.displayStatus();
        this.storage.displaySpecifications();
    }
}
