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
-- Table structure for table `sales_summary`
--

DROP TABLE IF EXISTS `sales_summary`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sales_summary` (
  `summary_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `cashier_name` varchar(100) NOT NULL,
  `session_date` date NOT NULL,
  `logout_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `total_orders` int NOT NULL,
  `total_subtotal` decimal(10,2) NOT NULL,
  `total_vat` decimal(10,2) NOT NULL,
  `total_discounts` decimal(10,2) NOT NULL,
  `total_sales` decimal(10,2) NOT NULL,
  PRIMARY KEY (`summary_id`),
  KEY `user_id` (`user_id`),
  KEY `idx_summary_date` (`session_date`),
  CONSTRAINT `sales_summary_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=40 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sales_summary`
--

LOCK TABLES `sales_summary` WRITE;
/*!40000 ALTER TABLE `sales_summary` DISABLE KEYS */;
INSERT INTO `sales_summary` VALUES (3,5,'john','2025-11-30','2025-11-30 09:07:45',2,2265.98,271.92,0.00,2537.90),(32,49,'mer','2025-12-02','2025-12-02 12:32:46',0,0.00,0.00,0.00,0.00),(33,50,'mer','2025-12-02','2025-12-02 20:19:45',0,0.00,0.00,0.00,0.00),(34,51,'mer','2025-12-02','2025-12-02 23:58:02',0,0.00,0.00,0.00,0.00),(35,58,'john','2025-12-04','2025-12-04 19:03:53',0,0.00,0.00,0.00,0.00),(36,60,'mer','2025-12-04','2025-12-04 19:47:39',1,1508.39,181.01,0.00,1689.40),(37,86,'mer','2025-12-04','2025-12-04 21:53:39',0,0.00,0.00,0.00,0.00),(38,97,'Onix','2025-12-04','2025-12-04 23:02:36',1,1668.93,200.27,0.00,1869.20),(39,121,'Mark','2025-12-05','2025-12-05 22:18:00',2,7070.27,382.58,582.32,6870.52);
/*!40000 ALTER TABLE `sales_summary` ENABLE KEYS */;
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
