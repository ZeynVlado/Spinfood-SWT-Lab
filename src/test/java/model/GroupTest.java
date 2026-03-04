package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import controller.SystemApplication;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testet die Methoden der Klasse Group.
 */
class GroupTest {

    /**
     * Deklaration und Initialisierung von SystemApplication-Objekt system
     */
    Pair pair1;
    Pair pair2;
    Pair pair3;
    Pair pair4;
    Pair pair5;

    /**
     * Initialisiert die Testdaten vor jedem Test.
     */
    @BeforeEach
    public void setup() {
        try {
            SystemApplication systemApplication = new SystemApplication(
                    "src/main/resources/teilnehmerliste.csv",
                    "src/main/resources/partylocation.csv",
                    Criteria.MINIMIZE_AGE_DIFFERENCE,
                    Criteria.MINIMIZE_SEX_DIVERSITY,
                    Criteria.MINIMIZE_PREFERENCE_DEVIATION,
                    Criteria.ZERO_SUCCESSORS
            );

            pair1 = systemApplication.getPairs().get(5);
            pair2 = systemApplication.getPairs().get(0);
            pair3 = systemApplication.getPairs().get(4);
            pair4 = systemApplication.getPairs().get(18);
            pair5 = systemApplication.getPairs().get(14);

        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    /**
     * Testet, ob die Methode containsPair korrekt überprüft, ob ein Paar in der Gruppe enthalten ist.
     */
    @Test
    void containsPair() {
        // Erstellung einer neuen Group-Instanz
        Group group = new Group();

        // Hinzufügen von Paaren zur Gruppe
        group.getGroup().add(pair1);
        group.getGroup().add(pair2);
        group.getGroup().add(pair3);

        // Überprüfung, ob die Gruppe die hinzugefügten Paare enthält
        assertTrue(group.containsPair(pair1));
        assertTrue(group.containsPair(pair2));
        assertTrue(group.containsPair(pair3));

        // Überprüfung, ob die Gruppe die nicht hinzugefügten Paare nicht enthält
        assertFalse(group.containsPair(pair4));
        assertFalse(group.containsPair(pair5));
    }

    /**
     * Testet, ob die Methode setAgeSexFood die Altersunterschiede, die Geschlechtsdiversität und die Präferenzabweichung in der Gruppe berechnet.
     */
    @Test
    void setAgeSexFood() {
        Group group = new Group();
        group.getGroup().add(pair1);
        group.getGroup().add(pair2);
        group.getGroup().add(pair3);

        group.setAgeSexFood();
    }

    /**
     * Testet, ob die Methode setGroupId die Gruppen-ID korrekt setzt und zurückgibt.
     * ob die Methode setRouteLength die Weglänge der Gruppe korrekt berechnet.
     */
    @Test
    void gettersAndSetters() {
        Group group = new Group();

        group.setGroupId(123);
        assertEquals(123, group.getGroupId());

        group.setRouteLength(45.67);
        assertEquals(45.67, group.getRouteLength(), 0.001);
    }

    /**
     * Testet, ob die Methode toString eine IllegalArgumentException wirft, wenn die Gruppe weniger als drei Paare enthält.
     */
    @Test
    void toStringThrowsExceptionWhenGroupSizeIsLessThanThree() {
        Group group = new Group();
        group.getGroup().add(pair1);
        group.getGroup().add(pair2);

        Exception exception = assertThrows(IllegalArgumentException.class, group::toString);
        assertEquals("Gruppe muss aus 3 Paaren bestehen.", exception.getMessage());
    }

    /**
     * Testet, ob die Methode toString die korrekte String-Repräsentation der Gruppe zurückgibt.
     */
    @Test
    void testToString() {
        Group group = new Group();
        group.getGroup().add(pair1);
        group.getGroup().add(pair2);
        group.getGroup().add(pair3);

        String expectedString = "\npair1:" + pair1 + "\n\npair2:" + pair2 + "\n\npair3:" + pair3 + "\n" +
                "\nGroupInfos: (" +
                "AgeDifference: 0" +
                ", SexDiversity: 0" +
                ", PreferenceDeviation: 0" +
                ", RouteLength: 0.0" +
                ", GroupId: 0)";

        assertEquals(expectedString, group.toString());
    }
}
