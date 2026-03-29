INSERT INTO PerfumeStore (storeName, city, address, phone) VALUES
('Iulius Mall Store', 'Cluj-Napoca', 'Strada Alexandru Vaida Voevod 53B', '0745123456'),
('Vivo Mall Store', 'Cluj-Napoca', 'Strada Avram Iancu 492', '0745234567'),
('Central Mall Store', 'Bucharest', 'Bd. Unirii 12', '0745345678');

INSERT INTO Perfume (perfumeName, producerName, price, quantityML, imagePath) VALUES
('Sauvage', 'Dior', 450.00, 100, 'images/sauvage.jpg'),
('Dior Homme', 'Dior', 390.00, 100, 'images/dior_homme.jpg'),
('Bleu de Chanel', 'Chanel', 520.00, 100, 'images/bleu_chanel.jpg'),
('Versace Eros', 'Versace', 410.00, 100, 'images/eros.jpg'),
('Acqua di Gio', 'Armani', 430.00, 100, 'images/acqua_gio.jpg'),
('Boss Bottled', 'Hugo Boss', 380.00, 100, 'images/boss_bottled.jpg');

INSERT INTO StoreInventory (storeID, perfumeID, stock, available) VALUES
(1, 1, 10, 1),
(1, 2, 5, 1),
(1, 3, 7, 1),
(2, 1, 3, 1),
(2, 4, 8, 1),
(2, 5, 4, 1),
(3, 2, 2, 1),
(3, 3, 6, 1),
(3, 6, 9, 1);