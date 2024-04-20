USE Gabbers;

INSERT INTO `Activity` VALUES       (1,'Op de boerderij',5,10,'1723CP','16',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw'),
                                    (2,'Zwemmen in de Hoornse Vaart',15,30,'1234AB','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw'),
                                    (3,'Bloemschikken',2,30,'1234DE','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','senioren'),
                                    (4,'Kleuters koken',2,30,'1234DE','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw,senioren'),
                                    (5,'Naar de manege',5,15,'9999AA','5',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','bovenbouw');

INSERT INTO `Person` VALUES      	(101, 'TomvanB', 'MIW1', 'hoi', 'Tom', 'van', 'Beek', 'tom@gabbers.nl', '0612345678'),
                                    (102, 'BiancaD', 'MIW2', 'hoi','Bianca', null, 'Duijvensteijn', 'bianca@gabbers.nl', '0687654321'),
                                    (103, 'ElinevanT', 'MIW3','hoi', 'Eline', 'van', 'Tunen', 'eline@gabbers.nl', '0621436587'),
                                    (104, 'FatmaT', 'MIW4', 'hoi','Fatma', null, 'Tatar', 'fatma@gabbers.nl', '0678563412'),
                                    (105, 'DennisK', 'MIW5', 'hoi','Dennis', null, 'Koelemeijer', 'dennis@gabbers.nl', '0612783456'),
                                    (200, 'LunaMagic', 'Sterren123!', 'hoi', 'Luna', '', 'van Dijk', 'luna.magic@email.nl', '0612345678'),
                                    (201, 'Skywalker23', 'TheForce456!', 'hoi','Luke', '', 'de Boer', 'luke.skywalker@email.nl', '0623456789'),
                                    (202, 'AureliaAqua', 'Ocean789!', 'hoi','Aurelia', 'van den', 'Berg', 'aurelia.aqua@email.nl', '0634567890'),
                                    (203, 'PhoenixFire', 'Blaze432!', 'hoi','Phoenix', 'van der', 'Linden', 'phoenix.fire@email.nl', '0645678901'),
                                    (204, 'ZephyrWind', 'Breeze987!', 'hoi', 'Zephyr', 'van', 'Leeuwen', 'zephyr.wind@email.nl', '0656789012');

INSERT INTO Driver VALUES           (200, 1, 1, 1, 0, 0, 1),
                                    (201, 1, 1, 1, 0, 1, 1),
                                    (202, 1, 1, 1, 1, 1, 1),
                                    (203, 1, 1, 0, 1, 1, 1),
                                    (204, 1, 1, 1, 1, 0, 1);

INSERT INTO Participant VALUES   	(101, '7325TB', '1143', 'senioren'),
                                    (102, '3066BD', '14', 'onderbouw'),
                                    (103, '1625ET', '25a', 'bovenbouw'),
                                    (104, '3555FT', '48f', 'senioren'),
                                    (105, '1600DK', '16', 'onderbouw');

INSERT INTO Bus VALUES              ('12-PLO-45', 200, 12),
                                    ('12-RTY-21', 201, 24),
                                    ('13-DRT-45', 202,12),
                                    ('13-FTH-22', 203, 24),
                                    ('13-JKG-45', 204, 12);

INSERT INTO Admin  VALUES           (1,'admin@gabbers.nl','admin','admin', 'hoi'),
                                    (2,'tester@gabbers.com','fb','funcbeh', 'hoi'),
                                    (3,'maka@gabbers.nl','mk','Feerdsredlum', 'hoi'),
                                    (4,'miho@gabbers.org','mh','miw-team-s', 'hoi'),
                                    (5,'gabber@gabbers.net','gabber','gabber', 'hoi');