# Knihovna API

REST API pro správu knih a autorů. Vrstvená architektura (controller → service → repository), Spring Data JPA nad PostgreSQL, schéma spravované Flyway migracemi.

## Stack

- Java 21, Spring Boot 4.1.1, Maven
- Spring Web MVC, Bean Validation, Spring Data JPA (Hibernate)
- PostgreSQL 16 (Docker Compose)
- Flyway (`spring-boot-starter-flyway` + `flyway-database-postgresql`)

## Požadavky

JDK 21, Maven, Docker s Compose pluginem. Port 5432 (DB) a 8080 (aplikace) musí být volné.

## Spuštění

```bash
docker compose up -d      # PostgreSQL 16, DB knihovna, uživatel ucenec, port 5432
mvn spring-boot:run       # nebo spuštění třídy DemoApplication v IDE
```

Aplikace běží na `http://localhost:8080`. Při startu Flyway aplikuje migrace z `src/main/resources/db/migration`, takže po prvním spuštění je databáze rovnou naplněná ukázkovými daty (12 knih, 6 autorů). Žádný ruční import není potřeba.

Připojení k databázi je v `application.properties` a `docker-compose.yml` (`ucenec` / `heslo123`). Jde o lokální vývojové údaje, pro jiné prostředí je přepiš přes proměnné prostředí.

Reset databáze do výchozího stavu:

```bash
docker compose down -v && docker compose up -d
```

## Databázové migrace

| Verze | Soubor | Obsah |
|---|---|---|
| V1 | `V1__vytvor_tabulky.sql` | tabulky `autor` a `kniha` (FK `kniha.autor_id`) |
| V2 | `V2__unikatni_nazev_knihy.sql` | unique constraint na `kniha.nazev` |
| V3 | `V3__ukazkova_data.sql` | ukázková data, idempotentní (`WHERE NOT EXISTS`, `ON CONFLICT DO NOTHING`) |

`spring.jpa.hibernate.ddl-auto=validate`: schéma vlastní Flyway, Hibernate ho jen kontroluje proti entitám. Aplikované migrace neupravuj (Flyway hlídá checksum), změny dělej novou verzí.

Přímý přístup do DB:

```bash
docker compose exec db psql -U ucenec -d knihovna
```

## API

Prefix `/api/knihovna`.

| Metoda | Cesta | Popis | Status |
|---|---|---|---|
| GET | `/nazev` | název knihovny z `app.nazev-knihovny` | 200 |
| GET | `/pocet` | počet knih | 200 |
| GET | `/nejstarsi` | kniha s nejnižším rokem | 200, 404 |
| GET | `/prehled` | název, počet a seznam všech knih | 200 |
| GET | `/knihy` | všechny knihy, volitelně `?autor=` (case-insensitive) | 200 |
| GET | `/knihy/{id}` | kniha podle ID (`id >= 0`) | 200, 404 |
| GET | `/knihy-stranky` | stránkování, `page` (výchozí 0), `size` (1 až 20, výchozí 10); řazení `rok` sestupně, pak `id` | 200 |
| POST | `/knihy` | přidá knihu, autora vytvoří, pokud neexistuje | 201, 400, 409 |
| POST | `/knihy-hromadne` | přidá více knih, duplicity přeskočí | 201 |

Vstup `NovaKniha`:

```json
{ "nazev": "Proces", "autor": "Franz Kafka", "rok": 1925 }
```

Validace: `nazev` neprázdný a max. 100 znaků, `autor` neprázdný, `rok` povinný v rozsahu 1450 až 2100.

Odpověď `KnihaDto`: `{ "nazev": "...", "autor": "...", "rok": 1925 }`.

Odpověď hromadného importu:

```json
{ "pridane": [ { "nazev": "...", "autor": "...", "rok": 0 } ], "preskocene": [ "název duplicitní knihy" ] }
```

### Chyby

Chyby se vrací jako `ProblemDetail` (RFC 9457) z `OsetreniChyb` (`@RestControllerAdvice`):

- **400**: nevalidní tělo, `detail` = "Vstup obsahuje chyby" a vlastnost `chyby` s mapou pole → zpráva
- **409**: duplicitní název knihy (`DuplicitniKnihaException`), kontrola je case-insensitive; unique constraint na úrovni DB je navíc case-sensitive

Příklad:

```bash
curl -s -X POST localhost:8080/api/knihovna/knihy \
  -H 'Content-Type: application/json' \
  -d '{"nazev":"Dracula","autor":"Bram Stoker","rok":1897}'
```

## Struktura

```
src/main/java/com/example/demo
├── KnihyController              REST vrstva, bez business logiky
├── KnihyService                 dotazy, přidání knihy (@Transactional), mapování na DTO, stránkování
├── KnihyImportService           hromadný import, duplicity zachytává per položka
├── KnihyRozhraniRepository      JpaRepository<Kniha, Long>
├── AutorRepository              JpaRepository<Autor, Long>
├── Kniha, Autor                 entity (Kniha @ManyToOne Autor, Autor @OneToMany knihy)
├── NovaKniha, KnihaDto, VysledekImportu   vstup, výstup a výsledek importu (recordy)
├── DuplicitniKnihaException, OsetreniChyb  mapování výjimek na HTTP odpovědi
└── AppConfig, AppProperties     @ConfigurationProperties (prefix app)
src/main/resources/db/migration  Flyway migrace
```

## Známá omezení

- Projekt je učební, bez autentizace.
- Testy zatím neobsahují nic kromě výchozího `DemoApplicationTests`, API se ověřuje ručně (Postman).
- Přidání knihy a hromadný import jsou transakční po jednotlivých knihách, ne jako jedna atomická operace.
- Duplicita se rozpoznává podle názvu, ne podle ISBN (pole `isbn` se zatím plní hodnotou `neuvedeno`).
