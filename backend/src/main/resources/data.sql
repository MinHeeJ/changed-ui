INSERT INTO cms_user (username, password, role, active, created_by, updated_by, del_flag)
VALUES ('admin', '$2a$10$16cmmbvTocQbLNQ1EJD0Rem1UTQBcnW3Wv2YvjR0VGzAgTbmkmMhO', 'ADMIN', TRUE, 'system', 'system', FALSE)
ON CONFLICT (username) DO NOTHING;

INSERT INTO cms_folder (folder_code, parent_folder_code, title, description, active, sort, created_by, updated_by, del_flag)
VALUES
    ('NOTICE', '-1', '공지사항', '서비스 공지와 업데이트를 관리하는 폴더', TRUE, 1, 'system', 'system', FALSE),
    ('GUIDE', '-1', '가이드', '사용자 안내 문서를 관리하는 폴더', TRUE, 2, 'system', 'system', FALSE),
    ('GENERAL', '-1', '일반', '일반 게시글을 관리하는 폴더', TRUE, 3, 'system', 'system', FALSE)
ON CONFLICT (folder_code) DO NOTHING;

INSERT INTO cms_article (article_code, folder_code, title, content_md, status, published_at, sort, created_by, updated_by, del_flag)
VALUES
    (
        'NOTICE001',
        'NOTICE',
        'CMS 오픈 안내',
        '# CMS 오픈 안내\n\nCMS 서비스가 정식 오픈했습니다.\n\n## 주요 내용\n- 폴더 기반 콘텐츠 관리\n- 관리자/포털 영역 분리\n- Markdown 본문 지원',
        'PUBLISHED',
        CURRENT_TIMESTAMP,
        1,
        'system',
        'system',
        FALSE
    ),
    (
        'NOTICE002',
        'NOTICE',
        '정기 점검 일정',
        '# 정기 점검 일정\n\n매주 수요일 새벽 2시에 정기 점검이 진행됩니다.\n\n## 참고\n점검 중에는 관리자 로그인과 게시글 조회가 제한될 수 있습니다.',
        'PUBLISHED',
        CURRENT_TIMESTAMP,
        2,
        'system',
        'system',
        FALSE
    ),
    (
        'GUIDE001',
        'GUIDE',
        '첫 게시글 작성 가이드',
        '# 첫 게시글 작성 가이드\n\n관리자 화면에서 새 게시글 버튼을 눌러 글을 작성할 수 있습니다.\n\n## 단계\n1. 폴더 선택\n2. 제목 입력\n3. Markdown 본문 작성\n4. 저장 후 발행',
        'PUBLISHED',
        CURRENT_TIMESTAMP,
        1,
        'system',
        'system',
        FALSE
    ),
    (
        'GUIDE002',
        'GUIDE',
        '폴더 관리 가이드',
        '# 폴더 관리 가이드\n\n폴더는 루트와 하위 폴더 구조로 관리됩니다.\n\n## 주의사항\n- 하위 폴더가 있으면 삭제할 수 없습니다.\n- 게시글이 있으면 삭제할 수 없습니다.',
        'PUBLISHED',
        CURRENT_TIMESTAMP,
        2,
        'system',
        'system',
        FALSE
    ),
    (
        'GENERAL001',
        'GENERAL',
        '운영팀 소개',
        '# 운영팀 소개\n\nCMS 운영팀은 콘텐츠 품질과 서비스 안정성을 담당합니다.\n\n## 역할\n- 콘텐츠 검수\n- 게시 일정 관리\n- 사용자 문의 대응',
        'PUBLISHED',
        CURRENT_TIMESTAMP,
        1,
        'system',
        'system',
        FALSE
    ),
    (
        'GENERAL002',
        'GENERAL',
        '자주 묻는 질문',
        '# 자주 묻는 질문\n\n자주 묻는 질문을 정리했습니다.\n\n## FAQ\n- 초안은 포털에 노출되지 않습니다.\n- 발행 후 수정하면 다시 초안으로 전환됩니다.',
        'PUBLISHED',
        CURRENT_TIMESTAMP,
        2,
        'system',
        'system',
        FALSE
    )
ON CONFLICT (article_code) DO NOTHING;
