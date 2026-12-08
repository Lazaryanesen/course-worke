
USE BizVoyageDB;
GO

IF OBJECT_ID('dbo.Hotels', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.Hotels (
        HotelID INT IDENTITY(1,1) PRIMARY KEY,
        HotelName VARCHAR(100) NOT NULL,
        City VARCHAR(50) NOT NULL,
        Country VARCHAR(50) NOT NULL,
        PricePerNight DECIMAL(10,2),
        StarRating INT,
        HasMeetingRoom BIT,
        HasCoworking BIT
    );
END
GO

IF NOT EXISTS (
    SELECT 1 FROM dbo.Hotels
    WHERE HotelName = 'Business Hotel Rome'
)
BEGIN
    INSERT INTO dbo.Hotels
    VALUES ('Business Hotel Rome', 'Rome', 'Italy', 180, 5, 1, 1);
END
GO

IF NOT EXISTS (
    SELECT 1 FROM dbo.Hotels
    WHERE HotelName = 'Paris Executive Hotel'
)
BEGIN
    INSERT INTO dbo.Hotels
    VALUES ('Paris Executive Hotel', 'Paris', 'France', 220, 5, 1, 0);
END
GO

IF NOT EXISTS (
    SELECT 1 FROM dbo.Hotels
    WHERE HotelName = 'Sofia Business Hotel'
)
BEGIN
    INSERT INTO dbo.Hotels
    VALUES ('Sofia Business Hotel', 'Sofia', 'Bulgaria', 110, 4, 1, 1);
END
GO

IF NOT EXISTS (
    SELECT 1 FROM dbo.Hotels
    WHERE HotelName = 'Istanbul Grand Hotel'
)
BEGIN
    INSERT INTO dbo.Hotels
    VALUES ('Istanbul Grand Hotel', 'Istanbul', 'Türkiye', 150, 5, 1, 1);
END
GO

SELECT * FROM dbo.Hotels;
GO
