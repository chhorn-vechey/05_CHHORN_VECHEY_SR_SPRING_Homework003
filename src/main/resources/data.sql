INSERT INTO venues (venue_name, location) VALUES
    ('Factory Phnom Penh', 'Meanchey, Phnom Penh'),
    ('Cambodia-Korea Cooperation Center (CKCC)', 'Toul Kork, Phnom Penh'),
    ('Raintree Cambodia', 'Daun Penh, Phnom Penh'),
    ('Sokha Convention Center', 'Siem Reap'),
    ('Angkor Innovation Hub', 'Battambang');

INSERT INTO attendees (attendee_name, email) VALUES
    ('Rithy Chan', 'rithy.c@example.com.kh'),
    ('Sopheap Meas', 'sopheap.m@sabay.com'),
    ('Kesor Chhorn', 'kesor.dev@startup.kh'),
    ('Oudom Sok', 'oudom.sok@techmail.com'),
    ('Serey Keo', 'serey.keo@innovate.kh');

INSERT INTO events (event_name, event_date, venue_id) VALUES
    ('Phnom Penh Startup Weekend', '2026-05-12', 1),
    ('CamTech Summit 2026', '2026-06-20', 3),
    ('Angkor Digital Nomad Expo', '2026-08-15', 4);

INSERT INTO event_attendee (event_id, attendee_id) VALUES
    (1, 1),
    (1, 3),
    (2, 2),
    (2, 4),
    (3, 1),
    (3, 2);