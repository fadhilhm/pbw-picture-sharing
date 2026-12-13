-- 1. ACCOUNTS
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
('mia_thompson', 'Mia Thompson', 'mia@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '/images/profiles/default.png', true, '2026-03-11 14:22:45', 'user');

-- 2. POSTS
INSERT INTO posts (account_id, url_image, title, description, created_at) VALUES
-- Account 1
(1, 'https://picsum.photos/id/10/800/600', 'Morning Mist Over Pine Valley', 'Captured just after sunrise when fog still clung to the lower ridge.', '2025-02-10 06:30:00'),
(1, 'https://picsum.photos/id/11/800/600', 'Quiet Creek in the Highlands', 'Crystal clear mountain water flowing smoothly over mossy boulders.', '2025-02-11 08:15:00'),

-- Account 2
(2, 'https://picsum.photos/id/15/800/600', 'Hidden Waterfall Trail', 'A short hike through dense ferns leads straight to this cascade.', '2025-02-10 09:00:00'),
(2, 'https://picsum.photos/id/16/800/600', 'Distant Headland in Blue Haze', 'Looking out across the strait toward the silhouette of outer islands.', '2025-02-11 10:45:00'),

-- Account 3
(3, 'https://picsum.photos/id/20/800/600', 'Minimalist Desk Setup 2025', 'Clean workspace essentials arranged for deep focus and daily writing.', '2025-02-10 11:30:00'),
(3, 'https://picsum.photos/id/21/800/600', 'Vintage Leather Boots', 'Well-worn craftsmanship ready for another season of weekend travel.', '2025-02-11 13:20:00'),
(3, 'https://picsum.photos/id/22/800/600', 'Commuter Rush on Rainy Pavement', 'Long-exposure street frame capturing umbrellas and city reflections.', '2025-02-12 18:05:00'),

-- Account 4
(4, 'https://picsum.photos/id/26/800/600', 'Everyday Carry Flat Lay', 'Watch, sunglasses, and analog accessories laid out before heading out.', '2025-02-10 10:05:00'),

-- Account 5
(5, 'https://picsum.photos/id/36/800/600', 'Analog Camera Gear Study', 'Mechanical dials and classic lenses disassembled for routine cleaning.', '2025-02-10 14:20:00'),
(5, 'https://picsum.photos/id/37/800/600', 'Turquoise Cove from Above', 'Clear shallow water revealing sandy patterns along a quiet inlet.', '2025-02-11 12:00:00'),
(5, 'https://picsum.photos/id/39/800/600', 'Vinyl Turntable Evening Session', 'Warm analog sound spinning classic jazz records after sunset.', '2025-02-12 20:15:00'),
(5, 'https://picsum.photos/id/40/800/600', 'Curious Cat Close-Up Portrait', 'Sharp whiskers and amber eyes caught in soft window light.', '2025-02-13 16:05:00'),

-- Account 6
(6, 'https://picsum.photos/id/42/800/600', 'Corner Cafe Window Seat', 'Quiet afternoon reading spot overlooking a tree-lined avenue.', '2025-02-10 15:45:00'),

-- Account 7
(7, 'https://picsum.photos/id/50/800/600', 'Harbor Sailboats at Anchor', 'Masts gently swaying in the marina under a bright morning sky.', '2025-02-10 08:05:00'),
(7, 'https://picsum.photos/id/54/800/600', 'High Ridge Overlook', 'Panoramic view across rolling mountain valleys after a summer storm.', '2025-02-11 16:50:00'),
(7, 'https://picsum.photos/id/55/800/600', 'Wildflowers by the Timber Fence', 'Bright purple blooms thriving along the edge of a rustic pasture.', '2025-02-12 10:15:00');

-- 3. TAGS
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

-- 4. HAS_TAG
INSERT INTO has_tag (post_id, tag_id) VALUES
  (1, 1), (1, 9), (2, 1), (2, 2), (3, 1), (3, 3), (4, 9), (4, 3), (5, 1), (5, 2),
  (6, 1), (6, 3), (7, 3), (7, 9), (8, 1), (8, 2), (9, 1), (9, 2), (10, 1), (10, 9),
  (11, 7), (12, 3), (13, 5), (14, 4), (15, 1),
  (16, 4);

-- 5. COMMENTS
INSERT INTO comments (account_id, post_id, comment, created_at) VALUES
-- Account 1
(1, 7, 'The blue haze across the islands gives this frame awesome depth.', '2025-02-15 08:10:00'),
(1, 10, 'Those sunbeams cutting through the canopy look unreal!', '2025-02-15 08:15:00'),
(1, 15, 'Love the soft colors on those blossoms, super clean shot.', '2025-02-15 08:20:00'),
-- Account 2
(2, 12, 'Great timing with the tide receding over the rocks.', '2025-02-15 09:05:00'),
(2, 15, 'Spring vibes in full force here, gorgeous framing.', '2025-02-15 09:10:00'),
-- Account 6
(6, 4, 'Warm golden tones across the water look so tranquil.', '2025-02-15 13:20:00'),
-- Account 7
(7, 2, 'You can almost hear the creek flowing over those stones.', '2025-02-15 14:15:00'),
(7, 9, 'Sharp macro detail on every single dewdrop.', '2025-02-15 14:20:00'),
-- Account 8
(8, 7, 'Really nice sense of scale looking out toward the headland.', '2025-02-15 15:15:00'),
(8, 14, 'Analog notebooks always feel more personal than digital notes.', '2025-02-15 15:20:00'),
-- Account 9
(9, 5, 'Powerful ocean spray against the dark basalt rock.', '2025-02-15 16:10:00'),
(9, 12, 'Low tide textures along the shore look fantastic.', '2025-02-15 16:15:00'),
-- Account 10
(10, 2, 'The moss on those boulders adds such rich green tones.', '2025-02-15 17:00:00'),
(10, 5, 'Dramatic coastal composition—love the contrast.', '2025-02-15 17:05:00'),
(10, 10, 'Sunbeams through forest trees never fail to impress.', '2025-02-15 17:10:00');

-- 6. VIEWS
INSERT INTO views (account_id, post_id) VALUES
-- Account 1 (4 views)
(1, 6), (1, 7), (1, 10), (1, 15),
-- Account 2 (2 views)
(2, 12), (2, 15),
-- Account 3 (2 views)
(3, 1), (3, 8),
-- Account 5 (2 views)
(5, 3), (5, 14),
-- Account 6 (3 views)
(6, 4), (6, 9), (6, 16),
-- Account 7 (2 views)
(7, 2), (7, 13),
-- Account 9 (2 views)
(9, 5), (9, 12),
-- Account 10 (2 views)
(10, 2), (10, 10);

-- 7. LIKES
INSERT INTO likes (account_id, post_id) VALUES
-- Account 1 (3 likes)
(1, 7), (1, 10), (1, 15),
-- Account 2 (1 like)
(2, 12),
-- Account 3 (2 likes)
(3, 1), (3, 8),
-- Account 5 (1 like)
(5, 3),
-- Account 6 (2 likes)
(6, 4), (6, 9),
-- Account 7 (1 like)
(7, 2),
-- Account 9 (1 like)
(9, 5),
-- Account 10 (4 likes)
(10, 2), (10, 5), (10, 10), (10, 11);