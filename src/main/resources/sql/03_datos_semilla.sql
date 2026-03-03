-- ============================================================
-- SCRIPT 03: Datos de Prueba (Seed Data)
-- Marcas de celulares populares
-- ============================================================

INSERT INTO marcas (nombre, pais_origen, anio_fundacion, descripcion, estado, fecha_creacion) VALUES
('Apple',       'Estados Unidos',   1976, 'Empresa tecnológica creadora del iPhone, iPad y Mac. Reconocida por su diseño innovador y ecosistema cerrado de alto rendimiento.',              TRUE, NOW()),
('Samsung',     'Corea del Sur',    1969, 'Conglomerado surcoreano líder en electrónica. Produce la serie Galaxy, uno de los smartphones Android más populares del mundo.',                 TRUE, NOW()),
('Xiaomi',      'China',            2010, 'Empresa tecnológica china conocida por ofrecer dispositivos de alta gama a precios accesibles. Popular por la serie Redmi y Mi.',             TRUE, NOW()),
('Huawei',      'China',            1987, 'Empresa de telecomunicaciones y fabricante de smartphones. Líder en redes 5G a nivel mundial.',                                               TRUE, NOW()),
('OPPO',        'China',            2004, 'Fabricante de smartphones conocido por su tecnología de carga rápida y cámaras de alta calidad. Marca filial de BBK Electronics.',           TRUE, NOW()),
('OnePlus',     'China',            2013, 'Marca tecnológica enfocada en smartphones premium con especificaciones tope de gama a precios competitivos.',                                  TRUE, NOW()),
('Nokia',       'Finlandia',        1865, 'Pionera en telefonía móvil. Hoy en día produce smartphones Android bajo licencia HMD Global, conocidos por su durabilidad.',                 TRUE, NOW()),
('Motorola',    'Estados Unidos',   1928, 'Empresa histórica en telecomunicaciones. Actualmente subsidiaria de Lenovo, produce los populares teléfonos de la serie Moto.',              TRUE, NOW()),
('Sony',        'Japón',            1946, 'Empresa tecnológica japonesa conocida por su línea Xperia. Destaca por pantallas OLED de alta calidad y cámaras de nivel profesional.',     TRUE, NOW()),
('LG',          'Corea del Sur',    1958, 'Conglomerado surcoreano que fue fabricante de smartphones hasta 2021. Sus modelos destacaron por pantallas OLED innovadoras.',              FALSE, NOW())
ON CONFLICT DO NOTHING;
