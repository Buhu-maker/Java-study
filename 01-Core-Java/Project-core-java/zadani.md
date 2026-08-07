Zadání: Evidence úkolů (verze 1.1 – pouze základy)

Cíl



Konzolová aplikace pro správu jednoduchého seznamu úkolů, používající pouze: proměnné, pole, cykly, podmínky, metody, práci se stringy. Žádné třídy (kromě té s main), žádné kolekce, žádné streamy.



Požadavky



1\. Datový základ



Aplikace pracuje s max. 10 úkoly (pevná kapacita)

Pro každý úkol si potřebuješ pamatovat: název úkolu a stav (hotovo / nehotovo)

Zvol si vhodnou datovou strukturu (může být i víc polí najednou)



2\. Menu

Aplikace po spuštění zobrazí menu a opakovaně se ptá, dokud uživatel nezvolí konec:



1 - Přidat úkol

2 - Zobrazit všechny úkoly

3 - Zobrazit pouze nehotové úkoly

4 - Označit úkol jako hotový

5 - Smazat úkol

6 - Konec



3\. Funkčnost jednotlivých voleb



Přidat úkol – uživatel zadá název, úkol se uloží jako "nehotový". Pokud je kapacita plná (10 úkolů), vypiš hlášku a nic nepřidávej.

Zobrazit všechny úkoly – vypiš číslo úkolu, název a stav (např. 1. Umyt nadobi \[nehotovo])

Zobrazit pouze nehotové – stejný výpis, ale jen ty, co nejsou hotové

Označit jako hotový – uživatel zadá číslo úkolu, stav se změní na hotový. Pokud číslo neexistuje, vypiš chybu.

Smazat úkol – uživatel zadá číslo úkolu, úkol se odstraní (zbytek se posune, nebo necháš "prázdné místo" – rozhodni se, jak to zvládneš s tím, co znáš)

Konec – aplikace se ukončí



4\. Ošetření vstupu



Pokud uživatel zadá neplatnou volbu menu (např. písmeno místo čísla, nebo číslo mimo 1–6), aplikace nespadne a vypíše hlášku

Pokud zadá neplatné číslo úkolu (mimo rozsah), taky nespadne

Co budeš potřebovat z 1.1

Scanner na čtení vstupu (i když je to technicky mimo 1.1 syntax, je potřeba na komunikaci s uživatelem – to je ok)

Pole (array) na úkoly

Cyklus while/do-while pro menu smyčku

switch nebo if/else pro rozhodování

for/for-each pro výpis

Metody s parametry a návratovými hodnotami – zkus rozdělit logiku do metod (např. pridatUkol(), vypisUkoly()), ne všechno v main()

Bonus (nepovinné, pokud chceš víc)

Počítej a na konci (při volbě 6) vypiš statistiku: kolik úkolů celkem, kolik hotových, kolik nehotových

Validace prázdného názvu úkolu (nesmí přidat úkol s prázdným textem)



Zkus si to napsat sám. Až budeš mít hotovo nebo uvízneš, napiš.

