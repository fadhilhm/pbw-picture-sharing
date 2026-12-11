-- 1. ACCOUNTS (10 rows -> IDs 1 to 10)
INSERT INTO accounts (username, name, email, password, url_pfp, is_active, created_at, role) VALUES
('admin', 'Super Admin', 'admin@example.com', '$2a$10$Rq687a/XPo2UgQYNPHc1HOtja7wkCRSf9iahAey/2MFL0xP9aH/ya', '/images/profiles/default.png', true, '2026-01-12 08:15:42', 'admin'),
('sarah_admin', 'Sarah Connor', 'sarah@example.com', '$2a$10$Rq687a/XPo2UgQYNPHc1HOtja7wkCRSf9iahAey/2MFL0xP9aH/ya', '/images/profiles/default.png', true, '2026-02-03 14:27:19', 'admin'),
('john_doe', 'John Doe', 'john@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-03-18 19:44:05', 'user'),
('jane_smith', 'Jane Smith', 'jane@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-04-25 11:09:53', 'user'),
('alex_wong', 'Alex Wong', 'alex@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-05-30 16:51:28', 'user'),
('maya_lin', 'Maya Lin', 'maya@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-07-14 09:33:11', 'user'),
('david_kim', 'David Kim', 'david@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-08-22 21:18:47', 'user'),
('emma_davis', 'Emma Davis', 'emma@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-09-09 13:05:36', 'user'),
('lucas_brown', 'Lucas Brown', 'lucas@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-10-27 17:42:09', 'user'),
('nina_patel', 'Nina Patel', 'nina@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', false, '2026-11-19 10:58:24', 'user'),
('liam_garcia', 'Liam Garcia', 'liam@example.com', '$2a$10$Rq687a/XPo2UgQYNPHc1HOtja7wkCRSf9iahAey/2MFL0xP9aH/ya', '/images/profiles/default.png', true, '2026-01-05 09:12:34', 'admin'),
('olivia_martinez', 'Olivia Martinez', 'olivia@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-01-14 11:28:15', 'user'),
('noah_anderson', 'Noah Anderson', 'noah@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-01-21 15:47:02', 'user'),
('ava_taylor', 'Ava Taylor', 'ava@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-01-29 08:03:49', 'user'),
('ethan_thomas', 'Ethan Thomas', 'ethan@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-02-06 16:19:21', 'user'),
('sophia_hernandez', 'Sophia Hernandez', 'sophia@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-02-12 10:55:38', 'user'),
('mason_moore', 'Mason Moore', 'mason@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', false, '2026-02-19 19:41:10', 'user'),
('isabella_martin', 'Isabella Martin', 'isabella@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-02-26 13:07:54', 'user'),
('logan_jackson', 'Logan Jackson', 'logan@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-03-04 07:36:18', 'user'),
('mia_thompson', 'Mia Thompson', 'mia@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-03-11 14:22:45', 'user'),
('james_white', 'James White', 'james@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-03-22 20:14:09', 'user'),
('charlotte_lopez', 'Charlotte Lopez', 'charlotte@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-03-30 12:49:33', 'user'),
('benjamin_lee', 'Benjamin Lee', 'benjamin@example.com', '$2a$10$Rq687a/XPo2UgQYNPHc1HOtja7wkCRSf9iahAey/2MFL0xP9aH/ya', '/images/profiles/default.png', true, '2026-04-07 09:05:17', 'admin'),
('amelia_gonzalez', 'Amelia Gonzalez', 'amelia@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-04-14 17:38:42', 'user'),
('elijah_harris', 'Elijah Harris', 'elijah@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', false, '2026-04-21 22:11:56', 'user'),
('harper_clark', 'Harper Clark', 'harper@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-04-29 11:53:29', 'user'),
('william_lewis', 'William Lewis', 'william@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-05-06 08:44:03', 'user'),
('evelyn_robinson', 'Evelyn Robinson', 'evelyn@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-05-15 15:26:48', 'user'),
('henry_walker', 'Henry Walker', 'henry@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-05-23 18:09:12', 'user'),
('abigail_perez', 'Abigail Perez', 'abigail@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-06-02 10:31:40', 'user'),
('sebastian_hall', 'Sebastian Hall', 'sebastian@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-06-11 13:57:25', 'user'),
('emily_young', 'Emily Young', 'emily@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', false, '2026-06-19 21:04:51', 'user'),
('jack_allen', 'Jack Allen', 'jack@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-06-27 07:48:19', 'user'),
('elizabeth_sanchez', 'Elizabeth Sanchez', 'elizabeth@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-07-05 16:15:37', 'user'),
('daniel_wright', 'Daniel Wright', 'daniel@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-07-16 11:39:04', 'user'),
('sofia_king', 'Sofia King', 'sofia@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-07-24 19:23:58', 'user'),
('matthew_scott', 'Matthew Scott', 'matthew@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-08-03 09:50:11', 'user'),
('avery_green', 'Avery Green', 'avery@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-08-12 14:06:44', 'user'),
('owen_baker', 'Owen Baker', 'owen@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', false, '2026-08-20 23:18:30', 'user'),
('scarlett_adams', 'Scarlett Adams', 'scarlett@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-08-29 12:34:16', 'user'),
('samuel_nelson', 'Samuel Nelson', 'samuel@example.com', '$2a$10$Rq687a/XPo2UgQYNPHc1HOtja7wkCRSf9iahAey/2MFL0xP9aH/ya', '/images/profiles/default.png', true, '2026-09-05 08:21:52', 'admin'),
('victoria_hill', 'Victoria Hill', 'victoria@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-09-14 15:42:07', 'user'),
('jacob_ramirez', 'Jacob Ramirez', 'jacob@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-09-25 18:13:39', 'user'),
('madison_campbell', 'Madison Campbell', 'madison@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-10-04 10:29:48', 'user'),
('caleb_mitchell', 'Caleb Mitchell', 'caleb@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-10-13 17:55:21', 'user'),
('chloe_roberts', 'Chloe Roberts', 'chloe@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', false, '2026-10-22 20:08:14', 'user'),
('ryan_carter', 'Ryan Carter', 'ryan@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-11-02 09:47:36', 'user'),
('grace_phillips', 'Grace Phillips', 'grace@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-11-11 13:19:50', 'user'),
('nathan_evans', 'Nathan Evans', 'nathan@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-11-24 16:33:05', 'user'),
('zoe_turner', 'Zoe Turner', 'zoe@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-12-03 11:02:41', 'user');

-- 2. POSTS (50 rows: 5 posts per account -> IDs 1 to 50)
INSERT INTO posts (account_id, url_image, title, description, created_at) VALUES
-- Account 1 (Posts 1-5)
(1, 'https://picsum.photos/id/10/800/600', 'Morning Mist Over Pine Valley', 'Captured just after sunrise when fog still clung to the lower ridge.', '2025-02-10 06:30:00'),
(1, 'https://picsum.photos/id/11/800/600', 'Quiet Creek in the Highlands', 'Crystal clear mountain water flowing smoothly over mossy boulders.', '2025-02-11 08:15:00'),
(1, 'https://picsum.photos/id/12/800/600', 'Rocky Shoreline at Low Tide', 'Waves gently receding along the coastal cliffs on a breezy afternoon.', '2025-02-12 16:40:00'),
(1, 'https://picsum.photos/id/13/800/600', 'Golden Horizon by the Bay', 'Warm late-afternoon light reflecting across calm coastal waters.', '2025-02-13 17:55:00'),
(1, 'https://picsum.photos/id/14/800/600', 'Basalt Cliffs and Ocean Spray', 'Dramatic volcanic rock formations battered by steady ocean swells.', '2025-02-14 15:20:00'),

-- Account 2 (Posts 6-10)
(2, 'https://picsum.photos/id/15/800/600', 'Hidden Waterfall Trail', 'A short hike through dense ferns leads straight to this cascade.', '2025-02-10 09:00:00'),
(2, 'https://picsum.photos/id/16/800/600', 'Distant Headland in Blue Haze', 'Looking out across the strait toward the silhouette of outer islands.', '2025-02-11 10:45:00'),
(2, 'https://picsum.photos/id/17/800/600', 'Winding Path Through Tall Grass', 'Early spring greenery lining a quiet countryside walking trail.', '2025-02-12 14:10:00'),
(2, 'https://picsum.photos/id/18/800/600', 'Dewdrops on Meadow Blades', 'Macro perspective of morning condensation catching soft sunlight.', '2025-02-13 07:25:00'),
(2, 'https://picsum.photos/id/19/800/600', 'Sunbeams Through Canopy Trees', 'Filtered golden rays breaking through thick woodland foliage.', '2025-02-14 08:50:00'),

