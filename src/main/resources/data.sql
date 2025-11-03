-- 초기 데이터 삽입
INSERT INTO foods (name, description, price, category, image_url, is_available, created_at, updated_at) VALUES 
('김치찌개', '매콤하고 시원한 김치찌개', 8000.00, '한식', 'https://example.com/kimchi-jjigae.jpg', true, NOW(), NOW()),
('불고기', '달콤한 양념의 불고기', 12000.00, '한식', 'https://example.com/bulgogi.jpg', true, NOW(), NOW()),
('피자 마르게리타', '토마토와 모짜렐라 치즈의 클래식 피자', 15000.00, '양식', 'https://example.com/pizza-margherita.jpg', true, NOW(), NOW()),
('초밥 세트', '신선한 생선으로 만든 초밥 세트', 20000.00, '일식', 'https://example.com/sushi-set.jpg', true, NOW(), NOW()),
('짜장면', '진한 춘장 소스의 짜장면', 6000.00, '중식', 'https://example.com/jjajangmyeon.jpg', false, NOW(), NOW());
