/**
 * Stellt Klassen zur Verwaltung und Verarbeitung von Paar- und Gruppendaten in einem teilnehmerbasierten System bereit.
 *
 * <p>Dieses Paket umfasst die folgenden Klassen:</p>
 *
 * <p>Die Klasse {@link controller.HistoryManager} speichert die Historie von Daten, die in einer Map gespeichert sind, wobei der Schlüssel
 * den Namen des Datensatzes und der Wert eine Liste von Daten darstellt.</p>
 *
 * <p>Die Klasse {@link controller.PairProcessingData} kapselt die Daten, die sich auf Paare beziehen, einschließlich der Gruppen,
 * denen sie in verschiedenen Runden zugeordnet sind, der Pfade, die sie zurückgelegt haben, und ihres Kochstatus.</p>
 *
 * <p>Die Klasse {@link controller.SystemApplication} ist verantwortlich für das Einlesen von Teilnehmer- und Standortdaten aus CSV-Dateien,
 * das Erstellen von Paaren und Gruppen basierend auf verschiedenen Kriterien und die Verwaltung des Gesamtzustands des Systems.</p>
 *
 * @see controller.HistoryManager
 * @see controller.PairProcessingData
 * @see controller.SystemApplication
 */
package controller;