-- Account 3 (Posts 11-15)
(3, 'https://picsum.photos/id/20/800/600', 'Minimalist Desk Setup 2025', 'Clean workspace essentials arranged for deep focus and daily writing.', '2025-02-10 11:30:00'),
(3, 'https://picsum.photos/id/21/800/600', 'Vintage Leather Boots', 'Well-worn craftsmanship ready for another season of weekend travel.', '2025-02-11 13:20:00'),
(3, 'https://picsum.photos/id/22/800/600', 'Commuter Rush on Rainy Pavement', 'Long-exposure street frame capturing umbrellas and city reflections.', '2025-02-12 18:05:00'),
(3, 'https://picsum.photos/id/24/800/600', 'Open Pages of a Field Journal', 'Handwritten notes and sketches from last month coastal road trip.', '2025-02-13 15:40:00'),
(3, 'https://picsum.photos/id/25/800/600', 'Cherry Blossoms in Full Bloom', 'Delicate pale pink petals framing a quiet neighborhood walkway.', '2025-02-14 12:15:00'),

-- Account 4 (Posts 16-20)
(4, 'https://picsum.photos/id/26/800/600', 'Everyday Carry Flat Lay', 'Watch, sunglasses, and analog accessories laid out before heading out.', '2025-02-10 10:05:00'),
(4, 'https://picsum.photos/id/27/800/600', 'Solitary Pier at Dusk', 'Stillness at the end of the wooden jetty as twilight settles in.', '2025-02-11 18:30:00'),
(4, 'https://picsum.photos/id/28/800/600', 'Autumn Forest Stream', 'Fallen amber leaves floating slowly down a shaded woodland brook.', '2025-02-12 09:50:00'),
(4, 'https://picsum.photos/id/29/800/600', 'Snow-Capped Alpine Peaks', 'Crisp high-altitude air and jagged ridges above the cloud line.', '2025-02-13 11:10:00'),
(4, 'https://picsum.photos/id/30/800/600', 'Ceramic Mug on Wooden Table', 'Slow morning pour-over coffee served in a handmade stoneware cup.', '2025-02-14 07:40:00'),

-- Account 5 (Posts 21-25)
(5, 'https://picsum.photos/id/36/800/600', 'Analog Camera Gear Study', 'Mechanical dials and classic lenses disassembled for routine cleaning.', '2025-02-10 14:20:00'),
(5, 'https://picsum.photos/id/37/800/600', 'Turquoise Cove from Above', 'Clear shallow water revealing sandy patterns along a quiet inlet.', '2025-02-11 12:00:00'),
(5, 'https://picsum.photos/id/39/800/600', 'Vinyl Turntable Evening Session', 'Warm analog sound spinning classic jazz records after sunset.', '2025-02-12 20:15:00'),
(5, 'https://picsum.photos/id/40/800/600', 'Curious Cat Close-Up Portrait', 'Sharp whiskers and amber eyes caught in soft window light.', '2025-02-13 16:05:00'),
(5, 'https://picsum.photos/id/41/800/600', 'Raindrops on Glass Pane', 'Abstract bokeh of city streetlights blurred behind wet glass.', '2025-02-14 21:10:00'),

-- Account 6 (Posts 26-30)
(6, 'https://picsum.photos/id/42/800/600', 'Corner Cafe Window Seat', 'Quiet afternoon reading spot overlooking a tree-lined avenue.', '2025-02-10 15:45:00'),
(6, 'https://picsum.photos/id/43/800/600', 'Downtown Suspension Bridge', 'Steel cables and geometric lines silhouetted against evening clouds.', '2025-02-11 19:25:00'),
(6, 'https://picsum.photos/id/45/800/600', 'Classic Tuk-Tuk in Old Town', 'Colorful three-wheeler parked beside heritage shophouse facades.', '2025-02-12 11:35:00'),
(6, 'https://picsum.photos/id/48/800/600', 'Coding Late on Laptop', 'Terminal windows and clean dark-mode editor during a sprint.', '2025-02-13 22:40:00'),
(6, 'https://picsum.photos/id/49/800/600', 'Whitewashed Mediterranean Walls', 'Sun-drenched hillside architecture overlooking the deep blue sea.', '2025-02-14 13:50:00'),

-- Account 7 (Posts 31-35)
(7, 'https://picsum.photos/id/50/800/600', 'Harbor Sailboats at Anchor', 'Masts gently swaying in the marina under a bright morning sky.', '2025-02-10 08:05:00'),
(7, 'https://picsum.photos/id/54/800/600', 'High Ridge Overlook', 'Panoramic view across rolling mountain valleys after a summer storm.', '2025-02-11 16:50:00'),
(7, 'https://picsum.photos/id/55/800/600', 'Wildflowers by the Timber Fence', 'Bright purple blooms thriving along the edge of a rustic pasture.', '2025-02-12 10:15:00'),
(7, 'https://picsum.photos/id/56/800/600', 'Warm Bokeh String Lights', 'Festive evening ambiance glowing softly in an outdoor courtyard.', '2025-02-13 20:30:00'),
(7, 'https://picsum.photos/id/57/800/600', 'Empty Cobblestone Alley', 'Historic European street bathed in early dawn light before crowds wake.', '2025-02-14 06:45:00'),

-- Account 8 (Posts 36-40)
(8, 'https://picsum.photos/id/58/800/600', 'Lighthouse on Rugged Point', 'Standing tall against coastal winds at the edge of the peninsula.', '2025-02-10 17:10:00'),
(8, 'https://picsum.photos/id/60/800/600', 'Studio Desk & Mechanical Keys', 'Custom tactile keyboard paired with dual monitors for UI design.', '2025-02-11 14:40:00'),
(8, 'https://picsum.photos/id/62/800/600', 'Misty Pine Ridge at Dawn', 'Layered mountain silhouettes fading softly into morning cloud cover.', '2025-02-12 06:20:00'),
(8, 'https://picsum.photos/id/63/800/600', 'Artisan Espresso Crema', 'Freshly pulled double shot with rich hazelnut-colored crema.', '2025-02-13 09:15:00'),
(8, 'https://picsum.photos/id/64/800/600', 'Golden Hour Street Portrait', 'Natural rim lighting captured minutes before sunset downtown.', '2025-02-14 17:35:00'),

-- Account 9 (Posts 41-45)
(9, 'https://picsum.photos/id/65/800/600', 'Sunlit Meadow Walk', 'Golden afternoon warmth stretching across open highland fields.', '2025-02-10 16:15:00'),
(9, 'https://picsum.photos/id/68/800/600', 'Weathered Boat on Pebble Beach', 'A retired wooden skiff resting quietly above the high-tide mark.', '2025-02-11 11:55:00'),
(9, 'https://picsum.photos/id/69/800/600', 'Railway Tracks into the Horizon', 'Symmetrical steel rails disappearing toward distant hills.', '2025-02-12 15:05:00'),
(9, 'https://picsum.photos/id/70/800/600', 'Foggy Avenue After Midnight', 'Moody streetlamps casting long halos through dense autumn fog.', '2025-02-13 23:10:00'),
(9, 'https://picsum.photos/id/74/800/600', 'Calm Estuary at Sunrise', 'Mirror-like reflections on still water at the break of day.', '2025-02-14 06:10:00'),

-- Account 10 (Posts 46-50)
(10, 'https://picsum.photos/id/75/800/600', 'Fresh Harvest Vineyard Grapes', 'Ripe clusters hanging heavy on the vine in late summer sun.', '2025-02-10 13:45:00'),
(10, 'https://picsum.photos/id/76/800/600', 'Rustic Barn Doorway', 'Weathered timber planks and iron hinges full of rural character.', '2025-02-11 15:30:00'),
(10, 'https://picsum.photos/id/77/800/600', 'Wooden Boardwalk to the Dunes', 'Sun-bleached planks leading over coastal grass toward the ocean.', '2025-02-12 17:20:00'),
(10, 'https://picsum.photos/id/82/800/600', 'Spring Blossoms in Soft Focus', 'Delicate white petals blooming against a pastel morning sky.', '2025-02-13 08:40:00'),
(10, 'https://picsum.photos/id/83/800/600', 'Emerald Valley Floor', 'Lush green slopes framed by towering limestone peaks.', '2025-02-14 14:55:00');

-- 3. TAGS (10 rows -> IDs 1 to 10)
INSERT INTO tags (name, is_active) VALUES
    ('nature', TRUE),
    ('photography', TRUE),
    ('travel', TRUE),
    ('minimalism', TRUE),
    ('urban', TRUE),
    ('coffee', TRUE),
    ('workspace', TRUE),
    ('architecture', TRUE),
    ('golden-hour', TRUE),
    ('archive', FALSE);

