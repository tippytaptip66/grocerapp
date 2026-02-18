CREATE DATABASE  IF NOT EXISTS `grocerapp` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `grocerapp`;
-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: grocerapp
-- ------------------------------------------------------
-- Server version	8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `transaction_items`
--

DROP TABLE IF EXISTS `transaction_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `transaction_items` (
  `item_id` int NOT NULL AUTO_INCREMENT,
  `transaction_id` int NOT NULL,
  `item_name` varchar(100) NOT NULL,
  `item_price` decimal(10,2) NOT NULL,
  `quantity` int NOT NULL,
  `line_total` decimal(10,2) NOT NULL,
  PRIMARY KEY (`item_id`),
  KEY `transaction_id` (`transaction_id`),
  CONSTRAINT `transaction_items_ibfk_1` FOREIGN KEY (`transaction_id`) REFERENCES `transactions` (`transaction_id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=74 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `transaction_items`
--

LOCK TABLES `transaction_items` WRITE;
/*!40000 ALTER TABLE `transaction_items` DISABLE KEYS */;
INSERT INTO `transaction_items` VALUES (1,1,'Item 1',950.00,1,950.00),(2,1,'Item 2',399.00,1,399.00),(3,1,'Item 3',250.50,2,501.00),(4,1,'Item 4',89.90,3,269.70),(5,2,'Item 1',950.00,1,950.00),(6,2,'Item 2',399.00,1,399.00),(7,2,'Item 3',250.50,1,250.50),(8,2,'Item 4',89.90,2,179.80),(9,3,'Item 2',399.00,1,399.00),(10,3,'Item 4',89.90,4,359.60),(11,4,'Item 3',250.50,1,250.50),(12,5,'Pastry',950.00,3,2850.00),(13,5,'Beverages',399.00,7,2793.00),(14,5,'Vegetables',250.50,2,501.00),(15,5,'Dairy',89.90,1,89.90),(16,6,'Soda',25.00,1,25.00),(17,7,'Soda',25.00,1,25.00),(18,8,'Bananas',60.00,6,360.00),(19,8,'Soda',25.00,5,125.00),(20,9,'Item 1',950.00,4,3800.00),(21,10,'Item 1',950.00,6,5700.00),(22,10,'Item 3',250.50,26,6513.00),(23,10,'Item 4',89.90,1,89.90),(24,11,'Milk',50.00,1,50.00),(25,11,'Bread',35.00,1,35.00),(26,11,'Apple',20.00,1,20.00),(27,11,'Chicken',75.00,4,300.00),(28,12,'Item 1',950.00,1,950.00),(29,12,'Item 2',399.00,1,399.00),(30,12,'Item 3',250.50,1,250.50),(31,12,'Item 4',89.90,1,89.90),(32,13,'Watermelon',950.00,2,1900.00),(33,13,'Almond Milk',399.00,3,1197.00),(34,13,'Detergent',250.50,2,501.00),(35,13,'Meat',89.90,2,179.80),(36,14,'Watermelon',950.00,2,1900.00),(37,14,'Almond Milk',399.00,2,798.00),(38,14,'Detergent',250.50,1,250.50),(39,14,'Meat',89.90,1,89.90),(40,15,'Watermelon',950.00,1,950.00),(41,15,'Almond Milk',399.00,1,399.00),(42,15,'Meat',89.90,1,89.90),(43,16,'Watermelon',950.00,1,950.00),(44,16,'Almond Milk',399.00,1,399.00),(45,16,'Detergent',250.50,1,250.50),(46,16,'Meat',89.90,1,89.90),(47,17,'Watermelon',950.00,1,950.00),(48,17,'Almond Milk',399.00,1,399.00),(49,17,'Detergent',250.50,1,250.50),(50,17,'Meat',89.90,3,269.70),(51,18,'Watermelon',950.00,90,85500.00),(52,19,'Watermelon',950.00,3,2850.00),(53,19,'Almond Milk',399.00,3,1197.00),(54,19,'Detergent',250.50,3,751.50),(55,19,'Meat',89.90,1,89.90),(56,20,'Watermelon',950.00,3,2850.00),(57,20,'Almond Milk',399.00,1,399.00),(58,20,'Detergent',250.50,3,751.50),(59,20,'Meat',89.90,1,89.90),(60,21,'Watermelon',950.00,2,1900.00),(61,21,'Almond Milk',399.00,1,399.00),(62,21,'Detergent',250.50,4,1002.00),(63,21,'Meat',89.90,3,269.70),(64,22,'Watermelon',950.00,3,2850.00),(65,22,'Almond Milk',399.00,2,798.00),(66,22,'Detergent',250.50,1,250.50),(67,22,'Meat',89.90,5,449.50),(68,23,'Almond Milk',399.00,2,798.00),(69,23,'Meat',89.90,3,269.70),(70,24,'Watermelon',950.00,5,4750.00),(71,24,'Almond Milk',399.00,4,1596.00),(72,24,'Detergent',250.50,1,250.50),(73,24,'Meat',89.90,2,179.80);
/*!40000 ALTER TABLE `transaction_items` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-02-18 17:53:08
