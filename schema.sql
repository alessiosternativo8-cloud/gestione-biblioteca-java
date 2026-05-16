-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: biblioteca
-- ------------------------------------------------------
-- Server version	9.2.0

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
-- Dumping data for table `autore`
--

LOCK TABLES `autore` WRITE;
/*!40000 ALTER TABLE `autore` DISABLE KEYS */;
INSERT INTO `autore` VALUES (1,'J.K. Rowling','Scrittrice britannica, nota per la saga di Harry Potter.'),(2,'Stephen King','Il re del brivido, autore di IT, Shining e Misery.'),(3,'George R.R. Martin','Scrittore fantasy, autore delle Cronache del Ghiaccio e del Fuoco.'),(4,'J.R.R. Tolkien','Filologo e accademico britannico, autore de Il Signore degli Anelli.'),(5,'Agatha Christie','La più famosa giallista della storia, creatrice di Poirot.'),(6,'Umberto Eco','Celebre scrittore, saggista e filosofo italiano.'),(7,'Dan Brown','Scrittore statunitense di thriller, noto per Il codice da Vinci.'),(8,'George Orwell','Saggista e giornalista, autore di capolavori distopici.'),(9,'Gabriel García Márquez','Scrittore colombiano, premio Nobel per la letteratura nel 1982.');
/*!40000 ALTER TABLE `autore` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `libro`
--

LOCK TABLES `libro` WRITE;
/*!40000 ALTER TABLE `libro` DISABLE KEYS */;
INSERT INTO `libro` VALUES (1,'Harry Potter e la Pietra Filosofale',1,1,'Un ragazzo scopre di essere un mago e frequenta la scuola di Hogwarts.'),(2,'Harry Potter e la Camera dei Segreti',1,1,'Il secondo anno di Harry a Hogwarts è minacciato da una misteriosa creatura.'),(3,'IT',2,1,'Un gruppo di amici affronta un mostro mutaforma che si palesa come un clown.'),(4,'Shining',2,1,'La follia isolata di uno scrittore in un hotel di montagna infestato.'),(5,'Il Trono di Spade',3,1,'Intrighi politici e lotte dinastiche nel continente di Westeros.'),(6,'Il Signore degli Anelli: La Compagnia dellAnello',4,1,'Il viaggio di Frodo per distruggere lAnello del Potere ha inizio.'),(7,'Il nome della rosa',6,4,'Un misterioso omicidio in un monastero benedettino nel 1327.'),(8,'Il codice da Vinci',7,1,'Un esperto di simbologia indaga su un omicidio allinterno del Louvre.'),(9,'1984',8,1,'Un futuro distopico dominato dal controllo totale del Grande Fratello.'),(10,'Centanni di solitudine',9,1,'La storia della dinastia Buendía nella leggendaria città di Macondo.');
/*!40000 ALTER TABLE `libro` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `prestito`
--

LOCK TABLES `prestito` WRITE;
/*!40000 ALTER TABLE `prestito` DISABLE KEYS */;
INSERT INTO `prestito` VALUES (1,3,1),(2,5,3),(3,7,9);
/*!40000 ALTER TABLE `prestito` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `utente`
--

LOCK TABLES `utente` WRITE;
/*!40000 ALTER TABLE `utente` DISABLE KEYS */;
INSERT INTO `utente` VALUES (1,'admin1','adminpass1','Alessandro Rossi','A'),(2,'admin2','adminpass2','Beatrice Bianchi','A'),(3,'mrossi','pass123','Mario Rossi','C'),(4,'gverdi','verdi456','Giuseppe Verdi','C'),(5,'l_neri','neri789','Laura Neri','C'),(6,'f_gallo','gallo321','Francesca Gallo','C'),(7,'e_bruni','bruni654','Edoardo Bruni','C'),(8,'s_costa','costa987','Silvia Costa','C'),(9,'a_fontana','fontana111','Andrea Fontana','C'),(10,'v_ferrari','ferrari222','Valentina Ferrari','C');
/*!40000 ALTER TABLE `utente` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-16 11:41:40

-- ==========================================
-- 1. POPOLAMENTO TABELLA: autore
-- ==========================================
INSERT INTO autore (id_autore, nome, biografia) VALUES
(1, 'J.K. Rowling', 'Scrittrice britannica, nota per la saga di Harry Potter.'),
(2, 'Stephen King', 'Il re del brivido, autore di IT, Shining e Misery.'),
(3, 'George R.R. Martin', 'Scrittore fantasy, autore delle Cronache del Ghiaccio e del Fuoco.'),
(4, 'J.R.R. Tolkien', 'Filologo e accademico britannico, autore de Il Signore degli Anelli.'),
(5, 'Agatha Christie', 'La più famosa giallista della storia, creatrice di Poirot.'),
(6, 'Umberto Eco', 'Celebre scrittore, saggista e filosofo italiano.'),
(7, 'Dan Brown', 'Scrittore statunitense di thriller, noto per Il codice da Vinci.'),
(8, 'George Orwell', 'Saggista e giornalista, autore di capolavori distopici.'),
(9, 'Gabriel García Márquez', 'Scrittore colombiano, premio Nobel per la letteratura nel 1982.');

-- ==========================================
-- 2. POPOLAMENTO TABELLA: libro
-- ==========================================
INSERT INTO libro (id_libro, titolo, id_autore, disponibile, trama) VALUES
(1, 'Harry Potter e la Pietra Filosofale', 1, 1, 'Un ragazzo scopre di essere un mago e frequenta la scuola di Hogwarts.'),
(2, 'Harry Potter e la Camera dei Segreti', 1, 1, 'Il secondo anno di Harry a Hogwarts è minacciato da una misteriosa creatura.'),
(3, 'IT', 2, 1, 'Un gruppo di amici affronta un mostro mutaforma che si palesa come un clown.'),
(4, 'Shining', 2, 1, 'La follia isolata di uno scrittore in un hotel di montagna infestato.'),
(5, 'Il Trono di Spade', 3, 1, 'Intrighi politici e lotte dinastiche nel continente di Westeros.'),
(6, 'Il Signore degli Anelli: La Compagnia dellAnello', 4, 1, 'Il viaggio di Frodo per distruggere lAnello del Potere ha inizio.'),
(7, 'Il nome della rosa', 6, 1, 'Un misterioso omicidio in un monastero benedettino nel 1327.'),
(8, 'Il codice da Vinci', 7, 1, 'Un esperto di simbologia indaga su un omicidio allinterno del Louvre.'),
(9, '1984', 8, 1, 'Un futuro distopico dominato dal controllo totale del Grande Fratello.'),
(10, 'Centanni di solitudine', 9, 1, 'La storia della dinastia Buendía nella leggendaria città di Macondo.');

-- ==========================================
-- 3. POPOLAMENTO TABELLA: utente
-- ==========================================
-- Ruolo: 'A' per Amministratore, 'C' per Cliente
INSERT INTO utente (id_utente, username, password, nome, ruolo) VALUES
(1, 'admin1', 'adminpass1', 'Alessandro Rossi', 'A'),
(2, 'admin2', 'adminpass2', 'Beatrice Bianchi', 'A'),
(3, 'mrossi', 'pass123', 'Mario Rossi', 'C'),
(4, 'gverdi', 'verdi456', 'Giuseppe Verdi', 'C'),
(5, 'l_neri', 'neri789', 'Laura Neri', 'C'),
(6, 'f_gallo', 'gallo321', 'Francesca Gallo', 'C'),
(7, 'e_bruni', 'bruni654', 'Edoardo Bruni', 'C'),
(8, 's_costa', 'costa987', 'Silvia Costa', 'C'),
(9, 'a_fontana', 'fontana111', 'Andrea Fontana', 'C'),
(10, 'v_ferrari', 'ferrari222', 'Valentina Ferrari', 'C');

-- ==========================================
-- 4. POPOLAMENTO TABELLA: prestito
-- ==========================================
INSERT INTO prestito (id_prestito, id_utente, id_libro) VALUES
(1, 3, 1),  -- Mario Rossi ha preso in prestito Harry Potter 1
(2, 5, 3),  -- Laura Neri ha preso in prestito IT
(3, 7, 9);  -- Edoardo Bruni ha preso in prestito 1984