-- 4. HAS_TAG (60 unique pairs across all 50 posts and 10 tags)
INSERT INTO has_tag (post_id, tag_id) VALUES
(1, 1), (1, 9), (2, 1), (2, 2), (3, 1), (3, 3), (4, 9), (4, 3), (5, 1), (5, 2),
(6, 1), (6, 3), (7, 3), (7, 9), (8, 1), (8, 2), (9, 1), (9, 2), (10, 1), (10, 9),
(11, 7), (12, 3), (13, 5), (14, 4), (15, 1),
(16, 4), (17, 9), (18, 1), (19, 3), (20, 6),
(21, 2), (22, 3), (23, 4), (24, 2), (25, 5),
(26, 6), (27, 8), (28, 5), (29, 7), (30, 8),
(31, 3), (32, 1), (33, 1), (34, 9), (35, 8),
(36, 8), (37, 7), (38, 1), (39, 6), (40, 2),
(41, 1), (42, 3), (43, 5), (44, 5), (45, 9),
(46, 1), (47, 10), (48, 3), (49, 1), (50, 1);

-- 5. COMMENTS (50 rows: 5 comments per account)
INSERT INTO comments (account_id, post_id, comment, created_at) VALUES
-- Account 1
(1, 7, 'The blue haze across the islands gives this frame awesome depth.', '2025-02-15 08:10:00'),
(1, 10, 'Those sunbeams cutting through the canopy look unreal!', '2025-02-15 08:15:00'),
(1, 15, 'Love the soft colors on those blossoms, super clean shot.', '2025-02-15 08:20:00'),
(1, 22, 'That turquoise water makes me want to book a trip immediately.', '2025-02-15 08:25:00'),
(1, 29, 'Clean setup! Which editor theme are you running there?', '2025-02-15 08:30:00'),
-- Account 2
(2, 12, 'Great timing with the tide receding over the rocks.', '2025-02-15 09:05:00'),
(2, 15, 'Spring vibes in full force here, gorgeous framing.', '2025-02-15 09:10:00'),
(2, 20, 'Nothing beats a slow pour-over in a handmade ceramic mug.', '2025-02-15 09:15:00'),
(2, 27, 'The geometry on those bridge cables is super crisp.', '2025-02-15 09:20:00'),
(2, 34, 'Warm bokeh lights always create the best evening mood.', '2025-02-15 09:25:00'),
-- Account 3
(3, 17, 'Such a peaceful atmosphere at the end of that pier.', '2025-02-15 10:00:00'),
(3, 20, 'That stoneware mug texture pairs great with the wooden grain.', '2025-02-15 10:05:00'),
(3, 25, 'Moody rainy night reflections are my favorite street subject.', '2025-02-15 10:10:00'),
(3, 32, 'What a panoramic view after the storm cleared out.', '2025-02-15 10:15:00'),
(3, 39, 'That crema looks dialled in to perfection!', '2025-02-15 10:20:00'),
-- Account 4
(4, 22, 'Aerial perspectives of coastlines never get old.', '2025-02-15 11:00:00'),
(4, 25, 'The blurred streetlights behind the rain look like a painting.', '2025-02-15 11:05:00'),
(4, 30, 'Classic whitewashed walls against that deep blue sky.', '2025-02-15 11:10:00'),
(4, 37, 'Your custom keyboard color scheme matches the desk nicely.', '2025-02-15 11:15:00'),
(4, 44, 'Eerie midnight fog around those streetlamps, love the mood.', '2025-02-15 11:20:00'),
-- Account 5
(5, 27, 'Awesome silhouette against the evening cloud layer.', '2025-02-15 12:00:00'),
(5, 30, 'Looks like the perfect spot to spend a sunny afternoon.', '2025-02-15 12:05:00'),
(5, 35, 'Catching old alleys empty at dawn is always worth waking up early.', '2025-02-15 12:10:00'),
(5, 42, 'That weathered boat has so much character on the pebble shore.', '2025-02-15 12:15:00'),
(5, 49, 'Soft pastel sky really makes the white petals pop.', '2025-02-15 12:20:00'),
-- Account 6
(6, 32, 'Incredible depth across those layered mountain valleys.', '2025-02-15 13:00:00'),
(6, 35, 'The morning light hitting the cobblestones is spot on.', '2025-02-15 13:05:00'),
(6, 40, 'Golden rim light on this portrait came out super natural.', '2025-02-15 13:10:00'),
(6, 47, 'Great texture on the old barn wood and iron hardware.', '2025-02-15 13:15:00'),
(6, 4, 'Warm golden tones across the water look so tranquil.', '2025-02-15 13:20:00'),
-- Account 7
(7, 37, 'Clean dual-monitor layout—super inspiring workspace.', '2025-02-15 14:00:00'),
(7, 40, 'Nailed the timing just before sunset!', '2025-02-15 14:05:00'),
(7, 45, 'Mirror-like reflections on the estuary at sunrise.', '2025-02-15 14:10:00'),
(7, 2, 'You can almost hear the creek flowing over those stones.', '2025-02-15 14:15:00'),
(7, 9, 'Sharp macro detail on every single dewdrop.', '2025-02-15 14:20:00'),
-- Account 8
(8, 42, 'Love the rustic coastal story in this composition.', '2025-02-15 15:00:00'),
(8, 45, 'Starting the day at the water always brings the best light.', '2025-02-15 15:05:00'),
(8, 50, 'Those emerald valley slopes look straight out of a postcard.', '2025-02-15 15:10:00'),
(8, 7, 'Really nice sense of scale looking out toward the headland.', '2025-02-15 15:15:00'),
(8, 14, 'Analog notebooks always feel more personal than digital notes.', '2025-02-15 15:20:00'),
-- Account 9
(9, 47, 'Awesome rustic details on that weathered timber door.', '2025-02-15 16:00:00'),
(9, 50, 'Such lush greens between those limestone cliffs.', '2025-02-15 16:05:00'),
(9, 5, 'Powerful ocean spray against the dark basalt rock.', '2025-02-15 16:10:00'),
(9, 12, 'Low tide textures along the shore look fantastic.', '2025-02-15 16:15:00'),
(9, 19, 'Crisp alpine air practically jumps off the screen.', '2025-02-15 16:20:00'),
-- Account 10
(10, 2, 'The moss on those boulders adds such rich green tones.', '2025-02-15 17:00:00'),
(10, 5, 'Dramatic coastal composition—love the contrast.', '2025-02-15 17:05:00'),
(10, 10, 'Sunbeams through forest trees never fail to impress.', '2025-02-15 17:10:00'),
(10, 17, 'Super serene twilight tones out on the jetty.', '2025-02-15 17:15:00'),
(10, 24, 'Those amber eyes are razor sharp, great portrait!', '2025-02-15 17:20:00');

-- 6. VIEWS (Varied 1–10 per account -> 55 rows total)
INSERT INTO views (account_id, post_id) VALUES
-- Account 1 (8 views)
(1, 6), (1, 7), (1, 10), (1, 15), (1, 22), (1, 29), (1, 33), (1, 41),
-- Account 2 (3 views)
(2, 12), (2, 15), (2, 27),
-- Account 3 (10 views)
(3, 1), (3, 8), (3, 17), (3, 20), (3, 25), (3, 31), (3, 32), (3, 39), (3, 44), (3, 48),
-- Account 4 (2 views)
(4, 22), (4, 37),
-- Account 5 (6 views)
(5, 3), (5, 14), (5, 27), (5, 30), (5, 35), (5, 49),
-- Account 6 (9 views)
(6, 4), (6, 9), (6, 16), (6, 21), (6, 32), (6, 35), (6, 40), (6, 47), (6, 50),
-- Account 7 (4 views)
(7, 2), (7, 13), (7, 37), (7, 45),
-- Account 8 (1 view)
(8, 42),
-- Account 9 (7 views)
(9, 5), (9, 12), (9, 19), (9, 23), (9, 34), (9, 47), (9, 50),
-- Account 10 (5 views)
(10, 2), (10, 10), (10, 17), (10, 24), (10, 38);

