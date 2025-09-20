-- 공급망 탄소배출량 관리 시스템 샘플 데이터
-- 실제 자동차 산업 기준의 현실적인 데이터

-- 1. 업체 데이터 (Companies)
INSERT INTO companies (
    business_number, company_name, ceo_name, address, phone, email,
    tier_level, industry_type, employee_count, annual_revenue, is_active,
    created_at, updated_at, created_by, updated_by
) VALUES
-- OEM (완성차업체)
('105-81-39924', '현대자동차', '장재훈', '서울특별시 강남구 언주로 12', '02-746-1114', 'contact@hyundai.com',
 'OEM', '완성차 제조업', 75000, 1176000000000, true, NOW(), NOW(), 'system', 'system'),

-- 1차 협력사
('214-81-50234', '현대모비스', '정명식', '서울특별시 강남구 테헤란로 203', '02-2018-6114', 'contact@mobis.co.kr',
 'TIER1', '자동차부품 제조업', 30000, 456000000000, true, NOW(), NOW(), 'system', 'system'),
('208-81-45678', '현대위아', '조현식', '경기도 의왕시 철도박물관로 37', '031-596-6114', 'contact@hyundai-wia.com',
 'TIER1', '자동차부품 제조업', 15000, 120000000000, true, NOW(), NOW(), 'system', 'system'),
('134-81-12345', '한국델파이', '김대영', '경기도 화성시 향남읍 3·1만세로 67', '031-369-1000', 'contact@delphi.co.kr',
 'TIER1', '자동차부품 제조업', 8000, 35000000000, true, NOW(), NOW(), 'system', 'system'),

-- 2차 협력사
('123-81-67890', '동희산업', '이동희', '부산광역시 강서구 가락대로 1425', '051-832-7000', 'contact@donghee.co.kr',
 'TIER2', '자동차부품 제조업', 3500, 8500000000, true, NOW(), NOW(), 'system', 'system'),
('456-81-23456', '대원강업', '박대원', '경기도 평택시 청북읍 청북로 156', '031-682-3000', 'contact@daewon.co.kr',
 'TIER2', '철강 제조업', 2000, 4500000000, true, NOW(), NOW(), 'system', 'system'),
('789-81-34567', '세종공업', '최세종', '울산광역시 남구 테크노산업로 55', '052-289-7000', 'contact@sejong.co.kr',
 'TIER2', '자동차부품 제조업', 1800, 3200000000, true, NOW(), NOW(), 'system', 'system'),

-- 3차 협력사
('345-81-45678', '한국정밀', '김정밀', '경기도 안산시 단원구 성곡로 55', '031-491-2000', 'contact@kprecision.co.kr',
 'TIER3', '정밀부품 제조업', 800, 1200000000, true, NOW(), NOW(), 'system', 'system'),
('567-81-56789', '미래소재', '이미래', '충청남도 아산시 탕정면 탕정로 123', '041-530-5000', 'contact@future-materials.co.kr',
 'TIER3', '소재 제조업', 600, 850000000, true, NOW(), NOW(), 'system', 'system'),
('678-81-67890', '그린테크', '박그린', '경기도 시흥시 정왕동 시화산단로 101', '031-499-8000', 'contact@greentech.co.kr',
 'TIER3', '친환경부품 제조업', 400, 600000000, true, NOW(), NOW(), 'system', 'system');

-- 2. 사용자 데이터 (Users)
INSERT INTO users (
    username, password, email, full_name, phone, role, is_active, company_id,
    created_at, updated_at, created_by, updated_by
) VALUES
-- 슈퍼관리자
('superadmin', '$2a$10$rOkY3HS4V9L6TQr.NKJ7/euCMOYWU8yRZSgRYKU5s6QH.d.lF8F9C', 'superadmin@system.com', '시스템관리자', '010-0000-0000', 'SUPER_ADMIN', true, 1, NOW(), NOW(), 'system', 'system'),

-- 현대자동차 사용자
('hyundai_admin', '$2a$10$rOkY3HS4V9L6TQr.NKJ7/euCMOYWU8yRZSgRYKU5s6QH.d.lF8F9C', 'admin@hyundai.com', '장재훈', '010-1111-1111', 'COMPANY_ADMIN', true, 1, NOW(), NOW(), 'system', 'system'),
('hyundai_manager', '$2a$10$rOkY3HS4V9L6TQr.NKJ7/euCMOYWU8yRZSgRYKU5s6QH.d.lF8F9C', 'manager@hyundai.com', '김현대', '010-1111-2222', 'DATA_MANAGER', true, 1, NOW(), NOW(), 'system', 'system'),

