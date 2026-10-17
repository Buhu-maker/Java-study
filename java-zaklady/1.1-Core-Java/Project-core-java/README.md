# README



Evidence úkolů (To-do aplikace) — verze 1.1

O čem je projekt

Konzolová aplikace v Javě pro správu jednoduchého seznamu úkolů. Uživatel může

úkoly přidávat, zobrazovat, filtrovat, označovat jako hotové a mazat — vše přes

textové menu v terminálu.





### **Co dělá**

Přidání úkolu — zadá se název, uloží se jako nehotový

Výpis všech úkolů — číslo, název a stav (hotový/nehotový)

Výpis pouze nehotových úkolů

Označení úkolu jako hotového — podle vybraného čísla

Smazání úkolu — podle vybraného čísla

Ošetření neplatného vstupu — text místo čísla i neplatné číslo úkolu

aplikaci nerozbijí



Kapacita je pevně 10 úkolů, data se po vypnutí aplikace neukládají.



#### Co bylo použito

Projekt je omezen čistě na základy jazyka Java (lekce 1.1 roadmapy):

proměnné, pole (String\[], boolean\[])

cykly (for, do-while)

podmínky (if/else, switch — nová syntaxe s >)

metody s parametry (bez návratových hodnot)

práce se stringy

Scanner pro čtení vstupu

try/catch (InputMismatchException) pro ošetření neplatného vstupu

Žádné třídy (kromě Main), žádné kolekce (ArrayList apod.), žádné streamy —

tyto přijdou až v pozdějších verzích projektu.

#### 

#### Jak spustit

javac -d out src\\Main.java

java -cp out buhu.projects.Main