-- 7. LIKES (Varied 1–10 per account -> 48 rows total)
INSERT INTO likes (account_id, post_id) VALUES
-- Account 1 (6 likes)
(1, 7), (1, 10), (1, 15), (1, 22), (1, 33), (1, 41),
-- Account 2 (2 likes)
(2, 12), (2, 27),
-- Account 3 (9 likes)
(3, 1), (3, 8), (3, 17), (3, 20), (3, 25), (3, 32), (3, 39), (3, 44), (3, 48),
-- Account 4 (1 like)
(4, 37),
-- Account 5 (4 likes)
(5, 3), (5, 27), (5, 35), (5, 49),
-- Account 6 (7 likes)
(6, 4), (6, 9), (6, 21), (6, 32), (6, 40), (6, 47), (6, 50),
-- Account 7 (3 likes)
(7, 2), (7, 37), (7, 45),
-- Account 8 (1 like)
(8, 42),
-- Account 9 (5 likes)
(9, 5), (9, 19), (9, 23), (9, 47), (9, 50),
-- Account 10 (10 likes)
(10, 2), (10, 5), (10, 10), (10, 11), (10, 17), (10, 24), (10, 28), (10, 31), (10, 38), (10, 43);

-- 2B. POSTS (150 additional rows: 5 posts per account for IDs 11-40 -> Post IDs 51 to 200)
INSERT INTO posts (account_id, url_image, title, description, created_at) VALUES
-- Account 11 (Posts 51-55)
(11, 'https://picsum.photos/id/84/800/600', 'Night Bridge Over Calm River', 'City lights reflecting across dark water beneath steel arches.', '2025-02-15 21:10:00'),
(11, 'https://picsum.photos/id/85/800/600', 'Open Farmland Under Low Clouds', 'Wide rural horizon stretching beneath a moody overcast sky.', '2025-02-16 09:20:00'),
(11, 'https://picsum.photos/id/87/800/600', 'Minimalist Concrete Stairwell', 'Clean architectural shadows cutting diagonally across raw walls.', '2025-02-17 14:05:00'),
(11, 'https://picsum.photos/id/88/800/600', 'Evening Tram Crossing Downtown', 'Blurred motion trails along wet avenue tracks after dusk.', '2025-02-18 19:40:00'),
(11, 'https://picsum.photos/id/89/800/600', 'Green Hillside Terraces', 'Stepped agricultural slopes glowing in soft morning sunlight.', '2025-02-19 07:50:00'),

-- Account 12 (Posts 56-60)
(12, 'https://picsum.photos/id/90/800/600', 'Vintage Glass Bottles on Shelf', 'Amber and cobalt apothecary jars catching afternoon window light.', '2025-02-15 11:15:00'),
(12, 'https://picsum.photos/id/91/800/600', 'Classic Film Rangefinder Body', 'Brushed metal top plate and manual aperture ring in sharp focus.', '2025-02-16 13:30:00'),
(12, 'https://picsum.photos/id/92/800/600', 'Desert Canyon Ridges', 'Layered sandstone formations glowing warm orange before sunset.', '2025-02-17 17:15:00'),
(12, 'https://picsum.photos/id/93/800/600', 'Still Lake Surrounded by Pines', 'Mirror-calm alpine water reflecting dense evergreen shoreline.', '2025-02-18 07:05:00'),
(12, 'https://picsum.photos/id/94/800/600', 'Dew-Covered Fern Fronds', 'Fresh forest undergrowth glistening after an early morning shower.', '2025-02-19 08:25:00'),

-- Account 13 (Posts 61-65)
(13, 'https://picsum.photos/id/95/800/600', 'Sunlit Forest Clearing', 'Tall trunks framing a bright patch of wild woodland grass.', '2025-02-15 10:40:00'),
(13, 'https://picsum.photos/id/96/800/600', 'Retro Gaming Controller Study', 'Classic gray gamepad resting on a clean matte desk surface.', '2025-02-16 15:50:00'),
(13, 'https://picsum.photos/id/98/800/600', 'Golden Wheat Field Breeze', 'Rippling stalks bending in unison under late afternoon sun.', '2025-02-17 16:45:00'),
(13, 'https://picsum.photos/id/99/800/600', 'Old Wooden Wagon Wheel', 'Weathered spokes leaning beside a stone wall in the countryside.', '2025-02-18 12:20:00'),
(13, 'https://picsum.photos/id/100/800/600', 'Misty Coastal Sand Dunes', 'Soft ocean fog rolling across pale dunes at first light.', '2025-02-19 06:40:00'),

-- Account 14 (Posts 66-70)
(14, 'https://picsum.photos/id/101/800/600', 'Brutalist Concrete Facade', 'Repeating geometric balconies in dramatic monochrome contrast.', '2025-02-15 13:10:00'),
(14, 'https://picsum.photos/id/102/800/600', 'Freshly Picked Raspberries', 'Ripe summer berries gathered in a small ceramic bowl.', '2025-02-16 09:55:00'),
(14, 'https://picsum.photos/id/103/800/600', 'Park Bench Under Maple Trees', 'Quiet afternoon shade along a leaf-strewn garden pathway.', '2025-02-17 15:20:00'),
(14, 'https://picsum.photos/id/104/800/600', 'Dreamcatcher by the Window', 'Woven threads silhouetted against warm golden-hour rays.', '2025-02-18 17:50:00'),
(14, 'https://picsum.photos/id/106/800/600', 'Pastel Spring Flowerbed', 'Soft pink and lavender petals blooming in morning light.', '2025-02-19 08:35:00'),

-- Account 15 (Posts 71-75)
(15, 'https://picsum.photos/id/107/800/600', 'Tall Grasses at Sunset', 'Silhouetted meadow stems glowing against an amber horizon.', '2025-02-15 18:05:00'),
(15, 'https://picsum.photos/id/108/800/600', 'Palm Trees Along the Promenade', 'Tropical silhouettes lining a breezy coastal boulevard.', '2025-02-16 17:25:00'),
(15, 'https://picsum.photos/id/109/800/600', 'Sunbeams in Ancient Woods', 'Shafts of morning light piercing through thick forest mist.', '2025-02-17 07:30:00'),
(15, 'https://picsum.photos/id/110/800/600', 'Crimson Sunset Over the Plain', 'Dramatic cloud layers lit deep orange across an open valley.', '2025-02-18 18:20:00'),
(15, 'https://picsum.photos/id/111/800/600', 'Vintage Roadster Chrome Grille', 'Polished classic bodywork parked along a quiet heritage street.', '2025-02-19 14:15:00'),

-- Account 16 (Posts 76-80)
(16, 'https://picsum.photos/id/112/800/600', 'Rolling Hayfield in Late Summer', 'Golden bales scattered across a wide pastoral hillside.', '2025-02-15 16:00:00'),
(16, 'https://picsum.photos/id/113/800/600', 'Pour-Over Coffee Dripper Setup', 'Glass carafe and freshly ground beans ready for morning brew.', '2025-02-16 07:45:00'),
(16, 'https://picsum.photos/id/114/800/600', 'Storm Clouds Gathering at Sea', 'Dark dramatic skies looming above white-capped ocean waves.', '2025-02-17 15:40:00'),
(16, 'https://picsum.photos/id/115/800/600', 'Raindrops on Asphalt Street', 'Ripples forming in puddles under warm city streetlamps.', '2025-02-18 20:50:00'),
(16, 'https://picsum.photos/id/116/800/600', 'Rustic Timber Fence Line', 'Wooden posts disappearing into morning valley fog.', '2025-02-19 07:10:00'),

-- Account 17 (Posts 81-85)
(17, 'https://picsum.photos/id/117/800/600', 'Spotlight Over Empty Stage', 'Hazy beams cutting through dark theater air before soundcheck.', '2025-02-15 21:30:00'),
(17, 'https://picsum.photos/id/118/800/600', 'Wildflowers on Alpine Slope', 'Colorful mountain blossoms thriving above the timberline.', '2025-02-16 11:20:00'),
(17, 'https://picsum.photos/id/119/800/600', 'MacBook on Minimalist Oak Desk', 'Clean aluminum laptop paired with a notebook and ceramic cup.', '2025-02-17 10:15:00'),
(17, 'https://picsum.photos/id/120/800/600', 'Starry Night Above Pine Ridge', 'Long-exposure night sky sparkling over dark mountain silhouettes.', '2025-02-18 23:15:00'),
(17, 'https://picsum.photos/id/121/800/600', 'Quiet Mountain Valley Pass', 'Winding gravel road climbing toward distant rocky peaks.', '2025-02-19 12:45:00'),

