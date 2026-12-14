-- Ukázková data pro lokální vývoj a demo.
-- Idempotentní: existující autoři a knihy (podle unikátního názvu z V2) se přeskočí.

INSERT INTO autor (jmeno)
SELECT v.jmeno
FROM (VALUES
        ('George Orwell'),
        ('Franz Kafka'),
        ('J. R. R. Tolkien'),
        ('Antoine de Saint-Exupéry'),
        ('Jaroslav Hašek'),
        ('Karel Čapek')
     ) AS v(jmeno)
WHERE NOT EXISTS (SELECT 1 FROM autor a WHERE a.jmeno = v.jmeno);

INSERT INTO kniha (nazev, rok, isbn, autor_id)
SELECT v.nazev, v.rok, 'neuvedeno', a.id
FROM (VALUES
        ('1984',                       'George Orwell',            1949),
        ('Farma zvířat',               'George Orwell',            1945),
        ('Proces',                     'Franz Kafka',              1925),
        ('Zámek',                      'Franz Kafka',              1926),
        ('Hobit',                      'J. R. R. Tolkien',         1937),
        ('Pán prstenů',                'J. R. R. Tolkien',         1954),
        ('Malý princ',                 'Antoine de Saint-Exupéry', 1943),
        ('Osudy dobrého vojáka Švejka','Jaroslav Hašek',           1923),
        ('R.U.R.',                     'Karel Čapek',              1920),
        ('Krakatit',                   'Karel Čapek',              1924),
        ('Válka s mloky',              'Karel Čapek',              1936),
        ('Bílá nemoc',                 'Karel Čapek',              1937)
     ) AS v(nazev, autor, rok)
JOIN autor a ON a.jmeno = v.autor
ON CONFLICT (nazev) DO NOTHING;
