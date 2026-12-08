# Boardgames

Ett terminalbaserat spel med pirattema där du spelar Tic-Tac-Toe mot en datormotståndare.

## Spelinstruktioner

Målet är att få tre symboler i rad på ett spelbräde med 3 × 3 rutor. Du väljer att spela som X eller O, och datormotståndaren får den återstående symbolen. Vem som börjar avgörs slumpmässigt.

Du och datormotståndaren turas om att placera symboler på lediga rutor. Ange önskad rad och kolumn, båda mellan 1 och 3, för att välja en position. Datormotståndaren väljer slumpmässigt bland de lediga rutorna.

Tre symboler i rad – horisontellt, vertikalt eller diagonalt – ger vinst. Vinnaren får en poäng och den aktuella poängställningen visas. Om spelbrädet fylls utan att någon vinner blir det oavgjort. Efter varje omgång kan du välja att spela igen eller återgå till huvudmenyn.

## Starta programmet

Programmet kräver en installerad JDK. Vi rekommenderar att du kör det i Visual Studio Code med Java-tillägget **Extension Pack for Java**.

Öppna filen `Main.java` och tryck på **Run**-knappen (▶) för att starta programmet i terminalen.