-- Account 18 (Posts 86-90)
(18, 'https://picsum.photos/id/122/800/600', 'City Skyline at Blue Hour', 'Downtown towers lighting up against a deep twilight sky.', '2025-02-15 19:05:00'),
(18, 'https://picsum.photos/id/123/800/600', 'Macro Water Droplets on Glass', 'Crisp reflections inside tiny beads of morning condensation.', '2025-02-16 08:10:00'),
(18, 'https://picsum.photos/id/124/800/600', 'Calm Fjord Morning Reflection', 'Steep green cliffs mirrored in glassy northern waters.', '2025-02-17 07:55:00'),
(18, 'https://picsum.photos/id/125/800/600', 'Rocky Highland Ridge Trail', 'Panoramic viewpoint overlooking miles of untouched wilderness.', '2025-02-18 13:40:00'),
(18, 'https://picsum.photos/id/126/800/600', 'Pebble Cove and Clear Surf', 'Gentle turquoise waves washing over smooth coastal stones.', '2025-02-19 15:30:00'),

-- Account 19 (Posts 91-95)
(19, 'https://picsum.photos/id/127/800/600', 'Moss-Covered Woodland Floor', 'Lush green carpet thriving beneath dense old-growth canopy.', '2025-02-15 09:40:00'),
(19, 'https://picsum.photos/id/128/800/600', 'Glacial Lake Turquoise Glow', 'Mineral-rich alpine water framed by rugged granite ridges.', '2025-02-16 14:20:00'),
(19, 'https://picsum.photos/id/129/800/600', 'Sunny Bench by the Botanical Pond', 'Peaceful afternoon corner surrounded by blooming shrubs.', '2025-02-17 13:05:00'),
(19, 'https://picsum.photos/id/130/800/600', 'Wingtip View Above Cloud Deck', 'Soft golden sunrise illuminating a sea of clouds from 30,000 feet.', '2025-02-18 06:25:00'),
(19, 'https://picsum.photos/id/131/800/600', 'Country Lane Lined with Oaks', 'Dappled sunlight filtering onto a quiet rural asphalt road.', '2025-02-19 16:10:00'),

-- Account 20 (Posts 96-100)
(20, 'https://picsum.photos/id/132/800/600', 'Minimalist White Gallery Wall', 'Clean architectural lines and soft diffused skylight.', '2025-02-15 12:30:00'),
(20, 'https://picsum.photos/id/133/800/600', 'Classic Cars at Sunday Meet', 'Row of restored vintage coupes gleaming in morning sun.', '2025-02-16 10:05:00'),
(20, 'https://picsum.photos/id/134/800/600', 'Steel Truss Bridge Perspective', 'Symmetrical ironwork spanning a wide misty river.', '2025-02-17 08:45:00'),
(20, 'https://picsum.photos/id/135/800/600', 'Golden Sand Ripples at Low Tide', 'Wind-sculpted patterns stretching down a quiet shoreline.', '2025-02-18 17:05:00'),
(20, 'https://picsum.photos/id/136/800/600', 'Basalt Sea Stacks in Mist', 'Towering coastal rock pillars emerging from morning sea spray.', '2025-02-19 07:35:00'),

-- Account 21 (Posts 101-105)
(21, 'https://picsum.photos/id/137/800/600', 'Abstract Architectural Curves', 'Smooth concrete arches creating rhythmic light and shadow.', '2025-02-20 11:10:00'),
(21, 'https://picsum.photos/id/139/800/600', 'Rocky Brook Through Pine Woods', 'Cold mountain stream winding past mossy stones and ferns.', '2025-02-21 09:15:00'),
(21, 'https://picsum.photos/id/140/800/600', 'Weeping Willow by the Lake', 'Graceful trailing branches brushing the surface of calm water.', '2025-02-22 15:25:00'),
(21, 'https://picsum.photos/id/141/800/600', 'Vast Steppe Horizon at Dusk', 'Endless open plains beneath a gradient purple-orange sky.', '2025-02-23 18:10:00'),
(21, 'https://picsum.photos/id/142/800/600', 'Historic Stone Castle Ruins', 'Weathered battlements standing watch over a green valley.', '2025-02-24 13:45:00'),

-- Account 22 (Posts 106-110)
(22, 'https://picsum.photos/id/143/800/600', 'Autumn Leaves on Cobblestones', 'Crisp fallen foliage scattered along a quiet historic lane.', '2025-02-20 10:30:00'),
(22, 'https://picsum.photos/id/144/800/600', 'Terraced Hills in Golden Light', 'Winding ridges catching the last warm rays of afternoon.', '2025-02-21 17:10:00'),
(22, 'https://picsum.photos/id/145/800/600', 'Acoustic Guitar on Studio Stand', 'Warm spruce top and mahogany body ready for evening tracking.', '2025-02-22 20:05:00'),
(22, 'https://picsum.photos/id/146/800/600', 'Vintage Pocket Watch Macro', 'Intricate brass gears and classic Roman numeral dial.', '2025-02-23 14:20:00'),
(22, 'https://picsum.photos/id/147/800/600', 'Choppy Ocean Swells at Noon', 'Deep blue waves rolling steadily toward the outer reef.', '2025-02-24 12:15:00'),

-- Account 23 (Posts 111-115)
(23, 'https://picsum.photos/id/149/800/600', 'Sunset Silhouette Over the Pier', 'Warm amber sky mirrored across glassy harbor waters.', '2025-02-20 18:25:00'),
(23, 'https://picsum.photos/id/151/800/600', 'Misty Moorland at Daybreak', 'Low fog drifting across heather-covered highland hills.', '2025-02-21 06:50:00'),
(23, 'https://picsum.photos/id/152/800/600', 'Purple Lavender Field Rows', 'Fragrant summer blooms stretching toward distant hills.', '2025-02-22 16:30:00'),
(23, 'https://picsum.photos/id/153/800/600', 'Rusty Railway Switch Mechanism', 'Industrial iron textures along an old countryside siding.', '2025-02-23 11:40:00'),
(23, 'https://picsum.photos/id/154/800/600', 'Wind-Swept Beach Grass', 'Coastal dunes framed against a crisp pale blue sky.', '2025-02-24 15:05:00'),

-- Account 24 (Posts 116-120)
(24, 'https://picsum.photos/id/155/800/600', 'Desert Tracks Into the Horizon', 'Single dirt road cutting across an arid red-rock basin.', '2025-02-20 14:50:00'),
(24, 'https://picsum.photos/id/156/800/600', 'Rounded River Stones Abstract', 'Smooth granite pebbles polished by centuries of flowing water.', '2025-02-21 10:10:00'),
(24, 'https://picsum.photos/id/157/800/600', 'Skatepark Concrete Bowls', 'Curved lines and clean shadows in late afternoon sun.', '2025-02-22 16:55:00'),
(24, 'https://picsum.photos/id/158/800/600', 'Stage Lights Through Concert Haze', 'Vibrant beams illuminating a packed evening venue.', '2025-02-23 22:10:00'),
(24, 'https://picsum.photos/id/159/800/600', 'Emerald Moss on Granite Boulder', 'Rich natural textures found deep inside a coastal rainforest.', '2025-02-24 09:30:00'),

-- Account 25 (Posts 121-125)
(25, 'https://picsum.photos/id/160/800/600', 'Smartphone & Workspace Flat Lay', 'Clean desk essentials arranged on a neutral slate surface.', '2025-02-20 11:45:00'),
(25, 'https://picsum.photos/id/161/800/600', 'Fallen Timber in Pine Forest', 'Weathered tree trunk covered in lichen and forest moss.', '2025-02-21 08:35:00'),
(25, 'https://picsum.photos/id/162/800/600', 'Quiet Cove Along Rocky Coast', 'Clear emerald water lapping gently against limestone ledges.', '2025-02-22 13:20:00'),
(25, 'https://picsum.photos/id/163/800/600', 'Sidewalk Cafe Tables at Noon', 'Bistro chairs lined up outside a sunlit corner bakery.', '2025-02-23 12:05:00'),
(25, 'https://picsum.photos/id/164/800/600', 'Canal Bridges in Historic Quarter', 'Brick facades reflecting softly in calm morning canal water.', '2025-02-24 08:15:00'),

-- Account 26 (Posts 126-130)
(26, 'https://picsum.photos/id/165/800/600', 'Golden Meadow Before Dusk', 'Warm backlighting illuminating tall wildflowers in the field.', '2025-02-20 17:40:00'),
(26, 'https://picsum.photos/id/166/800/600', 'Misty Valley Overlook at Dawn', 'Soft layers of morning cloud resting between mountain ridges.', '2025-02-21 06:35:00'),
(26, 'https://picsum.photos/id/167/800/600', 'Crisp Autumn Maple Leaves', 'Vibrant orange and crimson foliage after the first frost.', '2025-02-22 14:10:00'),
(26, 'https://picsum.photos/id/168/800/600', 'Stacked Slate Rocks on Shore', 'Natural geometric stone layers along a northern beach.', '2025-02-23 15:35:00'),
(26, 'https://picsum.photos/id/169/800/600', 'Golden Retriever in Sunny Park', 'Happy afternoon portrait in warm golden-hour grass.', '2025-02-24 17:00:00'),

