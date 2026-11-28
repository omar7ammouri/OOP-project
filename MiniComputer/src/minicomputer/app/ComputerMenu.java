//Omar Ibrahim Hammouri 241005
//Abd Alrahman Ahmad Taradeh 241199
//Ameer Samer Azzeh 241048

package minicomputer.app;
import java.util.Scanner;
import minicomputer.core.Computer;
import minicomputer.hardware.CPU;
import minicomputer.hardware.RAM;
import minicomputer.hardware.Storage;
public class ComputerMenu
{
    private final Scanner input;
    private Computer computer;
    public ComputerMenu()
    {
        input = new Scanner(System.in);
    }
    public void start()
    {
        System.out.println("MiniComputer Simulator Phase 1");
        computer = createComputer();
        boolean running = true;
        while (running) 
        {
            printMenu();
            int choice = readInt("Choose an option: ");
            System.out.println();
            switch (choice) 
            {
                case 1 -> powerOn();
                case 2 -> shutDown();
                case 3 -> computer.displaySpecifications();
                case 4 -> computer.displayPowerStatus();
                case 5 -> computer.getRam().displayStatus();
                case 6 -> allocateRam();
                case 7 -> releaseRam();
                case 8 -> computer.getStorage().displaySpecifications();
                case 9 -> storeData();
                case 10 -> removeData();
                case 11 -> computer.getCpu().displaySpecifications();
                case 12 -> resetCpu();
                case 13 -> computer = createComputer();
                case 0 -> running = false;
                default -> System.out.println("Invalid option, try again.");
            }
            System.out.println();
        }
        System.out.println("Goodbye!");
    }
    private void printMenu() 
    {
        System.out.println("MENU");
        System.out.println("Computer: " + computer.getName() + " [" + computer.getPowerStatus() + "]");
        System.out.println(" 1. Power ON");
        System.out.println(" 2. Shut DOWN");
        System.out.println(" 3. Show computer specifications");
        System.out.println(" 4. Show power status");
        System.out.println(" 5. Show RAM status");
        System.out.println(" 6. Allocate RAM");
        System.out.println(" 7. Release RAM");
        System.out.println(" 8. Show storage status");
        System.out.println(" 9. Store data on storage");
        System.out.println("10. Remove data from storage");
        System.out.println("11. Show CPU information");
        System.out.println("12. Reset CPU registers");
        System.out.println("13. Create a new computer");
        System.out.println(" 0. Exit");
    }
    private Computer createComputer()
    {
        System.out.println("\n1. Use default configuration");
        System.out.println("2. Enter custom configuration");
        int choice = readInt("Choose: ");
        if (choice != 2) 
        {
            Computer c = new Computer("PPU PC",new CPU("Intel Core i5-10th generation", 4, 3.2),new RAM(8192),new Storage("Western Digital", 512));
            System.out.println("Default computer created: " + c.getName());
            return c;
        }
        String name = readText("Computer name: ");
        String cpuModel = readText("CPU model: ");
        int cores = readPositiveInt("Number of cores: ");
        double speed = readPositiveDouble("Clock speed (GHz): ");
        int ramSize = readPositiveInt("RAM capacity (MB): ");
        String devName = readText("Storage device name: ");
        int storageSize = readPositiveInt("Storage capacity (GB): ");
        CPU cpu = new CPU(cpuModel, cores, speed);
        RAM ram = new RAM(ramSize);
        Storage storage = new Storage(devName, storageSize);
        Computer c = new Computer(name, cpu, ram, storage);
        System.out.println("Computer '" + name + "' created successfully.");
        return c;
    }
    private String readText(String message)
    {
        System.out.print(message);
        String text = input.nextLine();
        while (text.length() == 0)
        {
            System.out.println("  Input cannot be empty. Try again");
            System.out.print(message);
            text = input.nextLine();
        }
        return text;
    }
    private int readInt(String message)
    {
        System.out.print(message);
        int value = input.nextInt();
        input.nextLine();
        return value;
    }
    private int readPositiveInt(String message)
    {
        int value = readInt(message);
        while (value <= 0)
        {
            System.out.println("Invalid value: must be greater than 0. Please try again.\n");
            value = readInt(message);
        }
        return value;
    }
    private double readPositiveDouble(String message)
    {
        System.out.print(message);
        double value = input.nextDouble();
        input.nextLine();
        while (value <= 0)
        {
            System.out.println("Invalid value: must be greater than 0. Please try again.\n");
            System.out.print(message);
            value = input.nextDouble();
            input.nextLine();
        }
        return value;
    }
    private void powerOn()
    {
        if (computer.powerOn())
        {
            System.out.println("Computer is now ON. CPU registers reset.");
        } else
        {
            System.out.println("Computer is already ON.");
        }
    }

    private void shutDown()
    {
        if (computer.shutDown())
        {
            System.out.println("Computer is now OFF. RAM cleared.");
        } else
        {
            System.out.println("Computer is already OFF.");
        }
    }

    private void allocateRam()
    {
        if (!computer.isPoweredOn())
        {
            System.out.println("Error: turn the computer ON first.");
            return;
        }
        int amount = readInt("Amount to allocate (MB): ");
        if (computer.allocateMemory(amount))
        {
            System.out.println("Allocated " + amount + " MB. Available: " + computer.getRam().getAvailableMemory() + " MB");
        }
        else
        {
            System.out.println("Error: cannot allocate " + amount + " MB. " + "Amount must be positive and <= available (" + computer.getRam().getAvailableMemory() + " MB).");
        }
    }
    private void releaseRam()
    {
        if (!computer.isPoweredOn())
        {
            System.out.println("Error: turn the computer ON first.");
            return;
        }
        int amount = readInt("Amount to release (MB): ");
        if (computer.releaseMemory(amount))
        {
            System.out.println("Released " + amount + " MB. Used: " + computer.getRam().getUsedMemory() + " MB");
        }
        else
        {
            System.out.println("Error: cannot release " + amount + " MB. " + "Amount must be positive and <= used (" + computer.getRam().getUsedMemory() + " MB).");
        }
    }
    private void storeData()
    {
        if (!computer.isPoweredOn())
        {
            System.out.println("Error: turn the computer ON first.");
            return;
        }
        int size = readInt("Data size to store (GB): ");
        if (computer.storeData(size))
        {
            System.out.println("Stored " + size + " GB. Available: " + computer.getStorage().getAvailableSpace() + " GB");
        }
        else
        {
            System.out.println("Error: cannot store " + size + " GB. " + "Size must be positive and <= available (" + computer.getStorage().getAvailableSpace() + " GB).");
        }
    }
    private void removeData()
    {
        if (!computer.isPoweredOn())
        {
            System.out.println("Error: turn the computer ON first.");
            return;
        }
        int size = readInt("Data size to remove (GB): ");
        if (computer.removeData(size))
        {
            System.out.println("Removed " + size + " GB. Available: " + computer.getStorage().getAvailableSpace() + " GB");
        }
        else
        {
            System.out.println("Error: cannot remove " + size + " GB. " + "Size must be positive and <= used (" + computer.getStorage().getUsedCapacity() + " GB).");
        }
    }
    private void resetCpu()
    {
        computer.getCpu().resetRegisters();
        System.out.println("CPU registers reset (ACC = 0, PC = 0).");
    }
}
