-- Insertion des catégories
INSERT INTO categorie (id, nom, description) VALUES
                                                 (1, 'Électronique', 'Produits électroniques et high-tech'),
                                                 (2, 'Vêtements', 'Vêtements pour hommes, femmes et enfants'),
                                                 (3, 'Livres', 'Livres de tous genres'),
                                                 (4, 'Sport', 'Équipements sportifs'),
                                                 (5, 'Maison', 'Articles pour la maison');

-- Insertion des produits
INSERT INTO produit (id, nom, description, prix, stock, categorie_id) VALUES
                                                                          (1, 'Smartphone Samsung Galaxy', 'Smartphone Android 128GB, 6.7 pouces', 699.99, 50, 1),
                                                                          (2, 'Laptop HP Pavilion', 'Ordinateur portable 15 pouces, 16GB RAM, 512GB SSD', 899.99, 30, 1),
                                                                          (3, 'T-shirt Cotton Homme', 'T-shirt 100% cotton, taille M', 19.99, 100, 2),
                                                                          (4, 'Jean Slim Fit', 'Jean délavé slim fit, taille 32', 49.99, 75, 2),
                                                                          (5, 'Roman Policier - Meurtre à Paris', 'Best-seller du mois, 320 pages', 14.99, 200, 3),
                                                                          (6, 'Livre de Cuisine', 'Recettes traditionnelles françaises', 29.99, 50, 3),
                                                                          (7, 'Ballon de Football', 'Ballon officiel taille 5', 24.99, 40, 4),
                                                                          (8, 'Raquette de Tennis', 'Raquette professionnelle en graphite', 89.99, 20, 4),
                                                                          (9, 'Cafetière Italienne', 'Cafetière 6 tasses en acier inoxydable', 34.99, 60, 5),
                                                                          (10, 'Set de Casseroles', 'Set de 5 casseroles anti-adhésives', 129.99, 25, 5);