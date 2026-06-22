import java.io.Serializable;

/**
 * AIModel is an abstract base class that represents a generic AI subscription
 * model. It stores core attributes shared by all plan types — model name,
 * price, parameter count, and context window size. It implements Serializable
 * so that subclass instances can be saved to and loaded from files.
 *
 * Subclasses must implement the display() method to show plan-specific details,
 * and the enterPrompt() method to handle user prompts according to their plan
 * rules. The calculateTokens() method is provided as a concrete utility to
 * check whether a requested token count fits within the model's context window.
 *
 * @author Pradip
 * @version 5/9/2026
 */
public abstract class AIModel implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String modelName;
    protected double price;
    protected int parameterCount;
    protected int contextWindow;

    public AIModel(String modelName, double price, int parameterCount, int contextWindow) {
        this.modelName      = modelName;
        this.price          = price;
        this.parameterCount = parameterCount;
        this.contextWindow  = contextWindow;
    }

    // Check if requested tokens fit within context window
    public boolean calculateTokens(int tokens) {
        return tokens <= contextWindow;
    }

    // Abstract methods to be implemented by subclasses
    public abstract String display();
    public abstract String enterPrompt(String promptText, int expectedTokens);
}