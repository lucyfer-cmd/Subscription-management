/**
 * PersonalPlan represents an AI subscription plan designed for individual users.
 * It extends AIModel and adds a monthly prompts quota (promptsRemaining) that
 * decreases each time the user submits a prompt. When the quota runs out, the
 * user is advised to buy extra prompts or upgrade to a Pro Plan.
 *
 * Key features of this plan:
 * - Tracks remaining prompts and deducts one per successful prompt submission.
 * - Validates that the requested token count fits within the model's context window.
 * - Allows purchasing additional prompts via buyPrompts() to extend usage.
 * - Displays full plan details including model name, price, parameters,
 *   context window size, and remaining prompts.
 *
 * @author Pradip
 * @version 5/9/2026
 */
public class PersonalPlan extends AIModel {
    private static final long serialVersionUID = 1L;
    private int promptsRemaining;

    public PersonalPlan(String modelName, double price, int parameterCount,
                        int contextWindow, int promptsRemaining) {
        super(modelName, price, parameterCount, contextWindow);
        this.promptsRemaining = promptsRemaining;
    }

    // Returns current prompts quota (used by SubscriptionGUI)
    public int getPromptsQuota() {
        return promptsRemaining;
    }

    // Add prompts to quota (used by Buy Prompts button in GUI)
    public void addPrompts(int amount) {
        promptsRemaining += amount;
    }

    // Buy extra prompts
    public String buyPrompts(int extra) {
        if (extra <= 0) {
            return "Enter a positive number or upgrade to Pro.";
        }
        promptsRemaining += extra;
        return "Bought " + extra + " prompts. Remaining: " + promptsRemaining;
    }

    // Enter a prompt
    @Override
    public String enterPrompt(String promptText, int expectedTokens) {
        if (promptsRemaining > 0 && calculateTokens(expectedTokens)) {
            promptsRemaining--;
            return "Prompt: " + promptText +
                   "\nTokens: " + expectedTokens +
                   "\nRemaining prompts: " + promptsRemaining;
        } else if (promptsRemaining <= 0) {
            return "Quota finished. Upgrade to Pro.";
        } else {
            return "Token request too large.";
        }
    }

    // Show plan details
    @Override
    public String display() {
        return "Model: "            + modelName      +
               "\nPrice: NPR "     + price           +
               "\nParameters: "    + parameterCount  + "B" +
               "\nContext Window: " + contextWindow  +
               "\nPrompts Remaining: " + promptsRemaining;
    }
}