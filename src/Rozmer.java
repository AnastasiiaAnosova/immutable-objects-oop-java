import java.util.Locale;
import java.util.Objects;

public class Rozmer {
    //Public constants
    public static final double DIMENZE_MAX = 100.0;
    public static final double DIMENZE_MIN = 0.1;

    //Private constants
    private static final double PREPIS_CENTIMETR = 100.0;

    //Instance variables/Attributes. Object state - for immutable objects -> final
    private final long delka;
    private final long sirka;
    private final long vyska;

    public Rozmer(final double delka, final double sirka, final double vyska) {
        if(!kontrolaDimenze(delka) || !kontrolaDimenze(sirka) || !kontrolaDimenze(vyska)) {
            throw new MojeException("Outside the dimension");
        }
        this.delka = (long) Math.round(delka * PREPIS_CENTIMETR);
        this.sirka = (long) Math.round(sirka * PREPIS_CENTIMETR);
        this.vyska = (long) Math.round(vyska * PREPIS_CENTIMETR);
    }

    public double getDelka() {
        return delka / PREPIS_CENTIMETR;
    }

    public double getSirka() {
        return sirka / PREPIS_CENTIMETR;
    }

    public double getVyska() {
        return vyska / PREPIS_CENTIMETR;
    }

    // dimension value of the sub-dimension to check in meters
    // returns true if the dimension is within the allowed range
    public static boolean kontrolaDimenze(double dimension) {
        return dimension >= DIMENZE_MIN && dimension <= DIMENZE_MAX;
    }

    @Override
    public String toString() {
        return String.format(Locale.ENGLISH, "Rozmer{delka=%5.2f,sirka=%5.2f,vyska=%5.2f}", getDelka(), getSirka(), getVyska());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final Rozmer rozmer = (Rozmer) o;
        return delka == rozmer.delka && sirka == rozmer.sirka && vyska == rozmer.vyska;
    }

    @Override
    public int hashCode() {
        return Objects.hash(delka, sirka, vyska);
    }
}
