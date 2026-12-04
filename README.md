# Djurhem

## 1. Hur kör man programmet?

För att starta programmet öppnar man projektet i IntelliJ IDEA och trycker på den gröna play-knappen i `Main.java`.

Programmet handlar om ett djurhem där jag har skapat två olika djur: en hund och en katt. Man får se deras namn, vikt och vilket ljud de gör. Jag har också lagt till en kontroll så att man inte kan ändra ett djurs vikt till 0 eller mindre.

När jag kör programmet ser utskriften ut så här:

```text
Bosse: Hunden skäller
Vikt: 12.5 kg

Misse: Katten jamar
Vikt: 4.2 kg

Vikten måste vara minst 0.1!
Kan inte sätta vikten till 0 kg.
Vikten är fortfarande 12.5 kg.
Antal djur på hemmet: 2
```

## 2. Felsökning

I början hade jag lite problem med att få klassen `Djur` rätt. Jag råkade skriva klassens struktur fel och fick rätta till koden innan det fungerade.

Jag fick också gula varningar i IntelliJ när jag hade skapat klasser och metoder som jag ännu inte använde. När jag sedan började använda klasserna i `Main` försvann en del av varningarna.

Jag körde programmet flera gånger för att testa att allt fungerade. Jag testade bland annat att ändra hundens vikt till 0 för att se om programmet stoppade ändringen. Det fungerade som det skulle och vikten var fortfarande samma efteråt.

## 3. Hjälpmedel

Jag använde IntelliJ IDEA för att skriva och köra programmet och GitHub för att spara och ladda upp min kod.

Jag använde också ChatGPT för att få hjälp när jag fastnade och för att förstå olika delar av Java, till exempel arv, abstrakta klasser och polymorfism. Jag använde förslagen som hjälp, men gick igenom koden och anpassade den till mitt eget projekt.

Under arbetet har jag försökt förstå vad klasserna och metoderna gör så att jag själv kan förklara hur programmet fungerar.