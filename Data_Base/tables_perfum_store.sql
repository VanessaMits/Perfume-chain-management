DROP DATABASE IF EXISTS perfume_chain_db;
CREATE DATABASE perfume_chain_db;
USE perfume_chain_db;

DROP TABLE IF EXISTS StoreInventory;
DROP TABLE IF EXISTS PerfumeStore;
DROP TABLE IF EXISTS Perfume;

CREATE TABLE PerfumeStore (
    storeID INT AUTO_INCREMENT PRIMARY KEY,
    storeName VARCHAR(100) NOT NULL,
    city VARCHAR(100),
    address VARCHAR(200),
    phone VARCHAR(50)
);

CREATE TABLE Perfume (
    perfumeID INT AUTO_INCREMENT PRIMARY KEY,
    perfumeName VARCHAR(100) NOT NULL,
    producerName VARCHAR(100) NOT NULL,
    price DECIMAL(10,2),
    quantityML INT,
    imagePath VARCHAR(255)
);

CREATE TABLE StoreInventory (
    inventoryID INT AUTO_INCREMENT PRIMARY KEY,
    storeID INT NOT NULL,
    perfumeID INT NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    available BIT NOT NULL,
    CONSTRAINT fk_inventory_store
        FOREIGN KEY (storeID) REFERENCES PerfumeStore(storeID),
    CONSTRAINT fk_inventory_perfume
        FOREIGN KEY (perfumeID) REFERENCES Perfume(perfumeID)
);