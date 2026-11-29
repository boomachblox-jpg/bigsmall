# Big & Small (Fabric, Minecraft 26.2)

Progetto già pronto (gradle wrapper incluso, preso dal Fabric Example Mod ufficiale branch 26.2).

## Avvio rapido
1. Installa JDK 25.
2. Apri questa cartella in IntelliJ IDEA (File > Open) e aspetta il sync di Gradle.
3. Prova il gioco:   ./gradlew runClient      (Windows: gradlew runClient)
4. Crea il jar:       ./gradlew build          -> build/libs/bigsmall-1.0.0.jar
5. Metti il jar + Fabric API 0.161.0+26.2 in .minecraft/mods (Fabric Loader 0.20.1+).

## Oggetti
- Shrink Crystal  -> click destro: un livello più piccolo (fino a x0.0625)
- Grow Crystal    -> click destro: un livello più grande (fino a x16)
- Reset Crystal   -> taglia normale
Comandi: /give @s bigsmall:shrink_crystal  (idem grow_crystal, reset_crystal)

## Dove modificare
- Livelli e valori di portata/salto/velocità: src/main/java/it/bigsmall/SizeHelper.java
- Blocchi "con buchi" bloccati ai giocatori piccoli: src/main/resources/data/bigsmall/tags/block/holey_blocks.json

## Senza installare niente (GitHub)
1. Crea un repo su github.com e carica tutti i file di questa cartella (anche .github).
2. Tab "Actions" > "build" > aspetta il pallino verde.
3. Apri l'ultimo run, in fondo "Artifacts" > scarica bigsmall-jar. Dentro c'è il .jar.
