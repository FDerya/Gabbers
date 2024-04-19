INSERT INTO `Activity` VALUES (1,'Op de boerderij',5,10,'1723CP','16',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw'),
                              (2,'Zwemmen in de Hoornse Vaart',15,30,'1234AB','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw'),
                              (3,'Bloemschikken',2,30,'1234DE','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','senioren'),
                              (4,'Kleuters koken',2,30,'1234DE','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw,senioren'),
                              (5,'Naar de manege',5,15,'9999AA','5',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','bovenbouw');

insert into Gabbers.Person values 	(101, "TomvanB", "MIW1", "Tom", "van", "Beek", "tom@gabbers.nl", "0612345678"),
                                     (102, "BiancaD", "MIW2", "Bianca", null, "Duijvensteijn", "bianca@gabbers.nl", "0687654321"),
                                     (103, "ElinevanT", "MIW3", "Eline", "van", "Tunen", "eline@gabbers.nl", "0621436587"),
                                     (104, "FatmaT", "MIW4", "Fatma", null, "Tatar", "fatma@gabbers.nl", "0678563412"),
                                     (105, "DennisK", "MIW5", "Dennis", null, "Koelemeijer", "dennis@gabbers.nl", "0612783456");

insert into Gabbers.Participant values 	(101, "7325TB", "1143", "senioren"),
                                          (102, "3066BD", "14", "onderbouw"),
                                          (103, "1625ET", "25a", "bovenbouw"),
                                          (104, "3555FT", "48f", "senioren"),
                                          (105, "1600DK", "16", "onderbouw");



insert into Gabber.Bus values ("12-PLO-45", 1, 12),
                              ("12-RTY-21", 2, 24),
                              ("13-DRT-45",3,12),
                              ("13-FTH-22", 4, 24),
                              ("13-JKG-45", 5, 12),
                              ("14-DFT-34", 6, 24);