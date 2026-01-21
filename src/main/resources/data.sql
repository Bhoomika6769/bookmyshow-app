INSERT INTO theatre_partner (name, location) VALUES
                                         ('PVR Cinemas', 'Mumbai'),
                                         ('INOX', 'Delhi'),
                                         ('Cinepolis', 'Bengaluru'),
                                         ('Carnival Cinemas', 'Chennai'),
                                         ('Big Cinemas', 'Kolkata');
INSERT INTO theatre (name, location, partner_id) VALUES
                                                     ('PVR Mall Screen 1', 'Mumbai', 1),
                                                     ('INOX City Center', 'Delhi', 2),
                                                     ('Cinepolis Orion', 'Bengaluru', 3),
                                                     ('Carnival Forum', 'Chennai', 4),
                                                     ('Big Cinemas South City', 'Kolkata', 5);

INSERT INTO movie (name, genre, language, duration) VALUES
                                                        ('Avengers: Endgame', 'Action', 'English', 180),
                                                        ('Inception', 'Sci-Fi', 'English', 148),
                                                        ('RRR', 'Action', 'Telugu', 180),
                                                        ('3 Idiots', 'Comedy', 'Hindi', 170),
                                                        ('Spider-Man: No Way Home', 'Action', 'English', 150);

INSERT INTO show (movie_id, theatre_id, show_time, available_seats) VALUES
                                                                                     (1, 1, '2026-01-22T18:30:00', 10),
                                                                                     (2, 2, '2026-01-22T20:00:00', 12),
                                                                                     (3, 3, '2026-01-23T17:00:00', 15),
                                                                                     (4, 4, '2026-01-23T19:30:00', 8),
                                                                                     (5, 5, '2026-01-24T18:00:00', 10);

INSERT INTO booking (show_id, seats_booked) VALUES
                                                       (1, 5),
                                                       (2, 3 ),
                                                       (3, 2),
                                                       (4, 4),
                                                       (5, 6);

