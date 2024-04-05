-- MySQL dump 10.13  Distrib 8.0.34, for Win64 (x86_64)
--
-- Host: localhost    Database: gabbers
-- ------------------------------------------------------
-- Server version	8.0.34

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
-- Table structure for table `activity`
--

DROP TABLE IF EXISTS `activity`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `activity` (
  `idActivity` int NOT NULL,
  `activityName` varchar(45) NOT NULL,
  `minimumParticipants` int NOT NULL,
  `maximumParticipants` int NOT NULL,
  `location` varchar(45) NOT NULL,
  `price` double DEFAULT NULL,
  `startActivity` datetime NOT NULL,
  `endActivity` datetime NOT NULL,
  `ageCategory` set('onderbouw','bovenbouw','senioren') NOT NULL,
  PRIMARY KEY (`idActivity`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin` (
  `idAdmin` int NOT NULL,
  `email` varchar(45) NOT NULL,
  `username` varchar(45) NOT NULL,
  `password` varchar(45) NOT NULL,
  PRIMARY KEY (`idAdmin`),
  UNIQUE KEY `username_UNIQUE` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `bus`
--

DROP TABLE IF EXISTS `bus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bus` (
  `numberPlateBus` varchar(10) NOT NULL,
  `idPerson` int NOT NULL,
  `capacity` int NOT NULL,
  PRIMARY KEY (`numberPlateBus`),
  UNIQUE KEY `numberPlateBus_UNIQUE` (`numberPlateBus`),
  KEY `verzinzelf2_idx` (`idPerson`),
  CONSTRAINT `verzinzelf2` FOREIGN KEY (`idPerson`) REFERENCES `driver` (`idPerson`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='			';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `conversation`
--

DROP TABLE IF EXISTS `conversation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `conversation` (
  `idConversation` int NOT NULL,
  `idPerson` int NOT NULL,
  `idAdmin` int NOT NULL,
  `timeStamp` timestamp(6) NOT NULL,
  `message` varchar(450) NOT NULL,
  `response` varchar(450) NOT NULL,
  PRIMARY KEY (`idConversation`),
  KEY `verzinzelf5_idx` (`idPerson`),
  KEY `verzinzelf6_idx` (`idAdmin`),
  CONSTRAINT `verzinzelf5` FOREIGN KEY (`idPerson`) REFERENCES `admin` (`idAdmin`),
  CONSTRAINT `verzinzelf6` FOREIGN KEY (`idAdmin`) REFERENCES `person` (`idPerson`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `driver`
--

DROP TABLE IF EXISTS `driver`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `driver` (
  `idPerson` int NOT NULL,
  `licence` tinyint NOT NULL,
  `availabilityMonday` tinyint NOT NULL,
  `availabilityTuesday` tinyint NOT NULL,
  `availabilityWednesday` tinyint NOT NULL,
  `availabilityThursday` tinyint NOT NULL,
  `availabilityFriday` tinyint NOT NULL,
  PRIMARY KEY (`idPerson`),
  KEY `verzinzelf1_idx` (`idPerson`),
  CONSTRAINT `verzinzelf1` FOREIGN KEY (`idPerson`) REFERENCES `person` (`idPerson`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `participant`
--

DROP TABLE IF EXISTS `participant`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `participant` (
  `idPerson` int NOT NULL,
  `zipCode` varchar(6) NOT NULL,
  `ageCategory` set('onderbouw','bovenbouw','senioren') NOT NULL,
  PRIMARY KEY (`idPerson`),
  KEY `verzinzelf_idx` (`idPerson`),
  CONSTRAINT `verzinzelf` FOREIGN KEY (`idPerson`) REFERENCES `person` (`idPerson`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='			';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `person`
--

DROP TABLE IF EXISTS `person`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `person` (
  `idPerson` int NOT NULL AUTO_INCREMENT,
  `username` varchar(15) NOT NULL,
  `password` varchar(15) NOT NULL,
  `firstName` varchar(45) NOT NULL,
  `prefix` varchar(10) DEFAULT NULL,
  `surname` varchar(45) NOT NULL,
  `email` varchar(45) NOT NULL,
  `phoneNumber` varchar(10) NOT NULL,
  PRIMARY KEY (`idPerson`),
  UNIQUE KEY `Username_UNIQUE` (`username`),
  UNIQUE KEY `Email_UNIQUE` (`email`),
  UNIQUE KEY `idPerson_UNIQUE` (`idPerson`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `workshop`
--

DROP TABLE IF EXISTS `workshop`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `workshop` (
  `idPerson` int NOT NULL,
  `idActivity` int NOT NULL,
  PRIMARY KEY (`idPerson`,`idActivity`),
  KEY `verzinzelf4_idx` (`idActivity`),
  KEY `verzinzelf3_idx` (`idPerson`),
  CONSTRAINT `verzinzelf3` FOREIGN KEY (`idPerson`) REFERENCES `participant` (`idPerson`),
  CONSTRAINT `verzinzelf4` FOREIGN KEY (`idActivity`) REFERENCES `activity` (`idActivity`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-04-05 15:08:47
