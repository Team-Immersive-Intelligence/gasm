package net.iiteam.gasm.instructions;

public class RegisterAccessMatch {
    public final String registry;
    public final boolean match;
    
    RegisterAccessMatch(String registry, boolean match) {
        this.registry = registry;
        this.match = match;
    }
}
