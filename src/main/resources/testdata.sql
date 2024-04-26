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

INSERT INTO Participant VALUES    (101, '7325TB', '1143', 'senioren'),
                                  (102, '3066BD', '14', 'onderbouw'),
                                  (103, '1625ET', '25a', 'bovenbouw'),
                                  (104, '3555FT', '48f', 'senioren'),
                                  (105, '1600DK', '16', 'onderbouw');


INSERT INTO Bus VALUES              ('12-ABC-45', 200, 12),
                                    ('12-ACB-21', 201, 24),
                                    ('13-BAC-45', 202, 12),
                                    ('13-CAB-22', 203, 24),
                                    ('13-BCA-45', 204, 12);

INSERT INTO Admin VALUES            (1,'admin@gabbers.nl','admin',null, 'admin','52f7483f96156abae6982ec211d0e3b014bf1dfaf1af8a0d020a6c0f0a2fd1f0','406ab46a7d1ec515'),
                                    (2,'tester@gabbers.com','fb',null, 'fb','1f945cf61fab68a15f4d79acb51db28a1d7e7f72baceac9f3cd2995d00d44adf','171b5381e8f53354'),
                                    (3,'maka@gabbers.nl','mk',null, 'mk','2436c642aa582708bc8d6907da87f10d10f2859d508ebb3380be681b9e94ca1d','59fe4ffed54bfb7e'),
                                    (4,'miho@gabbers.org','mh',null, 'mh','ee67e29f14a3ade0a16f84631d0b3fa23f81be4a323b45902812773882d1b1af','31d2f07aafd6d864'),
                                    (5,'gabber@gabbers.net','gabber',null, 'gabber','4f14a923cb6d6069ef0877ea650db1f00425e01ff4263f79cb48e80b9fb05210','6d26b69a503dd8b4');

