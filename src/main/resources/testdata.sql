USE Gabbers;

INSERT INTO `Activity` VALUES       (1,'Op de boerderij',5,10,'1723CP','16',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw'),
                                    (2,'Zwemmen in de Hoornse Vaart',15,30,'1234AB','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw'),
                                    (3,'Bloemschikken',2,30,'1234DE','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','senioren'),
                                    (4,'Kleuters koken',2,30,'1234DE','1',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','onderbouw,senioren'),
                                    (5,'Naar de manege',5,15,'9999AA','5',0,'2024-04-09 21:21:46','2024-04-09 21:21:46','bovenbouw');

INSERT INTO `Person` VALUES      	(101, 'e031421461fa9ab9ec3924c5c755e36bee14d5fef2e2bc724d27a63ec367c53a', 'c6dd4a9cf034be6a', 'Tom', 'van', 'Beek', 'tom@gabbers.nl', '0612345678'),
                                    (102, '212abace67fc1e474361313cfb11ea5e1f7187464f0e8cf3acc2cb1fc1a7faeb', '553b993b1111871b','Bianca', null, 'Duijvensteijn', 'bianca@gabbers.nl', '0687654321'),
                                    (103, '524c18eba8d3b43b2bebecc86b4fd3420da6ad8e14a7dcae5fd9a608fdc706e9', '9c5a5973d6a84dbb', 'Eline', 'van', 'Tunen', 'eline@gabbers.nl', '0621436587'),
                                    (104, 'ecf3affc3d42dd30837f37de295f39c4a21340ac0ab800af6eccb970668730f5', '17d1ed9e39836714','Fatma', null, 'Tatar', 'fatma@gabbers.nl', '0678563412'),
                                    (105, 'b1241e33a69b5a85d3688f21754ef5fe03cf56b0c6e6303ae85262fe9fee4740', '20c6488500df0a97','Dennis', null, 'Koelemeijer', 'dennis@gabbers.nl', '0612783456'),
                                    (200, 'def874977af9c444836c87ed33163c1585f1d3280d23ba5a5e05a012f584c515', 'df4bab76a7259da0', 'Luna', '', 'van Dijk', 'luna.magic@email.nl', '0612345678'),
                                    (201, 'cc75a65e0ed77b92710e3db979e74f929319215bb3473a7698098bb9af5d19cf', 'f8d8c7757e7e16d9','Luke', '', 'de Boer', 'luke.skywalker@email.nl', '0623456789'),
                                    (202, '5dda0b8ebb2b17daa969dc3a98f2bfaec819a9e750b4e21ed437c6c914965cb2', 'af9f74a1bc4de68b','Aurelia', 'van den', 'Berg', 'aurelia.aqua@email.nl', '0634567890'),
                                    (203, '7bf5e74c36406f106cd0c87c4659937ef678c5e07ace59537051ee3c65a0e2a8', '7c9dcf30d68ef6b5','Phoenix', 'van der', 'Linden', 'phoenix.fire@email.nl', '0645678901'),
                                    (204, '7e4043c1e84220f029b8cc923f1aaeb0c15fa156ede35d057d2e06c89fa828fc', 'fcfee2437d116586', 'Zephyr', 'van', 'Leeuwen', 'zephyr.wind@email.nl', '0656789012');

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

