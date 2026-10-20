📘 ZÁZNAM POKROKU – Spring Boot
Hotovo: M1.1, M1.2, M1.3 (včetně bonusu scanBasePackages)
Aktuálně: M1.4 – Dependency Injection: constructor injection, @Bean, @Configuration
Silné stránky: experimentuje a ověřuje si věci sám výpisy, umí číst stacktrace a log, rozumí scanningu (výchozí rozsah i scanBasePackages), singletonu a rozdílu springový bean vs. vlastní new
K procvičení: static vs. instance přístup (UkolService.repo vs. ukoly.repo), size() u kolekcí vs. length u polí, getBean je jen pomůcka (v praxi DI), scanBasePackages se píše bez tečky na konci a přepisuje výchozí chování; z dřívějška mvnw vs. Maven, .gitignore, konzistence JDK
Projekt: TaskManager API – zatím nezačato; zkušební projekt spring-test obsahuje beany Pozdrav, UkolService, UkolRepository (zatím s new uvnitř service, to opravíme v M1.4) a Cizinec v balíčku mimo hlavní
Poznámka: Spring Boot 4.1.1, Java 21, Maven, starter spring-boot-starter-webmvc