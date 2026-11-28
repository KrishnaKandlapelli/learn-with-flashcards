-- MySQL dump 10.13  Distrib 9.4.0, for macos15 (arm64)
--
-- Host: localhost    Database: flashcards_db
-- ------------------------------------------------------
-- Server version	9.4.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `flashcards_db`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `flashcards_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `flashcards_db`;

--
-- Table structure for table `tblFlashcard`
--

DROP TABLE IF EXISTS `tblFlashcard`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblFlashcard` (
  `id` int NOT NULL AUTO_INCREMENT,
  `question` text NOT NULL,
  `answer` varchar(255) NOT NULL,
  `code_snippet` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=321 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblFlashcard`
--

LOCK TABLES `tblFlashcard` WRITE;
/*!40000 ALTER TABLE `tblFlashcard` DISABLE KEYS */;
INSERT INTO `tblFlashcard` VALUES (262,'why is this code wrong?','Integer variables cannot store String values','int x = \"10000\";'),(263,'What does a String variable store?','Text',''),(265,'why is this code wrong?','Integer variables cannot store String values','int x = \"10000\";'),(266,'What does a String variable store?','Text',''),(267,'What does result equal to?','1','int result = 10 % 3;'),(268,'What is the value of score?','11','int score = 10;\nscore++;'),(269,'What is the value of y?','5','int x = 5;\nint y = x++;'),(270,'What is the value of b?','8','int a = 7;\nint b = ++a;'),(271,'What is the value of d?','2.0','double d = 10 / 4;'),(272,'What is the value of d?','2.5','double d = 10.0 / 4;'),(273,'What is the boolean value?','false','boolean b = (5 > 3) && (2 < 1);'),(274,'What is the boolean value?','true','boolean b = (5 > 3) || (2 < 1);'),(275,'What is the final value of x?','15','int x = 10;\nx += 5;'),(276,'What is the length of the string?','4','String s = \"Java\";\nint len = s.length();'),(277,'What is the value of c?','\'e\'','char c = \"Hello\".charAt(1);'),(278,'What is the value of x after casting?','5','int x = (int) 5.9;'),(279,'What is the result of string concatenation?','\"Hi5\"','String s = \"Hi\" + 5;'),(280,'What is the result of the expression?','11','int x = 5 * 2 + 1;'),(281,'What is the result of the expression?','15','int x = 5 * (2 + 1);'),(282,'What is the boolean result?','false','boolean b = !true;'),(283,'What is the boolean result?','true','int x = 10;\nboolean res = (x == 10);'),(284,'Will this code compile?','No (needs \'f\')','float f = 3.5;'),(285,'What is the char value?','\'A\'','char c = 65;'),(286,'What is the value of t?','\"11\"','String t = \"1\" + \"1\";'),(287,'What is the value of h?','10','int h = Integer.parseInt(\"10\");'),(288,'What is the boolean result?','true','boolean test = !(5 > 10);'),(289,'What is the value of a?','20','int a = 10; int b = 20;\na = b;'),(290,'What is the result?','ArithmeticException','int x = 10 / 0;'),(291,'What is the value of x?','6','int x = 5;\nx = x + 1;'),(292,'What is the boolean result?','true','boolean x = (5 == 5.0);'),(293,'What is the length?','0','String empty = \"\";\nempty.length();'),(294,'What is the result?','5','int res = 100 / 10 / 2;'),(295,'What is the result?','14','int res = 2 + 3 * 4;'),(296,'What is the boolean result (XOR)?','false','boolean x = true ^ true;'),(297,'What is the result of Math.abs?','5','int x = -5;\nMath.abs(x);'),(298,'What is the value of x?','65','int x = (int) \'A\';'),(299,'What is the value of x?','5.0','double x = 5;'),(300,'What is the result of trim()?','\"Space\"','String s = \"Space \";\ns.trim();'),(301,'What does this represent?','double quote','char c = \'\\\"\';'),(302,'What is the decimal value of 0b101?','5','int x = 0b101;'),(303,'What is the decimal value of 0x0F?','15','int x = 0x0F;'),(304,'What is the value of x?','20','int x = 10;\nx += x;'),(305,'What is the result?','NullPointerException','String s = null;\ns.length();'),(306,'What is the boolean result (short circuit)?','false','boolean x = (false && (5/0 == 0));'),(307,'What is the boolean result (short circuit)?','true','boolean x = (true || (5/0 == 0));'),(308,'What is the value of x?','1','int x = \'b\' - \'a\';'),(309,'What is the result?','\"ABC\"','String s = \"abc\";\ns.toUpperCase();'),(310,'What is the value of x?','20','int x = (1 > 2) ? 10 : 20;'),(311,'What is the boolean value?','true','boolean b = (10 >= 10);'),(312,'What is the result of 7 / 2?','3','int x = 7 / 2;'),(313,'What is the value of x?','0','int x = 5 % 5;'),(314,'What is the value of y?','10','int x = 10;\nint y = (x = 10);'),(315,'What is the value of s?','\"\"','String s = \"Java\".substring(4);'),(316,'What is the result?','true','boolean b = !false && true;'),(318,'What does RAM stand for and what is its purpose?','aa',''),(319,'What is the smallest unit of data in a computer?','dd',''),(320,'What is wrong in this code?','dd','');
/*!40000 ALTER TABLE `tblFlashcard` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tblSetContents`
--

DROP TABLE IF EXISTS `tblSetContents`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblSetContents` (
  `set_id` int NOT NULL,
  `flashcard_id` int NOT NULL,
  PRIMARY KEY (`set_id`,`flashcard_id`),
  KEY `fk_content_card` (`flashcard_id`),
  CONSTRAINT `fk_content_card` FOREIGN KEY (`flashcard_id`) REFERENCES `tblFlashcard` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_content_set` FOREIGN KEY (`set_id`) REFERENCES `tblStudySets` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_set_deletion` FOREIGN KEY (`set_id`) REFERENCES `tblStudySets` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblSetContents`
--

LOCK TABLES `tblSetContents` WRITE;
/*!40000 ALTER TABLE `tblSetContents` DISABLE KEYS */;
INSERT INTO `tblSetContents` VALUES (55,262),(55,263),(59,265),(59,266),(60,267),(60,268),(60,269),(60,270),(60,271),(60,272),(60,273),(60,274),(60,275),(60,276),(60,277),(60,278),(60,279),(60,280),(60,281),(60,282),(60,283),(60,284),(60,285),(60,286),(60,287),(60,288),(60,289),(60,290),(60,291),(60,292),(60,293),(60,294),(60,295),(60,296),(60,297),(60,298),(60,299),(60,300),(60,301),(60,302),(60,303),(60,304),(60,305),(60,306),(60,307),(60,308),(60,309),(60,310),(60,311),(60,312),(60,313),(60,314),(60,315),(60,316),(61,318),(61,319),(61,320);
/*!40000 ALTER TABLE `tblSetContents` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tblStudySets`
--

DROP TABLE IF EXISTS `tblStudySets`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblStudySets` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `set_name` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `user_set_unique` (`user_id`,`set_name`)
) ENGINE=InnoDB AUTO_INCREMENT=62 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblStudySets`
--

LOCK TABLES `tblStudySets` WRITE;
/*!40000 ALTER TABLE `tblStudySets` DISABLE KEYS */;
INSERT INTO `tblStudySets` VALUES (61,1,'MyTestSet'),(55,1,'TestSet'),(59,1,'TestSet (Imported)'),(60,1,'Variables & Operations (Extreme Test Set) (Imported)');
/*!40000 ALTER TABLE `tblStudySets` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-02-25  8:46:24