-- 현대모비스 사용자
('mobis_admin', '$2a$10$rOkY3HS4V9L6TQr.NKJ7/euCMOYWU8yRZSgRYKU5s6QH.d.lF8F9C', 'admin@mobis.co.kr', '정명식', '010-2222-1111', 'COMPANY_ADMIN', true, 2, NOW(), NOW(), 'system', 'system'),
('mobis_manager', '$2a$10$rOkY3HS4V9L6TQr.NKJ7/euCMOYWU8yRZSgRYKU5s6QH.d.lF8F9C', 'manager@mobis.co.kr', '이모비스', '010-2222-2222', 'DATA_MANAGER', true, 2, NOW(), NOW(), 'system', 'system'),

-- 동희산업 사용자
('donghee_admin', '$2a$10$rOkY3HS4V9L6TQr.NKJ7/euCMOYWU8yRZSgRYKU5s6QH.d.lF8F9C', 'admin@donghee.co.kr', '이동희', '010-5555-1111', 'COMPANY_ADMIN', true, 5, NOW(), NOW(), 'system', 'system'),
('donghee_manager', '$2a$10$rOkY3HS4V9L6TQr.NKJ7/euCMOYWU8yRZSgRYKU5s6QH.d.lF8F9C', 'manager@donghee.co.kr', '김동희', '010-5555-2222', 'DATA_MANAGER', true, 5, NOW(), NOW(), 'system', 'system');

-- 3. 공급망 관계 (Supply Chains)
INSERT INTO supply_chains (
    upper_tier_company_id, lower_tier_company_id, status, contract_start_date, contract_end_date,
    business_scope, annual_transaction_amount, data_sharing_enabled, notes,
    created_at, updated_at, created_by, updated_by
) VALUES
-- 현대자동차 - 1차 협력사
(1, 2, 'ACTIVE', '2024-01-01', '2026-12-31', '모듈 및 시트 공급', 15000000000, true, '주요 모듈 공급업체', NOW(), NOW(), 'system', 'system'),
(1, 3, 'ACTIVE', '2024-01-01', '2026-12-31', '엔진 및 변속기 부품', 8000000000, true, '파워트레인 부품 공급', NOW(), NOW(), 'system', 'system'),
(1, 4, 'ACTIVE', '2024-01-01', '2025-12-31', '전자제어장치', 3500000000, true, '전자부품 공급업체', NOW(), NOW(), 'system', 'system'),

-- 1차 - 2차 협력사
(2, 5, 'ACTIVE', '2024-01-01', '2025-12-31', '시트 프레임 제조', 2500000000, true, '시트 부품 공급', NOW(), NOW(), 'system', 'system'),
(2, 6, 'ACTIVE', '2024-01-01', '2025-12-31', '강재 공급', 1800000000, true, '철강재료 공급', NOW(), NOW(), 'system', 'system'),
(3, 7, 'ACTIVE', '2024-01-01', '2025-12-31', '엔진 부품', 1500000000, true, '엔진 구성품 제조', NOW(), NOW(), 'system', 'system'),

-- 2차 - 3차 협력사
(5, 8, 'ACTIVE', '2024-01-01', '2025-12-31', '정밀가공부품', 800000000, true, '정밀부품 가공', NOW(), NOW(), 'system', 'system'),
(6, 9, 'ACTIVE', '2024-01-01', '2025-12-31', '특수강 소재', 600000000, true, '특수소재 공급', NOW(), NOW(), 'system', 'system'),
(7, 10, 'ACTIVE', '2024-01-01', '2025-12-31', '친환경 코팅', 400000000, true, '환경친화적 표면처리', NOW(), NOW(), 'system', 'system');

