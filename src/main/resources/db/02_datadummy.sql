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