-- Account 27 (Posts 131-135)
(27, 'https://picsum.photos/id/170/800/600', 'Arid Badlands Erosion Ridges', 'Dramatic mineral-striped hills under a clear desert sky.', '2025-02-20 15:15:00'),
(27, 'https://picsum.photos/id/171/800/600', 'Raindrops on Evening Train Window', 'City bokeh glowing softly through condensation streaks.', '2025-02-21 20:40:00'),
(27, 'https://picsum.photos/id/172/800/600', 'Wooden Jetty Into Misty Lake', 'Minimalist long-exposure composition in cool morning tones.', '2025-02-22 07:15:00'),
(27, 'https://picsum.photos/id/173/800/600', 'Glacial Fjord Peaks at Sunrise', 'First pink light touching snow-dusted summits above still water.', '2025-02-23 06:45:00'),
(27, 'https://picsum.photos/id/174/800/600', 'Hot Air Balloons Over Valley', 'Colorful balloons drifting peacefully across the morning sky.', '2025-02-24 07:20:00'),

-- Account 28 (Posts 136-140)
(28, 'https://picsum.photos/id/175/800/600', 'Minimalist Wall Clock Study', 'Clean modern dial casting a sharp shadow on plaster wall.', '2025-02-20 13:00:00'),
(28, 'https://picsum.photos/id/176/800/600', 'Whitewashed Harbor Houses', 'Coastal village architecture perched above clear blue water.', '2025-02-21 14:45:00'),
(28, 'https://picsum.photos/id/177/800/600', 'Hiker Overlooking Alpine Ridge', 'Vast mountain panorama after reaching the summit trail.', '2025-02-22 11:50:00'),
(28, 'https://picsum.photos/id/178/800/600', 'Foggy Forest Road at Dawn', 'Tall pines emerging through dense morning mist along the highway.', '2025-02-23 06:55:00'),
(28, 'https://picsum.photos/id/179/800/600', 'Ocean Spray Against Sea Cliffs', 'White foam bursting over dark coastal rock formations.', '2025-02-24 16:25:00'),

-- Account 29 (Posts 141-145)
(29, 'https://picsum.photos/id/180/800/600', 'Laptop & Coffee on Wooden Desk', 'Morning productivity setup beside a bright studio window.', '2025-02-20 08:50:00'),
(29, 'https://picsum.photos/id/181/800/600', 'Winding Canyon River Bend', 'Turquoise water carving through steep red sandstone walls.', '2025-02-21 15:20:00'),
(29, 'https://picsum.photos/id/182/800/600', 'Wind Turbines on Green Ridge', 'Clean modern silhouettes spinning against passing cumulus clouds.', '2025-02-22 12:35:00'),
(29, 'https://picsum.photos/id/183/800/600', 'Classic Camper Van by the Coast', 'Retro road-trip cruiser parked overlooking sunset waves.', '2025-02-23 18:00:00'),
(29, 'https://picsum.photos/id/184/800/600', 'Sun-Baked Desert Dunes', 'Sharp wind-carved sand ridges glowing in golden light.', '2025-02-24 17:30:00'),

-- Account 30 (Posts 146-150)
(30, 'https://picsum.photos/id/185/800/600', 'Open Savannah Under Dramatic Sky', 'Acacia trees scattered across golden grasslands before rain.', '2025-02-20 16:20:00'),
(30, 'https://picsum.photos/id/186/800/600', 'Campfire Sparks at Twilight', 'Warm embers glowing beside a quiet lakeside campsite.', '2025-02-21 21:15:00'),
(30, 'https://picsum.photos/id/187/800/600', 'Cherry Blossom Canopy Walk', 'Soft spring blooms arching over a peaceful riverside path.', '2025-02-22 10:25:00'),
(30, 'https://picsum.photos/id/188/800/600', 'Old Town Rooftops from Above', 'Terracotta tiles and church spires bathed in afternoon sun.', '2025-02-23 15:10:00'),
(30, 'https://picsum.photos/id/189/800/600', 'Secluded Waterfall in Gorge', 'Cool mist rising from a plunge pool surrounded by dark basalt.', '2025-02-24 11:05:00'),

-- Account 31 (Posts 151-155)
(31, 'https://picsum.photos/id/190/800/600', 'Sunbeams Through Redwood Grove', 'Towering ancient trunks framing warm shafts of morning light.', '2025-02-25 08:05:00'),
(31, 'https://picsum.photos/id/191/800/600', 'Highland Pass After Fresh Snow', 'Crisp winter landscape stretching across silent mountain peaks.', '2025-02-26 10:40:00'),
(31, 'https://picsum.photos/id/192/800/600', 'Espresso Machine Portafilter Shot', 'Freshly tamped coffee grounds ready for morning extraction.', '2025-02-27 07:50:00'),
(31, 'https://picsum.photos/id/193/800/600', 'Medieval Stone Fortress Gate', 'Historic archway leading into a cobblestone courtyard.', '2025-02-28 14:15:00'),
(31, 'https://picsum.photos/id/194/800/600', 'Pine Forest Canopy Looking Up', 'Symmetrical treetops converging against a crisp blue sky.', '2025-02-28 16:30:00'),

-- Account 32 (Posts 156-160)
(32, 'https://picsum.photos/id/195/800/600', 'City Lights Along Harbor Promenade', 'Evening reflections shimmering across calm marina waters.', '2025-02-25 20:10:00'),
(32, 'https://picsum.photos/id/196/800/600', 'Open Art Book & Brass Pen', 'Minimalist morning journaling corner on a linen tablecloth.', '2025-02-26 09:25:00'),
(32, 'https://picsum.photos/id/197/800/600', 'Elevated Train Overpass at Dusk', 'Urban transit lines glowing under warm twilight clouds.', '2025-02-27 18:45:00'),
(32, 'https://picsum.photos/id/198/800/600', 'Golden Hillsides at Sundown', 'Soft rolling pastures catching warm late-day sunlight.', '2025-02-28 17:20:00'),
(32, 'https://picsum.photos/id/199/800/600', 'Pebble Shoreline at Sunrise', 'Pastel morning sky mirrored in wet coastal stones.', '2025-02-28 06:30:00'),

-- Account 33 (Posts 161-165)
(33, 'https://picsum.photos/id/200/800/600', 'Highland Yak in Mountain Mist', 'Shaggy coat dusted with morning dew in the high pastures.', '2025-02-25 09:10:00'),
(33, 'https://picsum.photos/id/201/800/600', 'Clean Developer Desk & Glasses', 'Minimalist mechanical keyboard and notebook on white oak.', '2025-02-26 11:30:00'),
(33, 'https://picsum.photos/id/202/800/600', 'Quiet Country Road in Autumn', 'Golden trees arching over an empty rural lane.', '2025-02-27 15:00:00'),
(33, 'https://picsum.photos/id/203/800/600', 'Vintage Bicycle Against Brick Wall', 'Classic steel frame parked outside a neighborhood cafe.', '2025-02-28 13:20:00'),
(33, 'https://picsum.photos/id/204/800/600', 'Railway Viaduct Through Forest', 'Stone arches spanning a misty pine-covered ravine.', '2025-02-28 10:05:00'),

-- Account 34 (Posts 166-170)
(34, 'https://picsum.photos/id/206/800/600', 'Sunrise Over Misty Farmland', 'Golden rays breaking across quiet fields at dawn.', '2025-02-25 06:40:00'),
(34, 'https://picsum.photos/id/208/800/600', 'Downtown Glass Skyscraper Facade', 'Geometric reflections of passing clouds in modern steel and glass.', '2025-02-26 14:10:00'),
(34, 'https://picsum.photos/id/209/800/600', 'Stone Archway in Old Quarter', 'Warm afternoon shadows across historic limestone masonry.', '2025-02-27 16:15:00'),
(34, 'https://picsum.photos/id/210/800/600', 'Weathered Brick Alleyway', 'Textured heritage walls lit by soft golden afternoon light.', '2025-02-28 15:40:00'),
(34, 'https://picsum.photos/id/211/800/600', 'Wooden Sailboat Docked at Pier', 'Classic varnished hull resting in calm harbor waters.', '2025-02-28 11:25:00'),

