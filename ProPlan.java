import java.util.ArrayList;
import java.util.List;

/**
 * ProPlan represents an AI subscription plan designed for teams and collaborative
 * use. It extends AIModel and introduces a team slot system, where each slot
 * corresponds to one team member that can be added to the plan. Unlike the
 * PersonalPlan, ProPlan allows unlimited prompt submissions — the only constraint
 * is that the requested token count must fit within the model's context window.
 *
 * Key features of this plan:
 * - Manages a list of team members and tracks available collaboration slots.
 * - Allows adding a team member as long as a slot is available, decrementing
 *   the slot count on each successful addition.
 * - Allows removing a team member by name, freeing up a slot when successful.
 * - Supports unlimited prompts, validating only the token size per request.
 * - Displays full plan details including team member list and remaining slots.
 *
 * @author Pradip
 * @version 5/9/2026
 */
public class ProPlan extends AIModel {
    private static final long serialVersionUID = 1L;
    private int availableSlots;
    private List<String> teamMembers;

    public ProPlan(String modelName, double price, int parameterCount,
                   int contextWindow, int slots) {
        super(modelName, price, parameterCount, contextWindow);
        this.availableSlots = slots;
        this.teamMembers    = new ArrayList<>();
    }

    // Add a team member if a slot is available
    public String addTeamMember(String name) {
        if (availableSlots > 0) {
            teamMembers.add(name);
            availableSlots--;
            return "Added " + name + ". Slots left: " + availableSlots;
        }
        return "No slots available.";
    }

    // Remove a team member by name and free up a slot
    public String removeTeamMember(String name) {
        if (teamMembers.remove(name)) {
            availableSlots++;
            return "Removed " + name + ". Slots left: " + availableSlots;
        }
        return "Member not found.";
    }

    // Enter a prompt — unlimited prompts, token size check only
    @Override
    public String enterPrompt(String promptText, int expectedTokens) {
        if (calculateTokens(expectedTokens)) {
            return "Prompt: " + promptText +
                   "\nTokens: " + expectedTokens +
                   "\n(Pro Plan allows unlimited prompts)";
        }
        return "Token request too large.";
    }

    // Show full plan details
    @Override
    public String display() {
        return "Model: "              + modelName     +
               "\nPrice: NPR "       + price          +
               "\nParameters: "      + parameterCount + "B" +
               "\nContext Window: "  + contextWindow  +
               "\nSlots: "           + availableSlots +
               "\nTeam Members: "    + teamMembers;
    }
}