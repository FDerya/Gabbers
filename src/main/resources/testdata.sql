INSERT INTO `Activity` VALUES (1,'Op de boerderij',5,10,'1723CP','16',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw'),
                              (2,'Zwemmen in de Hoornse Vaart',15,30,'1234AB','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw'),
                              (3,'Bloemschikken',2,30,'1234DE','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','senioren'),
                              (4,'Kleuters koken',2,30,'1234DE','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw,senioren'),
                              (5,'Naar de manege',5,15,'9999AA','5',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','bovenbouw');


insert into Gabbers.Person values 	(1, 'TomvanB', 'MIW1',  'Tom', 'van', 'Beek', 'tom@gabbers.nl', '0612345678'),
                                     (2, 'BiancaD', 'MIW2', 'Bianca', null, 'Duijvensteijn','bianca@gabbers.nl', '0687654321'),
                                     (3, 'ElinevanT', 'MIW3', 'Eline', 'van', 'Tunen', 'eline@gabbers.nl', '0621436587'),
                                     (4, 'FatmaT', 'MIW4', 'Fatma', null, 'Tatar', 'fatma@gabbers.nl', '0678563412'),
                                     (5, 'DennisK', 'MIW5', 'Dennis', null, 'Koelemeijer', 'dennis@gabbers.nl', '0612783456');


insert into Gabbers.Participant values 	(1, '7328EB', '143', 'senioren'),
                                          (2, '3066BD', '14', 'onderbouw'),
                                          (3, '1625ET', '25a', 'bovenbouw'),
                                          (4, '3555FT', '48f', 'senioren'),
                                          (5, '1600DK', '16', 'onderbouw');

INSERT INTO `Admin` VALUES (1,'admin@gabbers.nl','admin','admin'),
                           (2,'tester@gabbers.com','fb','funcbeh'),
                           (3,'maka@gabbers.nl','mk','Feerdsredlum'),
                           (4,'miho@gabbers.org','mh','miw-team-s'),
                           (5,'gabber@gabbers.net','gabber','gabber');



insert into Gabber.Bus values ('12-PLO-45', 11, 12),
                              ('12-RTY-21', 12, 24),
                              ('13-DRT-45', 13, 12),
                              ('13-FTH-22', 14, 24),
                              ('13-JKG-45', 15, 12),
                              ('14-DFT-34', 16, 24);
