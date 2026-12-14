CREATE TABLE IF NOT EXISTS libros (
    id INTEGER PRIMARY KEY,
    titulo TEXT NOT NULL,
    anio INTEGER NOT NULL
);

INSERT OR IGNORE INTO libros (id, titulo, anio) VALUES
    (1, 'La torre', 2018),
    (2, 'Órbitas', 2020),
    (3, 'El jardín', 2022);