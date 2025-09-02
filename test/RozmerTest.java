import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RozmerTest {
    /**
     * Two double or float variables cannot be compared using the equality operator
     * because the binary representations of seemingly identical values
     * may not be the same. Therefore, the values must be compared by calculating whether their difference
     * is small enough.
     */
    private static final double DELTA = Double.MIN_NORMAL;

    @Test
    public void testKontrolaDimense1() {
        boolean result = Rozmer.kontrolaDimenze(1);
        assertTrue(result);
    }

    @Test
    public void testKontrolaDimense2() {
        boolean result = Rozmer.kontrolaDimenze(100);
        assertTrue(result);
    }

    @Test
    public void testKontrolaDimense3() {
        boolean result = Rozmer.kontrolaDimenze(0);
        assertFalse(result);
    }

    @Test
    public void testKontrolaDimense4() {
        boolean result = Rozmer.kontrolaDimenze(100.1);
        assertFalse(result);
    }

    @Test
    public void testKontrolaDimense5() {
        boolean result = Rozmer.kontrolaDimenze(0.1);
        assertTrue(result);
    }

    @Test
    public void testKonstruktor00() {
        Rozmer rozmer = new Rozmer(1, 2, 3);
        assertEquals(1, rozmer.getDelka(), DELTA);
        assertEquals(2, rozmer.getSirka(), DELTA);
        assertEquals(3, rozmer.getVyska(), DELTA);
    }

    @Test
    public void testKonstruktor01() {
        Rozmer rozmer = new Rozmer(0.1, 0.1, 0.1);
        assertEquals(0.1, rozmer.getDelka(), DELTA);
        assertEquals(0.1, rozmer.getSirka(), DELTA);
        assertEquals(0.1, rozmer.getVyska(), DELTA);
    }

    @Test
    public void testKonstruktor02() {
        Rozmer rozmer = new Rozmer(100, 100, 100);
        assertEquals(100, rozmer.getDelka(), DELTA);
        assertEquals(100, rozmer.getSirka(), DELTA);
        assertEquals(100, rozmer.getVyska(), DELTA);
    }

    @Test
    public void testKonstruktor03() {
        double dim = Rozmer.DIMENZE_MIN;
        Rozmer rozmer = new Rozmer(dim, dim, dim);
        assertEquals(0.1, rozmer.getDelka(), DELTA);
        assertEquals(0.1, rozmer.getSirka(), DELTA);
        assertEquals(0.1, rozmer.getVyska(), DELTA);
    }

    @Test
    public void testKonstruktor04() {
        double dim = Rozmer.DIMENZE_MIN + 0.001;
        Rozmer rozmer = new Rozmer(dim, dim, dim);
        assertEquals(0.1, rozmer.getDelka(), DELTA);
        assertEquals(0.1, rozmer.getSirka(), DELTA);
        assertEquals(0.1, rozmer.getVyska(), DELTA);
    }

    @Test
    public void testKonstruktor05() {
        double dim = Rozmer.DIMENZE_MAX;
        Rozmer rozmer = new Rozmer(dim, dim, dim);
        assertEquals(100, rozmer.getDelka(), DELTA);
        assertEquals(100, rozmer.getSirka(), DELTA);
        assertEquals(100, rozmer.getVyska(), DELTA);
    }

    @Test
    public void testKonstruktor06() {
        double dim = Rozmer.DIMENZE_MIN + 0.0049;
        Rozmer rozmer = new Rozmer(dim, dim, dim);
        assertEquals(0.1, rozmer.getDelka(), DELTA);
        assertEquals(0.1, rozmer.getSirka(), DELTA);
        assertEquals(0.1, rozmer.getVyska(), DELTA);
    }

    @Test
    public void testKonstruktor07() {
        double dim = Rozmer.DIMENZE_MIN + 0.005;
        Rozmer rozmer = new Rozmer(dim, dim, dim);
        assertEquals(0.11, rozmer.getDelka(), DELTA);
        assertEquals(0.11, rozmer.getSirka(), DELTA);
        assertEquals(0.11, rozmer.getVyska(), DELTA);
    }

    /**
     * If the goal of the test is to throw an exception, then such a test defines in the annotation
     * the expected exception to be thrown.
     */
    // JUnit 4
//    @Test(expected = MojeException.class)
//    public void testKonstruktor11() {
//        new Rozmer(0, 0, 0);
//        fail();
//    }
    //JUnit 5
    @Test
    public void testKonstruktor11() {
        assertThrows(MojeException.class, () -> new Rozmer(0, 0, 0));
    }
    @Test
    public void testKonstruktor12() {
        assertThrows(MojeException.class, () -> new Rozmer(-1, 1, 1));
    }

    @Test
    public void testKonstruktor13() {
        assertThrows(MojeException.class, () -> new Rozmer(1, -1, 1));
    }

    @Test
    public void testKonstruktor14() {
        assertThrows(MojeException.class, () -> new Rozmer(1, 1, -1));
    }
    //
    @Test
    public void testKonstruktor15a() {
        double dim = Rozmer.DIMENZE_MIN - 0.001;
        assertThrows(MojeException.class, () -> new Rozmer(dim, dim, dim));
    }
    //JUnit 4
//    @Test(expected = MojeException.class)
//    public void testKonstruktor15c() {
//        double dim = Rozmer.DIMENZE_MIN - 0.001;
//        Rozmer rozmer = new Rozmer(dim, dim, dim);
//        assertEquals(0.999, rozmer.getVyska(), DELTA);
//        fail();
//    }
    //JUnit 5
    @Test
    void testKonstruktor15c() {
        double dim = Rozmer.DIMENZE_MIN - 0.001;
        MojeException ex = assertThrows(
                MojeException.class,
                () -> new Rozmer(dim, dim, dim)
        );
        assertEquals("Outside the dimension", ex.getMessage());
    }

    @Test
    public void testKonstruktor16a() {
        double dim = Rozmer.DIMENZE_MAX + 0.001;
        MojeException ex = assertThrows(MojeException.class, () -> new Rozmer(dim, dim, dim));
    }

    @Test
    public void testKonstruktor16b() {
        double dim = Rozmer.DIMENZE_MAX + 0.000001;
        MojeException ex = assertThrows(MojeException.class, () -> new Rozmer(dim, dim, dim));
    }

    @Test
    public void testKonstruktor21() {
        assertThrows(MojeException.class, () -> new Rozmer(0.09, 1, 1));
    }

    @Test
    public void testKonstruktor22() {
        assertThrows(MojeException.class, () -> new Rozmer(1, 0.09, 1));
    }

    @Test
    public void testKonstruktor23() {
        assertThrows(MojeException.class, () -> new Rozmer(1, 1, 0.09));
    }

    @Test
    public void testKonstruktor24() {
        assertThrows(MojeException.class, () -> new Rozmer(1, 1, 0.0));
    }

    @Test
    public void testKonstruktor25() {
        assertThrows(MojeException.class, () -> new Rozmer(1, 0, 1.0));
    }

    @Test
    public void testKonstruktor26() {
        assertThrows(MojeException.class, () -> new Rozmer(0, 1, 1.0));
    }

    @Test
    public void testKonstruktor31() {
        assertThrows(MojeException.class, () -> new Rozmer(100.01, 1, 1));
    }

    @Test
    public void testKonstruktor32() {
        assertThrows(MojeException.class, () -> new Rozmer(1, 100.01, 1));
    }

    @Test
    public void testKonstruktor33() {
        assertThrows(MojeException.class, () -> new Rozmer(1, 1, 100.01));
    }

    @Test
    public void testToString() {
        Rozmer rozmer = new Rozmer(1, 2, 3);
        String str = rozmer.toString();
        assertEquals("Rozmer{delka= 1.00,sirka= 2.00,vyska= 3.00}", str);
    }

    @Test
    public void testToString2() {
        Rozmer rozmer = new Rozmer(99.99, 0.1, 3);
        String str = rozmer.toString();
        assertEquals("Rozmer{delka=99.99,sirka= 0.10,vyska= 3.00}", str);
    }
    // This test checks whether the hashCode method is implemented in the Dimension class
    @Test
    public void testHashCode() {
        Rozmer rozmer1 = new Rozmer(1, 2, 3);
        Rozmer rozmer2 = new Rozmer(1, 2, 3);
        int hash1 = rozmer1.hashCode();
        int hash2 = rozmer2.hashCode();
        assertEquals(hash1, hash2);
    }

    @Test
    public void testHashCode2() {
        Rozmer rozmer1 = new Rozmer(1, 2, 3);
        Rozmer rozmer2 = new Rozmer(1, 2, 3);
        int hash1 = rozmer1.hashCode();
        int hash2 = rozmer2.hashCode();
        assertEquals(hash1, hash2);
    }

    @Test
    public void testHashCode3() {
        Rozmer rozmer1 = new Rozmer(1, 2, 3);
        Rozmer rozmer2 = new Rozmer(2, 2, 3);
        int hash1 = rozmer1.hashCode();
        int hash2 = rozmer2.hashCode();
        assertNotEquals(hash1, hash2);
    }

    // The == operator compares references, so the result is FALSE.
    @Test
    public void testEquals01() {
        Rozmer rozmer1 = new Rozmer(1, 2, 3);
        Rozmer rozmer2 = new Rozmer(1, 2, 3);
        boolean result = rozmer1 == rozmer2;
        assertFalse(result);
    }

    /**
     * In this test, the comparison is performed using the overridden equals method, so the result is TRUE.
     * If the Dimension class did not override the equals method, the references would be compared.
     */
    @Test
    public void testEquals02() {
        Rozmer rozmer1 = new Rozmer(1, 2, 3);
        Rozmer rozmer2 = new Rozmer(1, 2, 3);
        boolean result = rozmer1.equals(rozmer2);
        assertTrue(result);
    }


    /**
     * This test is also an example of the substitution principle.
     * Where an ancestor is expected, any of its descendants can be used.
     */
    @Test
    public void testEquals03() {
        Object rozmer1 = new Rozmer(1, 2, 3);
        Object rozmer2 = new Rozmer(1, 2, 3);
        boolean result = rozmer1.equals(rozmer2);
        assertTrue(result);
    }

    @Test
    public void testEquals04() {
        Object rozmer1 = new Rozmer(1, 2, 3);
        Object rozmer2 = new Object();
        boolean result = rozmer1.equals(rozmer2);
        assertFalse(result);
    }

    @Test
    public void testEquals05() {
        Object rozmer1 = new Rozmer(1, 2, 3);
        boolean result = rozmer1.equals(null);
        assertFalse(result);
    }

    @Test
    public void testEquals06() {
        Object rozmer1 = new Rozmer(1, 2, 3);
        boolean result = rozmer1.equals(rozmer1);
        assertTrue(result);
    }

    @Test
    public void testEquals07() {
        Object rozmer1 = new Rozmer(1, 2, 3);
        Object rozmer2 = new Rozmer(2, 2, 3);
        boolean result = rozmer1.equals(rozmer2);
        assertFalse(result);
    }

    @Test
    public void testEquals08() {
        Object rozmer1 = new Rozmer(1, 2, 3);
        Object rozmer2 = new Rozmer(1, 3, 3);
        boolean result = rozmer1.equals(rozmer2);
        assertFalse(result);
    }

    @Test
    public void testEquals09() {
        Object rozmer1 = new Rozmer(1, 2, 3);
        Object rozmer2 = new Rozmer(1, 2, 4);
        boolean result = rozmer1.equals(rozmer2);
        assertFalse(result);
    }
}

