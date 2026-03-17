/*
SQLyog Community v13.2.1 (64 bit)
MySQL - 8.2.0 : Database - evidencija_uredjaja
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`evidencija_uredjaja` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `evidencija_uredjaja`;

/*Table structure for table `administrator` */

DROP TABLE IF EXISTS `administrator`;

CREATE TABLE `administrator` (
  `ID` int NOT NULL AUTO_INCREMENT,
  `KorisnickoIme` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `Lozinka` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `KorisnickoIme` (`KorisnickoIme`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `administrator` */

insert  into `administrator`(`ID`,`KorisnickoIme`,`Lozinka`) values 
(1,'a','a'),
(6,'b','b'),
(7,'c','c');

/*Table structure for table `dogadjaj` */

DROP TABLE IF EXISTS `dogadjaj`;

CREATE TABLE `dogadjaj` (
  `ID` int NOT NULL AUTO_INCREMENT,
  `Naziv` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `DatumOd` date NOT NULL,
  `DatumDo` date NOT NULL,
  `AdministratorID` int NOT NULL,
  PRIMARY KEY (`ID`),
  KEY `idx_datum` (`DatumOd`,`DatumDo`),
  KEY `AdministratorID` (`AdministratorID`),
  CONSTRAINT `dogadjaj_ibfk_1` FOREIGN KEY (`AdministratorID`) REFERENCES `administrator` (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `dogadjaj` */

insert  into `dogadjaj`(`ID`,`Naziv`,`DatumOd`,`DatumDo`,`AdministratorID`) values 
(1,'Letnji festival muzike','2024-07-15','2024-07-20',1),
(2,'Konferencija o audio tehnici','2024-09-10','2024-09-12',1),
(3,'Rok koncert na otvorenom','2024-08-05','2024-08-07',6),
(4,'Seminar o snimanju zvuka','2024-10-01','2024-10-03',6),
(16,'aewqe','2222-11-22','2222-12-22',1);

/*Table structure for table `proizvodjac` */

DROP TABLE IF EXISTS `proizvodjac`;

CREATE TABLE `proizvodjac` (
  `ID` int NOT NULL AUTO_INCREMENT,
  `Naziv` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `Naziv` (`Naziv`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `proizvodjac` */

insert  into `proizvodjac`(`ID`,`Naziv`) values 
(5,'AKG'),
(6,'Audio-Technica'),
(9,'Beyerdynamic'),
(10,'Blue'),
(8,'Neumann'),
(7,'Rode'),
(1,'Samsung'),
(4,'Sennheiser'),
(3,'Shure'),
(2,'Sony');

/*Table structure for table `tip` */

DROP TABLE IF EXISTS `tip`;

CREATE TABLE `tip` (
  `ID` int NOT NULL AUTO_INCREMENT,
  `Naziv` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `Naziv` (`Naziv`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `tip` */

insert  into `tip`(`ID`,`Naziv`) values 
(10,'Audio interfejs'),
(8,'Bubnjevi'),
(7,'Gitara'),
(9,'Klavijatura'),
(1,'Mikrofon'),
(4,'Mikser'),
(5,'Pojačalo'),
(3,'Slušalice'),
(6,'Synthesizer'),
(2,'Zvučnik');

/*Table structure for table `uredjaj` */

DROP TABLE IF EXISTS `uredjaj`;

CREATE TABLE `uredjaj` (
  `ID` int NOT NULL AUTO_INCREMENT,
  `Model` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `ProizvodjacID` int NOT NULL,
  `TipID` int NOT NULL,
  `AdministratorID` int NOT NULL,
  PRIMARY KEY (`ID`),
  KEY `ProizvodjacID` (`ProizvodjacID`),
  KEY `TipID` (`TipID`),
  KEY `idx_proizvodjac_tip` (`ProizvodjacID`,`TipID`),
  KEY `uredjaj_ibfk_3` (`AdministratorID`),
  CONSTRAINT `uredjaj_ibfk_1` FOREIGN KEY (`ProizvodjacID`) REFERENCES `proizvodjac` (`ID`) ON UPDATE CASCADE,
  CONSTRAINT `uredjaj_ibfk_2` FOREIGN KEY (`TipID`) REFERENCES `tip` (`ID`) ON UPDATE CASCADE,
  CONSTRAINT `uredjaj_ibfk_3` FOREIGN KEY (`AdministratorID`) REFERENCES `administrator` (`ID`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `uredjaj` */

insert  into `uredjaj`(`ID`,`Model`,`ProizvodjacID`,`TipID`,`AdministratorID`) values 
(1,'SM58',3,1,1),
(2,'NT1',7,1,6),
(3,'HD650',4,3,1),
(4,'AT2020',6,1,1),
(5,'C414',5,1,1),
(9,'Yeti',10,1,1),
(29,'Testttt',6,9,1);

/*Table structure for table `zaduzenje` */

DROP TABLE IF EXISTS `zaduzenje`;

CREATE TABLE `zaduzenje` (
  `ID` int NOT NULL AUTO_INCREMENT,
  `Datum` date NOT NULL,
  `DogadjajID` int NOT NULL,
  `UredjajID` int NOT NULL,
  `AdministratorID` int NOT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `DogadjajID_UredjajID` (`DogadjajID`,`UredjajID`),
  KEY `AdministratorID` (`AdministratorID`),
  KEY `DogadjajID` (`DogadjajID`),
  KEY `UredjajID` (`UredjajID`),
  CONSTRAINT `zaduzenje_ibfk_1` FOREIGN KEY (`DogadjajID`) REFERENCES `dogadjaj` (`ID`),
  CONSTRAINT `zaduzenje_ibfk_2` FOREIGN KEY (`UredjajID`) REFERENCES `uredjaj` (`ID`),
  CONSTRAINT `zaduzenje_ibfk_3` FOREIGN KEY (`AdministratorID`) REFERENCES `administrator` (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `zaduzenje` */

insert  into `zaduzenje`(`ID`,`Datum`,`DogadjajID`,`UredjajID`,`AdministratorID`) values 
(1,'2024-09-17',4,4,1),
(4,'2024-09-17',3,5,1),
(9,'2024-09-17',1,1,1),
(10,'2024-09-17',2,1,1),
(11,'2024-09-17',2,3,1),
(12,'2024-09-17',2,4,1),
(13,'2024-09-17',2,5,1),
(14,'2024-09-17',2,9,6),
(18,'2024-09-17',3,3,1),
(19,'2024-09-17',3,4,1),
(24,'2024-09-18',16,5,1),
(25,'2024-09-18',16,9,1),
(26,'2024-09-18',3,9,6),
(30,'2024-09-18',3,2,1),
(31,'2024-09-18',3,29,1);

/* Trigger structure for table `dogadjaj` */

DELIMITER $$

/*!50003 DROP TRIGGER*//*!50032 IF EXISTS */ /*!50003 `check_dogadjaj_datumi` */$$

/*!50003 CREATE */ /*!50017 DEFINER = 'root'@'localhost' */ /*!50003 TRIGGER `check_dogadjaj_datumi` BEFORE INSERT ON `dogadjaj` FOR EACH ROW BEGIN
    IF NEW.DatumOd > NEW.DatumDo THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DatumOd mora biti pre ili jednak DatumDo';
    END IF;
END */$$


DELIMITER ;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