-- 4. 탄소배출계수 (Emission Factors)
INSERT INTO emission_factors (
    factor_name, category, emission_scope, factor_value, unit, region,
    valid_from, valid_to, source_organization, source_document, calculation_method, is_active,
    created_at, updated_at, created_by, updated_by
) VALUES
-- 한국 표준 배출계수
('한국 전력 배출계수', '전력', 'SCOPE2', 0.4781, 'kgCO2e/kWh', '한국', '2024-01-01', '2024-12-31', '한국환경공단', 'K-ETS 배출계수', '구매전력량 × 배출계수', true, NOW(), NOW(), 'system', 'system'),
('도시가스 배출계수', '연료', 'SCOPE1', 2.1772, 'kgCO2e/Nm³', '한국', '2024-01-01', '2024-12-31', '한국환경공단', 'K-ETS 배출계수', '사용량 × 배출계수', true, NOW(), NOW(), 'system', 'system'),
('휘발유 배출계수', '연료', 'SCOPE1', 2.0877, 'kgCO2e/L', '한국', '2024-01-01', '2024-12-31', 'IPCC 가이드라인', 'IPCC 2006', '연료사용량 × 배출계수', true, NOW(), NOW(), 'system', 'system'),
('경유 배출계수', '연료', 'SCOPE1', 2.5864, 'kgCO2e/L', '한국', '2024-01-01', '2024-12-31', 'IPCC 가이드라인', 'IPCC 2006', '연료사용량 × 배출계수', true, NOW(), NOW(), 'system', 'system'),
('LPG 배출계수', '연료', 'SCOPE1', 1.6583, 'kgCO2e/L', '한국', '2024-01-01', '2024-12-31', 'IPCC 가이드라인', 'IPCC 2006', '연료사용량 × 배출계수', true, NOW(), NOW(), 'system', 'system'),

-- Scope 3 배출계수
('철강 생산 배출계수', '원자재', 'SCOPE3', 1.8500, 'kgCO2e/kg', '글로벌', '2024-01-01', '2024-12-31', 'World Steel Association', 'WSA LCA 데이터', '원자재 사용량 × 배출계수', true, NOW(), NOW(), 'system', 'system'),
('알루미늄 생산 배출계수', '원자재', 'SCOPE3', 8.2400, 'kgCO2e/kg', '글로벌', '2024-01-01', '2024-12-31', 'International Aluminium Institute', 'IAI LCA 데이터', '원자재 사용량 × 배출계수', true, NOW(), NOW(), 'system', 'system'),
('플라스틱 생산 배출계수', '원자재', 'SCOPE3', 3.4500, 'kgCO2e/kg', '글로벌', '2024-01-01', '2024-12-31', 'PlasticsEurope', 'Eco-profiles', '원자재 사용량 × 배출계수', true, NOW(), NOW(), 'system', 'system'),

-- 운송 배출계수
('육상운송 배출계수', '운송', 'SCOPE3', 0.1250, 'kgCO2e/톤·km', '한국', '2024-01-01', '2024-12-31', '한국교통연구원', '국가 LCI DB', '운송량 × 거리 × 배출계수', true, NOW(), NOW(), 'system', 'system'),
('해상운송 배출계수', '운송', 'SCOPE3', 0.0148, 'kgCO2e/톤·km', '글로벌', '2024-01-01', '2024-12-31', 'IMO', 'IMO GHG Study', '운송량 × 거리 × 배출계수', true, NOW(), NOW(), 'system', 'system');