-- Account 35 (Posts 171-175)
(35, 'https://picsum.photos/id/212/800/600', 'Quiet European Avenue at Dawn', 'Empty sidewalk cafes and historic facades in soft morning light.', '2025-02-25 07:15:00'),
(35, 'https://picsum.photos/id/213/800/600', 'Golden Hour Waves on Sandbar', 'Warm sunlight glinting off shallow incoming surf.', '2025-02-26 17:45:00'),
(35, 'https://picsum.photos/id/214/800/600', 'Historic Clock Tower Square', 'Sunlight illuminating ornate stonework above the plaza.', '2025-02-27 12:50:00'),
(35, 'https://picsum.photos/id/215/800/600', 'Mist Rolling Over Coastal Cliffs', 'Dramatic headland emerging from low ocean fog.', '2025-02-28 08:20:00'),
(35, 'https://picsum.photos/id/216/800/600', 'Sunlit Woodland Trail in Spring', 'Fresh green leaves framing a peaceful forest footpath.', '2025-02-28 10:55:00'),

-- Account 36 (Posts 176-180)
(36, 'https://picsum.photos/id/217/800/600', 'Wooden Boathouse on Still Lake', 'Weathered cedar dock mirrored in calm morning water.', '2025-02-25 07:45:00'),
(36, 'https://picsum.photos/id/218/800/600', 'Rugged Coastal Rocks at Sunset', 'Warm amber light glowing across tide pools and sea stacks.', '2025-02-26 18:10:00'),
(36, 'https://picsum.photos/id/219/800/600', 'Leopard Resting on Acacia Branch', 'Sharp wildlife portrait captured in late afternoon light.', '2025-02-27 16:40:00'),
(36, 'https://picsum.photos/id/220/800/600', 'Night Train Station Platform', 'Moody urban reflections along wet steel tracks after midnight.', '2025-02-28 23:20:00'),
(36, 'https://picsum.photos/id/221/800/600', 'Alpine Meadow Under Clear Sky', 'Crisp mountain air and wildflowers below rocky peaks.', '2025-02-28 12:10:00'),

-- Account 37 (Posts 181-185)
(37, 'https://picsum.photos/id/222/800/600', 'Dramatic Cloudscape Over Valley', 'Sunbeams breaking through towering cumulus clouds at noon.', '2025-02-25 13:30:00'),
(37, 'https://picsum.photos/id/223/800/600', 'Warm Lantern Light in Old Alley', 'Evening glow reflecting off damp historic cobblestones.', '2025-02-26 20:25:00'),
(37, 'https://picsum.photos/id/225/800/600', 'Vintage Kettle and Ceramic Teapot', 'Quiet afternoon tea ritual on a rustic wooden table.', '2025-02-27 15:30:00'),
(37, 'https://picsum.photos/id/227/800/600', 'Rocky Mountain Pass Overlook', 'Winding alpine highway cutting through jagged granite slopes.', '2025-02-28 14:00:00'),
(37, 'https://picsum.photos/id/228/800/600', 'Calm Estuary at Blue Hour', 'Soft twilight colors reflecting across sheltered tidal waters.', '2025-02-28 19:15:00'),

-- Account 38 (Posts 186-190)
(38, 'https://picsum.photos/id/229/800/600', 'Sunlit Birch Forest Pathway', 'White bark trunks glowing in crisp autumn afternoon light.', '2025-02-25 14:40:00'),
(38, 'https://picsum.photos/id/230/800/600', 'Mirror Lake Reflection at Dawn', 'Snow-dusted peaks perfectly doubled in still alpine water.', '2025-02-26 06:50:00'),
(38, 'https://picsum.photos/id/231/800/600', 'Jagged Mountain Ridge in Clouds', 'Dramatic summit silhouettes emerging from swirling mist.', '2025-02-27 11:15:00'),
(38, 'https://picsum.photos/id/232/800/600', 'Minimalist Concrete Pier at Dusk', 'Clean architectural lines stretching into calm evening sea.', '2025-02-28 18:35:00'),
(38, 'https://picsum.photos/id/233/800/600', 'Railway Tracks Through Misty Woods', 'Parallel steel rails disappearing into quiet morning fog.', '2025-02-28 07:30:00'),

-- Account 39 (Posts 191-195)
(39, 'https://picsum.photos/id/234/800/600', 'Parisian Rooftops at Sunset', 'Warm golden light washing over zinc roofs and chimneys.', '2025-02-25 18:15:00'),
(39, 'https://picsum.photos/id/235/800/600', 'Snowy Peaks Above Pine Valley', 'Crisp winter contrast between dark evergreens and white summits.', '2025-02-26 12:20:00'),
(39, 'https://picsum.photos/id/236/800/600', 'Cliffside Coastal Trail View', 'Turquoise surf crashing below a scenic headland footpath.', '2025-02-27 14:55:00'),
(39, 'https://picsum.photos/id/237/800/600', 'Black Labrador Puppy Portrait', 'Curious dark eyes looking up from a cozy woven blanket.', '2025-02-28 10:45:00'),
(39, 'https://picsum.photos/id/238/800/600', 'Manhattan Skyline in Morning Haze', 'Towering skyscrapers catching soft early sunlight across the river.', '2025-02-28 08:10:00'),

-- Account 40 (Posts 196-200)
(40, 'https://picsum.photos/id/239/800/600', 'Dandelion Seed Head Macro', 'Delicate white filaments backlit by warm afternoon sun.', '2025-02-25 16:05:00'),
(40, 'https://picsum.photos/id/240/800/600', 'Minimalist Spiral Staircase', 'Clean architectural geometry curving upward in soft light.', '2025-02-26 13:50:00'),
(40, 'https://picsum.photos/id/241/800/600', 'Countryside Barn at Golden Hour', 'Warm sunset glow across open pastures and timber stables.', '2025-02-27 17:35:00'),
(40, 'https://picsum.photos/id/242/800/600', 'Night Railway Tracks in Rain', 'Signal lights reflecting off wet steel rails in the dark.', '2025-02-28 22:30:00'),
(40, 'https://picsum.photos/id/243/800/600', 'Misty Pine Valley at Sunrise', 'Soft golden rays illuminating layers of evergreen ridges.', '2025-02-28 06:20:00');

-- 4B. HAS_TAG (180 unique pairs across Post IDs 51 to 200 and Tag IDs 1 to 10)
INSERT INTO has_tag (post_id, tag_id) VALUES
(51, 5), (51, 8), (52, 1), (53, 4), (53, 8), (54, 5), (55, 1), (55, 9),
(56, 4), (57, 2), (58, 1), (58, 3), (59, 1), (60, 1), (60, 2),
(61, 1), (62, 7), (63, 1), (63, 9), (64, 10), (65, 1), (65, 3),
(66, 4), (66, 8), (67, 1), (68, 1), (69, 9), (70, 1),
(71, 9), (72, 3), (73, 1), (73, 9), (74, 1), (75, 2), (75, 5),
(76, 1), (77, 6), (78, 1), (79, 5), (80, 1),
(81, 5), (82, 1), (83, 4), (83, 7), (84, 2), (85, 3),
(86, 5), (86, 8), (87, 2), (88, 1), (88, 3), (89, 3), (90, 1),
(91, 1), (92, 1), (92, 3), (93, 1), (94, 3), (95, 1),
(96, 4), (96, 8), (97, 2), (98, 8), (99, 1), (99, 9), (100, 1), (100, 3),
(101, 4), (101, 8), (102, 1), (103, 1), (104, 1), (105, 3), (105, 8),
(106, 1), (107, 9), (108, 2), (109, 2), (109, 4), (110, 1),
(111, 9), (112, 1), (113, 1), (114, 10), (115, 1),
(116, 3), (117, 1), (118, 5), (118, 8), (119, 5), (120, 1),
(121, 4), (121, 7), (122, 1), (123, 3), (124, 6), (125, 3), (125, 8),
(126, 9), (127, 1), (128, 1), (129, 1), (130, 2), (130, 9),
(131, 1), (132, 5), (133, 4), (134, 1), (134, 3), (135, 3),
(136, 4), (137, 3), (137, 8), (138, 3), (139, 1), (140, 1),
(141, 6), (141, 7), (142, 1), (142, 3), (143, 1), (144, 3), (145, 1), (145, 9),
(146, 1), (147, 3), (148, 1), (149, 3), (149, 8), (150, 1),
(151, 1), (151, 9), (152, 1), (153, 6), (154, 8), (155, 1),
(156, 5), (157, 4), (158, 5), (159, 9), (160, 1), (160, 9),
(161, 1), (162, 4), (162, 7), (163, 1), (164, 5), (165, 8),
(166, 1), (166, 9), (167, 5), (167, 8), (168, 8), (169, 5), (170, 3),
(171, 5), (172, 9), (173, 8), (174, 1), (175, 1),
(176, 1), (177, 9), (178, 2), (179, 5), (180, 1),
(181, 1), (182, 5), (183, 4), (183, 6), (184, 3), (185, 9),
(186, 1), (187, 1), (188, 1), (189, 4), (189, 8), (190, 1),
(191, 3), (191, 9), (192, 1), (193, 3), (194, 2), (195, 5), (195, 8),
(196, 2), (197, 4), (197, 8), (198, 1), (198, 9), (199, 5), (200, 1), (200, 9);

