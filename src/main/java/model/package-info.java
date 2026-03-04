/**
 * Das `model`-Paket enthält die Klassen, die notwendig sind, um Teilnehmer basierend auf verschiedenen
 * Kriterien für die Spinfood-Anwendung zu paaren und zu gruppieren.
 *
 * <p>Die Klassen im `model`-Paket umfassen:</p>
 *
 * <ul>
 *     <li>{@link model.algorithm} - Enthält Klassen, die Algorithmen für die Paarbildung und Gruppierung implementieren.</li>
 *     <li>{@link model.calculation} - Enthält Klassen, die Berechnungen für die Paarbildung und Gruppierung durchführen.</li>
 * <ul>
 *     <li>Kriterien:
 *         <ul>
 *             <li>{@link model.Criteria} - Definiert verschiedene Kriterien für die Paarbildung und Gruppierung.</li>
 *         </ul>
 *     </li>
 *     <li>Teilnehmer und Eigenschaften:
 *         <ul>
 *             <li>{@link model.Participant} - Repräsentiert einen Teilnehmer an der Spinfood-Anwendung.
 *             Enthält Attribute wie ID, Name, Essenspräferenzen, Alter, Geschlecht und Küchendetails.</li>
 *             <li>{@link model.FoodPreferenceVariability} - Aufzählung der Essenspräferenzen von Teilnehmern.
 *             Mögliche Werte sind NONE, MEAT, VEGGIE und VEGAN.</li>
 *             <li>{@link model.SexVariability} - Aufzählung der Geschlechtervarianten von Teilnehmern.
 *             Mögliche Werte sind MALE, FEMALE und OTHER.</li>
 *         </ul>
 *     </li>
 *     <li>Paarbildung und Gruppierung:
 *         <ul>
 *             <li>{@link model.Pair} - Repräsentiert ein Paar von Teilnehmern.
 *             Enthält Methoden zur Berechnung von Präferenzen, Altersunterschied, Geschlechterdiversität und mehr.</li>
 *             <li>{@link model.Group} - Repräsentiert eine Gruppe von drei Paaren.
 *             Berechnet Altersunterschiede, Geschlechtervielfalt und Präferenzabweichungen innerhalb der Gruppe.</li>
 *         </ul>
 *     </li>
 *     <li>Party und Küche:
 *         <ul>
 *             <li>{@link model.Party} - Repräsentiert die Location der Party. Enthält Längen- und Breitengradkoordinaten.</li>
 *             <li>{@link model.Kitchen} - Repräsentiert die Küche eines Teilnehmers mit Stockwerk, Längen- und Breitengradkoordinaten.
 *             <li>{@link model.KitchenStatus} - Aufzählung der möglichen Küchenstatus. Mögliche Werte sind YES, NO und MAYBE.</li>
 *         </ul>
 *     </li>
 *     <li>Sonstiges:
 *         <ul>
 *             <li>{@link model.Main} - Hauptklasse des Programms, startet die Anwendung. Liest CSV-Dateien ein und zeigt das GUI an.</li>
 *         </ul>
 *     </li>
 * </ul>
 *
 * @see model.algorithm
 * @see model.calculation
 * @see model.Criteria
 * @see model.FoodPreferenceVariability
 * @see model.Group
 * @see model.Kitchen
 * @see model.KitchenStatus
 * @see model.Main
 * @see model.Pair
 * @see model.Participant
 * @see model.Party
 * @see model.SexVariability
 */
package model;