-- 5. 탄소배출량 데이터 (Carbon Emissions) - 2024년 데이터
INSERT INTO carbon_emissions (
    company_id, reporting_year, reporting_month, emission_scope, emission_category,
    emission_amount, activity_data, emission_factor, unit, calculation_method, data_source,
    verification_status, status, notes,
    created_at, updated_at, created_by, updated_by
) VALUES
-- 현대자동차 (2024년 1월)
(1, 2024, 1, 'SCOPE1', 'STATIONARY_COMBUSTION', 15420.500, 7084.2, 2.1772, 'Nm³', '도시가스 사용량 × 배출계수', '사내 계량시스템', 'VERIFIED', 'APPROVED', '울산공장 보일러 연료', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(1, 2024, 1, 'SCOPE1', 'MOBILE_COMBUSTION', 2840.750, 1361.5, 2.0877, 'L', '휘발유 사용량 × 배출계수', '주유 영수증', 'VERIFIED', 'APPROVED', '사업용 차량 연료', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(1, 2024, 1, 'SCOPE2', 'PURCHASED_ELECTRICITY', 89650.200, 187562.8, 0.4781, 'kWh', '구매전력량 × 전력배출계수', '한국전력공사 고지서', 'VERIFIED', 'APPROVED', '전 사업장 전력사용', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(1, 2024, 1, 'SCOPE3', 'PURCHASED_GOODS', 125800.400, 68000.0, 1.8500, 'kg', '철강구매량 × 철강배출계수', '구매시스템 데이터', 'VERIFIED', 'APPROVED', '철강재료 구매', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),

-- 현대모비스 (2024년 1월)
(2, 2024, 1, 'SCOPE1', 'STATIONARY_COMBUSTION', 5240.300, 2406.8, 2.1772, 'Nm³', '도시가스 사용량 × 배출계수', '사내 계량시스템', 'VERIFIED', 'APPROVED', '공장 난방 및 공정용', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),
(2, 2024, 1, 'SCOPE1', 'MOBILE_COMBUSTION', 1520.400, 728.3, 2.0877, 'L', '휘발유 사용량 × 배출계수', '주유 영수증', 'VERIFIED', 'APPROVED', '영업용 차량', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),
(2, 2024, 1, 'SCOPE2', 'PURCHASED_ELECTRICITY', 45680.100, 95542.1, 0.4781, 'kWh', '구매전력량 × 전력배출계수', '한국전력공사 고지서', 'VERIFIED', 'APPROVED', '생산설비 전력', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),
(2, 2024, 1, 'SCOPE3', 'PURCHASED_GOODS', 38400.600, 20768.1, 1.8500, 'kg', '철강구매량 × 철강배출계수', '구매시스템 데이터', 'VERIFIED', 'APPROVED', '부품제조용 철강', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),

-- 동희산업 (2024년 1월)
(5, 2024, 1, 'SCOPE1', 'STATIONARY_COMBUSTION', 1850.200, 849.7, 2.1772, 'Nm³', '도시가스 사용량 × 배출계수', '사내 계량시스템', 'VERIFIED', 'APPROVED', '열처리 공정', NOW(), NOW(), 'donghee_manager', 'donghee_manager'),
(5, 2024, 1, 'SCOPE1', 'MOBILE_COMBUSTION', 420.100, 201.2, 2.0877, 'L', '휘발유 사용량 × 배출계수', '주유 영수증', 'VERIFIED', 'APPROVED', '운반차량', NOW(), NOW(), 'donghee_manager', 'donghee_manager'),
(5, 2024, 1, 'SCOPE2', 'PURCHASED_ELECTRICITY', 12840.500, 26862.4, 0.4781, 'kWh', '구매전력량 × 전력배출계수', '한국전력공사 고지서', 'VERIFIED', 'APPROVED', '제조설비 전력', NOW(), NOW(), 'donghee_manager', 'donghee_manager'),
(5, 2024, 1, 'SCOPE3', 'PURCHASED_GOODS', 8650.300, 4675.8, 1.8500, 'kg', '철강구매량 × 철강배출계수', '구매시스템 데이터', 'VERIFIED', 'APPROVED', '원자재 구매', NOW(), NOW(), 'donghee_manager', 'donghee_manager');

-- 6. 부품 LCA 데이터 (Part LCA)
INSERT INTO part_lca (
    carbon_emission_id, part_code, part_name, part_category, lifecycle_stage,
    emission_amount, quantity, unit, weight, material, manufacturing_location,
    transportation_distance, calculation_method, data_source, notes,
    created_at, updated_at, created_by, updated_by
) VALUES
-- 현대자동차 부품 LCA
(4, 'HMC-ST-001', '프론트 도어 프레임', '차체부품', 'RAW_MATERIAL', 245.80, 1.0, 'ea', 12.5, '고강도강', '포항', 350.0, 'LCA DB 기반 계산', '국가 LCI DB', '고강도강 프레임', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(4, 'HMC-ST-002', '리어 범퍼', '외장부품', 'MANUFACTURING', 38.50, 1.0, 'ea', 4.2, 'ABS 플라스틱', '울산', 0.0, '제조공정 에너지 소비', '사내 데이터', '사출성형 공정', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(4, 'HMC-EN-003', '실린더 헤드', '엔진부품', 'RAW_MATERIAL', 125.60, 1.0, 'ea', 18.5, '알루미늄합금', '김해', 180.0, '알루미늄 LCA 데이터', '국제 LCA DB', '다이캐스팅 제품', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),

-- 현대모비스 부품 LCA
(8, 'MOB-SE-001', '운전석 시트프레임', '시트부품', 'RAW_MATERIAL', 89.40, 1.0, 'ea', 8.8, '고강도강', '광주', 250.0, 'EPD 기반 계산', '국가 LCI DB', '시트 골격구조', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),
(8, 'MOB-SE-002', '시트 쿠션', '시트부품', 'MANUFACTURING', 45.20, 1.0, 'ea', 3.5, '우레탄폼', '안산', 0.0, '발포공정 에너지', '사내 데이터', '몰드 발포공정', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),
(8, 'MOB-EL-003', 'ECU 하우징', '전자부품', 'RAW_MATERIAL', 28.90, 1.0, 'ea', 2.1, '마그네슘합금', '평택', 120.0, 'Mg 합금 LCA', '국제 LCA DB', '다이캐스팅 케이스', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),

-- 동희산업 부품 LCA
(12, 'DH-BK-001', '브레이크 디스크', '제동부품', 'RAW_MATERIAL', 15.80, 1.0, 'ea', 4.2, '주철', '부산', 80.0, '주철 LCA 데이터', '국가 LCI DB', '회주철 소재', NOW(), NOW(), 'donghee_manager', 'donghee_manager'),
(12, 'DH-BK-002', '브레이크 패드', '제동부품', 'MANUFACTURING', 8.40, 4.0, 'ea', 0.8, '복합재료', '부산', 0.0, '소결공정 에너지', '사내 데이터', '마찰재 소결', NOW(), NOW(), 'donghee_manager', 'donghee_manager'),
(12, 'DH-SP-003', '서스펜션 스프링', '현가부품', 'RAW_MATERIAL', 22.10, 1.0, 'ea', 2.8, '스프링강', '창원', 150.0, '특수강 LCA', '제강협회 DB', '고탄소강 스프링', NOW(), NOW(), 'donghee_manager', 'donghee_manager');

-- 7. 챗봇 세션 샘플 데이터
INSERT INTO chat_sessions (
    user_id, session_title, status, last_message_at, message_count, ai_provider,
    created_at, updated_at, created_by, updated_by
) VALUES
(3, 'Scope 3 배출량 계산 문의', 'ACTIVE', NOW(), 5, 'OpenAI', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(5, '부품 LCA 데이터 입력 도움', 'ACTIVE', NOW(), 8, 'Gemini', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),
(7, '배출계수 선택 가이드', 'ARCHIVED', DATE_SUB(NOW(), INTERVAL 2 DAY), 12, 'Claude', NOW(), NOW(), 'donghee_manager', 'donghee_manager');

-- 8. 챗봇 메시지 샘플 데이터
INSERT INTO chat_messages (
    chat_session_id, message_type, content, response_time_ms, token_count, ai_model,
    created_at, updated_at, created_by, updated_by
) VALUES
-- 첫 번째 세션 메시지
(1, 'USER', 'Scope 3 배출량 중 구매 제품/서비스 카테고리 계산 방법을 알려주세요.', NULL, NULL, NULL, NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(1, 'ASSISTANT', '구매 제품/서비스(Scope 3 카테고리 1) 계산 방법을 안내드리겠습니다.\n\n**기본 계산식:**\n배출량 = 구매금액 × 지출기반 배출계수\n또는\n배출량 = 구매량 × 제품별 배출계수\n\n**필요한 데이터:**\n1. 구매 제품/서비스별 금액 또는 물량\n2. 해당 제품/서비스의 배출계수\n3. 구매처 정보 및 원산지\n\n**주의사항:**\n- 자본재는 별도 카테고리(Scope 3-2)로 분류\n- 연료/에너지는 Scope 3-3으로 별도 관리\n- 데이터 품질에 따라 계산 방법 선택\n\n더 구체적인 계산이 필요하시면 구매 품목을 알려주세요.', 1250, 185, 'gpt-4o-mini', NOW(), NOW(), 'system', 'system'),

-- 두 번째 세션 메시지
(2, 'USER', '자동차 시트 부품의 LCA 데이터를 어떻게 입력하나요?', NULL, NULL, NULL, NOW(), NOW(), 'mobis_manager', 'mobis_manager'),
(2, 'ASSISTANT', '자동차 시트 부품 LCA 데이터 입력 방법을 안내드리겠습니다.\n\n**입력 순서:**\n1. **부품 기본정보**\n   - 부품코드: 사내 관리번호\n   - 부품명: 정확한 명칭\n   - 카테고리: 시트부품 선택\n\n2. **생명주기 단계별 입력**\n   - 원자재 추출: 철강, 플라스틱, 우레탄 등\n   - 제조: 용접, 사출성형, 발포공정 등\n   - 운송: 공급업체에서 공장까지\n   - 사용: 차량 생애주기 동안\n   - 폐기: 재활용/소각/매립\n\n3. **데이터 소스**\n   - 국가 LCI DB 우선 사용\n   - 공급업체 EPD 활용\n   - 사내 측정 데이터\n\n**시트 주요 구성품:**\n- 프레임(철강): 1.85 kgCO2e/kg\n- 쿠션/등받이(우레탄): 3.2 kgCO2e/kg\n- 커버(직물): 2.1 kgCO2e/kg\n\n입력 화면에서 단계별로 진행하시면 됩니다.', 1850, 245, 'gemini-1.5-flash', NOW(), NOW(), 'system', 'system');

-- 추가 월별 데이터 (2024년 2월~12월) - 주요 업체만
-- 현대자동차 2024년 2월
INSERT INTO carbon_emissions (
    company_id, reporting_year, reporting_month, emission_scope, emission_category,
    emission_amount, activity_data, emission_factor, unit, calculation_method, data_source,
    verification_status, status, notes,
    created_at, updated_at, created_by, updated_by
) VALUES
(1, 2024, 2, 'SCOPE1', 'STATIONARY_COMBUSTION', 14580.300, 6695.4, 2.1772, 'Nm³', '도시가스 사용량 × 배출계수', '사내 계량시스템', 'VERIFIED', 'APPROVED', '2월 보일러 연료', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(1, 2024, 2, 'SCOPE2', 'PURCHASED_ELECTRICITY', 92450.600, 193421.5, 0.4781, 'kWh', '구매전력량 × 전력배출계수', '한국전력공사 고지서', 'VERIFIED', 'APPROVED', '2월 전력사용', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(1, 2024, 2, 'SCOPE3', 'PURCHASED_GOODS', 118900.200, 64270.4, 1.8500, 'kg', '철강구매량 × 철강배출계수', '구매시스템 데이터', 'VERIFIED', 'APPROVED', '2월 철강재료', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager');

-- 연간 집계를 위한 추가 데이터 포인트들 (간소화)
INSERT INTO carbon_emissions (company_id, reporting_year, reporting_month, emission_scope, emission_category, emission_amount, activity_data, emission_factor, unit, calculation_method, data_source, verification_status, status, created_at, updated_at, created_by, updated_by) VALUES
(1, 2024, 3, 'SCOPE1', 'STATIONARY_COMBUSTION', 13890.750, 6378.2, 2.1772, 'Nm³', '도시가스 사용량 × 배출계수', '사내 계량시스템', 'VERIFIED', 'APPROVED', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(1, 2024, 3, 'SCOPE2', 'PURCHASED_ELECTRICITY', 88920.400, 186051.3, 0.4781, 'kWh', '구매전력량 × 전력배출계수', '한국전력공사 고지서', 'VERIFIED', 'APPROVED', NOW(), NOW(), 'hyundai_manager', 'hyundai_manager'),
(2, 2024, 2, 'SCOPE1', 'STATIONARY_COMBUSTION', 4980.200, 2286.5, 2.1772, 'Nm³', '도시가스 사용량 × 배출계수', '사내 계량시스템', 'VERIFIED', 'APPROVED', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),
(2, 2024, 2, 'SCOPE2', 'PURCHASED_ELECTRICITY', 47250.800, 98825.1, 0.4781, 'kWh', '구매전력량 × 전력배출계수', '한국전력공사 고지서', 'VERIFIED', 'APPROVED', NOW(), NOW(), 'mobis_manager', 'mobis_manager'),
(5, 2024, 2, 'SCOPE1', 'STATIONARY_COMBUSTION', 1765.400, 810.8, 2.1772, 'Nm³', '도시가스 사용량 × 배출계수', '사내 계량시스템', 'VERIFIED', 'APPROVED', NOW(), NOW(), 'donghee_manager', 'donghee_manager'),
(5, 2024, 2, 'SCOPE2', 'PURCHASED_ELECTRICITY', 13140.200, 27490.2, 0.4781, 'kWh', '구매전력량 × 전력배출계수', '한국전력공사 고지서', 'VERIFIED', 'APPROVED', NOW(), NOW(), 'donghee_manager', 'donghee_manager');

COMMIT;