-- 2C. POSTS (20 additional rows for Account ID 1)
INSERT INTO posts (account_id, url_image, title, description, created_at) VALUES
(1, 'https://picsum.photos/id/244/800/600', 'Harbor Pelicans at Dawn', 'Seabirds perched quietly along weathered wooden pilings in soft morning light.', '2025-03-01 06:45:00'),
(1, 'https://picsum.photos/id/247/800/600', 'Desert Cactus Under Clear Sky', 'Tall saguaro silhouettes standing against a crisp arid horizon.', '2025-03-02 09:15:00'),
(1, 'https://picsum.photos/id/248/800/600', 'Succulent Garden Close-Up', 'Geometric rosette leaves catching warm afternoon sunlight on the patio.', '2025-03-03 14:20:00'),
(1, 'https://picsum.photos/id/249/800/600', 'Suspension Bridge in Evening Fog', 'Steel towers rising through low coastal mist at twilight.', '2025-03-04 18:50:00'),
(1, 'https://picsum.photos/id/250/800/600', 'Retro Instant Camera on Desk', 'Classic analog instant camera resting beside printed snapshots.', '2025-03-05 11:10:00'),
(1, 'https://picsum.photos/id/251/800/600', 'Rolling Green Valley Mist', 'Low clouds drifting gently across terraced highland pastures.', '2025-03-06 07:30:00'),
(1, 'https://picsum.photos/id/252/800/600', 'Minimalist Keyboard & Notebook', 'Clean mechanical keys paired with a fountain pen for morning notes.', '2025-03-07 08:40:00'),
(1, 'https://picsum.photos/id/253/800/600', 'Sunlit Greenhouse Ferns', 'Lush indoor foliage thriving behind warm glass panes.', '2025-03-08 13:05:00'),
(1, 'https://picsum.photos/id/254/800/600', 'Alpine Ridge Trail at Noon', 'Rocky footpath winding high above a glacial mountain basin.', '2025-03-09 12:15:00'),
(1, 'https://picsum.photos/id/255/800/600', 'Country Road Lined with Birches', 'Quiet gravel lane framed by white bark and fresh spring leaves.', '2025-03-10 15:35:00'),
(1, 'https://picsum.photos/id/256/800/600', 'Snow-Dusted Mountain Pass', 'Crisp morning air and bright sunlight across high-altitude peaks.', '2025-03-11 10:25:00'),
(1, 'https://picsum.photos/id/257/800/600', 'Historic Canal Bridge Reflection', 'Stone arches mirrored in still water during early dawn.', '2025-03-12 06:55:00'),
(1, 'https://picsum.photos/id/258/800/600', 'Seabirds Gliding Over Surf', 'Graceful coastal gulls riding sea breezes above rolling waves.', '2025-03-13 16:10:00'),
(1, 'https://picsum.photos/id/259/800/600', 'Quiet Waterfront Pier at Sunrise', 'Pastel morning colors stretching across a calm harbor.', '2025-03-14 06:20:00'),
(1, 'https://picsum.photos/id/260/800/600', 'Mossy Forest Creek Cascade', 'Clear woodland water tumbling over smooth river stones.', '2025-03-15 09:50:00'),
(1, 'https://picsum.photos/id/261/800/600', 'Golden Dunes at Late Afternoon', 'Long shadows curving across wind-sculpted desert sand.', '2025-03-16 17:15:00'),
(1, 'https://picsum.photos/id/263/800/600', 'City Avenue After Evening Rain', 'Warm streetlights shimmering across wet downtown pavement.', '2025-03-17 20:30:00'),
(1, 'https://picsum.photos/id/264/800/600', 'Modern Glass Atrium Lines', 'Geometric steel beams framing bright afternoon sky.', '2025-03-18 14:45:00'),
(1, 'https://picsum.photos/id/265/800/600', 'Wooden Ferry Dock in Fog', 'Minimalist pier disappearing into calm silver morning mist.', '2025-03-19 07:10:00'),
(1, 'https://picsum.photos/id/266/800/600', 'Sunset Over Coastal Headland', 'Warm amber light glowing along rugged cliffs above the ocean.', '2025-03-20 18:05:00');

-- 3B. TAGS (40 additional rows -> total 50 tags)
INSERT INTO tags (name, is_active) VALUES
('landscape', TRUE),
('street-photography', TRUE),
('portrait', TRUE),
('macro', TRUE),
('night', TRUE),
('seascape', TRUE),
('mountains', TRUE),
('forest', TRUE),
('sunrise', TRUE),
('sunset', TRUE),
('vintage', TRUE),
('analog', TRUE),
('film', TRUE),
('monochrome', TRUE),
('wildlife', TRUE),
('autumn', TRUE),
('spring', TRUE),
('winter', TRUE),
('summer', TRUE),
('coastal', TRUE),
('adventure', TRUE),
('hiking', TRUE),
('interior', TRUE),
('design', TRUE),
('desk-setup', TRUE),
('tea', TRUE),
('culinary', TRUE),
('aesthetic', TRUE),
('moody', TRUE),
('fog', TRUE),
('rain', TRUE),
('clouds', TRUE),
('reflection', TRUE),
('geometric', TRUE),
('abstract', TRUE),
('heritage', TRUE),
('industrial', TRUE),
('cityscape', TRUE),
('countryside', TRUE),
('deprecated', FALSE);

-- Optional: uncomment to clear existing engagement data before re-running
-- TRUNCATE TABLE comments, views, likes RESTART IDENTITY;

DO $$
DECLARE
    acc_id INT;
    view_cnt INT;
    like_cnt INT;
    comment_cnt INT;
    sample_comments TEXT[] := ARRAY[
        'Incredible framing and natural lighting on this shot!',
        'Love the colors and composition here.',
        'Such a peaceful vibe, great capture.',
        'The textures and depth in this photo really stand out.',
        'Adding this location to my travel bucket list!',
        'Clean aesthetic and super sharp details.',
        'Golden hour light never disappoints.',
        'Really well balanced exposure across the whole frame.',
        'This perspective makes the scene feel so immersive.',
        'Awesome work—looking forward to seeing more from this series!',
        'The contrast and tones here are spot on.',
        'Makes me want to grab my camera and head outside.'
        ];
BEGIN
    FOR acc_id IN 1..40 LOOP
        view_cnt    := floor(random() * 101)::INT; -- 0 to 100
        like_cnt    := floor(random() * 101)::INT; -- 0 to 100
        comment_cnt := floor(random() * 101)::INT; -- 0 to 100

        -- 1. Random Views (unique posts per account)
        INSERT INTO views (account_id, post_id)
        SELECT acc_id, id
        FROM posts
        ORDER BY random()
        LIMIT view_cnt
        ON CONFLICT DO NOTHING;

        -- 2. Random Likes (unique posts per account)
        INSERT INTO likes (account_id, post_id)
        SELECT acc_id, id
        FROM posts
        ORDER BY random()
        LIMIT like_cnt
        ON CONFLICT DO NOTHING;

        -- 3. Random Comments (distinct random post evaluated per row)
        INSERT INTO comments (account_id, post_id, comment, created_at)
        SELECT
            acc_id,
            p.id,
            sample_comments[floor(random() * array_length(sample_comments, 1) + 1)::INT],
            TIMESTAMP '2025-03-01 00:00:00' + (random() * INTERVAL '14 days')
        FROM generate_series(1, comment_cnt) AS g
                 CROSS JOIN LATERAL (
            SELECT id FROM posts WHERE g IS NOT NULL ORDER BY random() LIMIT 1
            ) AS p;
    END LOOP;
END $$;

-- 4C. RANDOMIZED HAS_TAG (Links 1 to 15 random tags from all 50 tags to each post)
-- Optional: uncomment to clear existing tag mappings before re-running
-- TRUNCATE TABLE has_tag;

DO $$
DECLARE
    p_rec RECORD;
    tag_cnt INT;
BEGIN
    FOR p_rec IN SELECT id FROM posts LOOP
        tag_cnt := floor(random() * 15 + 1)::INT; -- 1 to 15 tags per post

        INSERT INTO has_tag (post_id, tag_id)
        SELECT p_rec.id, t.id
        FROM tags AS t
        ORDER BY random()
        LIMIT tag_cnt
        ON CONFLICT DO NOTHING;
    END LOOP;
END $$;