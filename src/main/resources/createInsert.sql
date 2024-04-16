CREATE DATABASE  IF NOT EXISTS `Gabbers` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `Gabbers`;
-- MySQL dump 10.13  Distrib 8.0.34, for macos13 (x86_64)
--
-- Host: miw-team-3.nl    Database: Gabbers
-- ------------------------------------------------------
-- Server version	8.0.36-0ubuntu0.22.04.1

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
-- Table structure for table `Activity`
--

DROP TABLE IF EXISTS `Activity`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Activity` (
                            `idActivity` int NOT NULL AUTO_INCREMENT,
                            `activityName` varchar(45) NOT NULL,
                            `minimumParticipants` int NOT NULL,
                            `maximumParticipants` int NOT NULL,
                            `zipcode` varchar(45) NOT NULL,
                            `houseNumber` varchar(45) NOT NULL,
                            `price` double DEFAULT NULL,
                            `startActivity` datetime NOT NULL,
                            `endActivity` datetime NOT NULL,
                            `ageCategory` set('onderbouw','bovenbouw','senioren') NOT NULL,
                            PRIMARY KEY (`idActivity`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Person`
--

DROP TABLE IF EXISTS `Person`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Person` (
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
-- Table structure for table `Driver`
--

DROP TABLE IF EXISTS `Driver`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Driver` (
                          `idPerson` int NOT NULL,
                          `licence` tinyint NOT NULL,
                          `availabilityMonday` tinyint NOT NULL,
                          `availabilityTuesday` tinyint NOT NULL,
                          `availabilityWednesday` tinyint NOT NULL,
                          `availabilityThursday` tinyint NOT NULL,
                          `availabilityFriday` tinyint NOT NULL,
                          PRIMARY KEY (`idPerson`),
                          KEY `verzinzelf1_idx` (`idPerson`),
                          CONSTRAINT `verzinzelf1` FOREIGN KEY (`idPerson`) REFERENCES `Person` (`idPerson`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Admin`
--

DROP TABLE IF EXISTS `Admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Admin` (
                         `idAdmin` int NOT NULL,
                         `email` varchar(45) NOT NULL,
                         `username` varchar(45) NOT NULL,
                         `password` varchar(45) NOT NULL,
                         PRIMARY KEY (`idAdmin`),
                         UNIQUE KEY `username_UNIQUE` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Bus`
--

DROP TABLE IF EXISTS `Bus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Bus` (
                       `numberPlateBus` varchar(10) NOT NULL,
                       `idPerson` int NOT NULL,
                       `capacity` int NOT NULL,
                       PRIMARY KEY (`numberPlateBus`),
                       UNIQUE KEY `numberPlateBus_UNIQUE` (`numberPlateBus`),
                       KEY `verzinzelf2_idx` (`idPerson`),
                       CONSTRAINT `verzinzelf2` FOREIGN KEY (`idPerson`) REFERENCES `Driver` (`idPerson`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='			';
/*!40101 SET character_set_client = @saved_cs_client */;




--
-- Table structure for table `Participant`
--

DROP TABLE IF EXISTS `Participant`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Participant` (
                               `idPerson` int NOT NULL,
                               `zipCode` varchar(6) NOT NULL,
                               `ageCategory` set('onderbouw','bovenbouw','senioren') NOT NULL,
                               PRIMARY KEY (`idPerson`),
                               KEY `verzinzelf_idx` (`idPerson`),
                               CONSTRAINT `verzinzelf` FOREIGN KEY (`idPerson`) REFERENCES `Person` (`idPerson`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='			';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Workshop`
--

DROP TABLE IF EXISTS `Workshop`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Workshop` (
                            `idPerson` int NOT NULL,
                            `idActivity` int NOT NULL,
                            PRIMARY KEY (`idPerson`,`idActivity`),
                            KEY `verzinzelf4_idx` (`idActivity`),
                            KEY `verzinzelf3_idx` (`idPerson`),
                            CONSTRAINT `verzinzelf3` FOREIGN KEY (`idPerson`) REFERENCES `Participant` (`idPerson`),
                            CONSTRAINT `verzinzelf4` FOREIGN KEY (`idActivity`) REFERENCES `Activity` (`idActivity`)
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

--
-- Table structure for table `Conversation`
--

DROP TABLE IF EXISTS `Conversation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Conversation` (
                                `idConversation` int NOT NULL AUTO_INCREMENT,
                                `idPerson` int NOT NULL,
                                `idAdmin` int NOT NULL,
                                `timeStamp` timestamp(6) NOT NULL,
                                `message` varchar(450) NOT NULL,
                                `response` varchar(450) NOT NULL,
                                PRIMARY KEY (`idConversation`),
                                KEY `verzinzelf5_idx` (`idPerson`),
                                KEY `verzinzelf6_idx` (`idAdmin`),
                                CONSTRAINT `verzinzelf5` FOREIGN KEY (`idAdmin`) REFERENCES `Admin` (`idAdmin`),
                                CONSTRAINT `verzinzelf6` FOREIGN KEY (`idPerson`) REFERENCES `Person` (`idPerson`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;


-- Dump completed on 2024-04-05 19:16:06
