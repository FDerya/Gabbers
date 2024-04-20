CREATE DATABASE IF NOT EXISTS `Gabbers`;
USE `Gabbers`;
--
-- Table structure for table `Activity`
--

DROP TABLE IF EXISTS `Activity`;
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
);

--
-- Table structure for table `Person`
--

DROP TABLE IF EXISTS `Person`;
CREATE TABLE `Person` (
                          `idPerson` int NOT NULL AUTO_INCREMENT,
                          `username` varchar(45) NOT NULL,
                          `hash` varchar(255) NOT NULL,
                          `salt` varchar(255) NOT NULL,
                          `firstName` varchar(45) NOT NULL,
                          `prefix` varchar(10) DEFAULT NULL,
                          `surname` varchar(45) NOT NULL,
                          `email` varchar(45) NOT NULL,
                          `phoneNumber` varchar(10) NOT NULL,
                          PRIMARY KEY (`idPerson`),
                          UNIQUE KEY `Username_UNIQUE` (`username`),
                          UNIQUE KEY `Email_UNIQUE` (`email`),
                          UNIQUE KEY `idPerson_UNIQUE` (`idPerson`)
);

--
-- Table structure for table `Driver`
--

DROP TABLE IF EXISTS `Driver`;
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
);

--
-- Table structure for table `Admin`
--

DROP TABLE IF EXISTS `Admin`;
CREATE TABLE `Admin` (
                         `idAdmin` int NOT NULL AUTO_INCREMENT,
                         `email` varchar(45) NOT NULL,
                         `username` varchar(45) NOT NULL,
                         `hash` varchar(45) NOT NULL,
                         `salt` varchar(45) NOT NULL,
                         PRIMARY KEY (`idAdmin`),
                         UNIQUE KEY `username_UNIQUE` (`username`)
);

--
-- Table structure for table `Bus`
--

DROP TABLE IF EXISTS `Bus`;
CREATE TABLE `Bus` (
                       `numberPlateBus` varchar(10) NOT NULL,
                       `idPerson` int NOT NULL,
                       `capacity` int NOT NULL,
                       PRIMARY KEY (`numberPlateBus`),
                       UNIQUE KEY `numberPlateBus_UNIQUE` (`numberPlateBus`),
                       KEY `verzinzelf2_idx` (`idPerson`),
                       CONSTRAINT `verzinzelf2` FOREIGN KEY (`idPerson`) REFERENCES `Driver` (`idPerson`)
);

--
-- Table structure for table `Participant`
--

DROP TABLE IF EXISTS `Participant`;
CREATE TABLE `Participant` (
                               `idPerson` int NOT NULL,
                               `zipCode` varchar(6) NOT NULL,
                               `houseNumber` varchar(45) NOT NULL,
                               `ageCategory` set('onderbouw','bovenbouw','senioren') NOT NULL,
                               PRIMARY KEY (`idPerson`),
                               KEY `verzinzelf_idx` (`idPerson`),
                               CONSTRAINT `verzinzelf` FOREIGN KEY (`idPerson`) REFERENCES `Person` (`idPerson`)
);

--
-- Table structure for table `Workshop`
--

DROP TABLE IF EXISTS `Workshop`;
CREATE TABLE `Workshop` (
                            `idPerson` int NOT NULL,
                            `idActivity` int NOT NULL,
                            PRIMARY KEY (`idPerson`,`idActivity`),
                            KEY `verzinzelf4_idx` (`idActivity`),
                            KEY `verzinzelf3_idx` (`idPerson`),
                            CONSTRAINT `verzinzelf3` FOREIGN KEY (`idPerson`) REFERENCES `Participant` (`idPerson`),
                            CONSTRAINT `verzinzelf4` FOREIGN KEY (`idActivity`) REFERENCES `Activity` (`idActivity`)
);

--
-- Table structure for table `Conversation`
--

DROP TABLE IF EXISTS `Conversation`;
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
);

