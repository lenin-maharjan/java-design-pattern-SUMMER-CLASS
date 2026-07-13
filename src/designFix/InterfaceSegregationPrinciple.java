package designFix;

// ❌ INCORRECT - Violates ISP (Interface Segregation Principle)
// Printer is forced to implement scan() even though it doesn't need it
interface Machine {
    void print();
    void scan();
}

class Printer implements Machine {
    public void print() {
        System.out.println("Printing document.");
    }

    public void scan() {
        // Not implemented - WRONG! Printer doesn't need this
        System.out.print("NOT NEEDED");
    }
}

// ✅ CORRECT - Follows ISP
// Segregate into focused interfaces
// Interface Segregation Principle (ISP)

interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class CorrectPrinter implements Printable {
    @Override
    public void print() {
        System.out.println("Printing document.");
    }
}

class Scanner implements Scannable {
    @Override
    public void scan() {
        System.out.println("Scanning document.");
    }
}

class AllInOneMachine implements Printable, Scannable {
    @Override
    public void print() {
        System.out.println("Printing document.");
    }

    @Override
    public void scan() {
        System.out.println("Scanning document.");
    }
}