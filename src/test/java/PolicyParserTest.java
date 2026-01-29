import de.inter.interview.Main;
import de.inter.interview.Policy;

public class PolicyParserTest {
    public static void main(String[] args) {
        Policy p = Main.parse("P-1;Test User;LIFE;10.00;2024-01-01");
        assert p != null : "Policy should be parsed";
        assert "P-1".equals(p.policyId);
        assert p.monthlyPremium == 10.00;

        Policy p2 = Main.parse("INVALID");
        assert p2 == null : "Invalid line should return null";

        System.out.println("All tests passed.");
    }
}
