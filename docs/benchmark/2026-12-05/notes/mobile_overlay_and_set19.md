# TFT 모바일·인게임 오버레이 보조 UX와 Set 19 표시 방식 (조사 시점 2026-12-05)

표기 — [정적]: 게임 전에 알 수 있는 고정 참조 데이터 / [수동]: 사용자가 게임 중 직접 입력·체크해야 하는 기능 / [실시간]: 게임 상태(보드·상점·골드 등)를 읽어야 하는 기능 / [사후]: 게임이 끝난 뒤 복기. 이 태그는 출처가 붙인 것이 아니라 조사자가 출처의 기능 설명을 보고 붙인 분류이며, '(추정)'이 붙은 태그는 동작 방식을 확인하지 못한 것이다. "(검색 스니펫)"은 본문을 열지 못하고 검색 결과 요약으로만 본 출처, "(출시 전)"은 2026-12-01 이전 PBE·공개 정보 기준 출처다.

## 1. 모바일·PC TFT 오버레이/보조 도구와 게임 중에 쓰이는 기능

### Takeaway
PC에서는 OP.GG Desktop과 TFTAcademy(둘 다 변경 기록으로 확인)가 게임 상태를 읽는 모루·아이템 추천, 상점 표시, 인게임 플래너를 띄우고, Mobalytics·MetaBot도 게임 중 증강 추천·아이템 조합표·리롤 확률을 내세운다(검색 스니펫 기준). Set 19 지원과 '고정 덱 해금 아이콘'을 출시 주간(11-26~12-02)에 붙인 것은 TFTAcademy 변경 기록에서만 확인됐고, OP.GG 3.4.0(11-23) 노트에는 Set 19 언급이 없다. 모바일은 Google Play에 '플로팅 창으로 덱 가이드 보기 + 팀 코드 복사' 수준의 비공식 앱 몇 개가 보일 뿐 게임 상태를 읽는 모바일 오버레이는 확인되지 않았고, 플레이어가 어떤 기능을 실제로 많이 쓰는지에 대한 사용 데이터는 찾지 못했다.

### Cited Findings
**PC 오버레이**
- OP.GG for Desktop 3.4.0(2026-11-23, Windows 기준): 모루를 열면 선택지마다 맞는 챔피언을 보여 주고 '내 보드에 가장 좋은 선택'을 표시하는 Anvil Item Recommender 추가(일반·Enhanced 오버레이 모두) [실시간] — [OP.GG Desktop 3.4.0 패치노트](https://op.gg/desktop/en/patch-notes/2026.11.23-v3.4.0)
- 같은 버전: 보드 챔피언이 이미 든 아이템에 맞춰 조합을 제안하는 Item Combo Recommender [실시간], 오버레이 증강 추천은 사용자가 'Shop Highlights'에서 고른 덱을 기준으로 함 [정적 덱 선택 + 게임 중 표시], 시즌 보상 오버레이가 게임 중 자동으로 열리고 관련 증강을 고르거나 시너지가 켜지면 해당 탭으로 저절로 전환 [실시간] — [OP.GG Desktop 3.4.0 패치노트](https://op.gg/desktop/en/patch-notes/2026.11.23-v3.4.0)
- 같은 버전: TFT용 Enhanced Overlay 단축키를 Tab 한 키로 바꾸고 단축키·사용법을 컨트롤 박스 아래에 상시 표시, 4K·1440p 등 게임 창 해상도에 맞춰 패널 크기 조정, '보유 챔피언만 보기' 필터(보유 챔피언이 회색으로 보이던 버그 수정) [실시간] — [OP.GG Desktop 3.4.0 패치노트](https://op.gg/desktop/en/patch-notes/2026.11.23-v3.4.0)
- 같은 버전 앱 화면: 챔피언을 고르면 상위 6개 아이템 조합, 아이템을 고르면 맞는 2·3코어 추천, OP~D 티어리스트를 공유 코드로 공유, 증강 통계 재설계, 팀 빌더, 덱 복사 시 팀 코드를 클립보드로 복사 [정적]. 이 패치노트에는 Set 19·해금 추적·영웅 증강 언급이 없다 — [OP.GG Desktop 3.4.0 패치노트](https://op.gg/desktop/en/patch-notes/2026.11.23-v3.4.0)
- OP.GG Desktop 한국어 패치노트 목록에 'TFT 시너지 빌드업 추천 오버레이 추가' 항목이 있다(버전·날짜 미확인, 검색 스니펫) — [OP.GG 데스크톱 패치노트(한국어)](https://op.gg/desktop/ko/patch-notes)
- TFTAcademy 오버레이 변경 기록: 0.9.26(2026-11-26) Set 19 지원 추가와 Set 19 빌더·인게임 플래너의 '특성 악기 그림' 누락 수정, 0.9.27(12-01) 고정 덱(pinned comps)에 해금 챔피언 아이콘 추가·경제 리포트 카드 개선, 0.9.28(12-02) Set 19를 기본 세트로 전환·오버레이 버튼과 기본 위치 변경·'All That Shimmers' 모루 팁을 모루 3종 모두로 확대, 0.9.29(12-02) 버그 수정 — [TFTAcademy Overlay Updates](https://tftacademy.com/overlay/updates)
- TFTAcademy 오버레이 상시 기능: 인게임 플래너(특성 구간 표시, 3성 버튼, 커스텀 덱 저장) [수동(추정)], 고정 덱 [정적], 웹사이트 추천 기반 상점 마커(표시 전용으로 변경) [실시간], 추천 증강과 숨기기 버튼 [정적 덱 기준(추정)], 추천 아이템과 5-4 단계 아이템 티어 배치 [정적(추정)], 스테이지 팁(설정에서 숨김 가능) [정적(추정)], 경제(Econ)·운(Luck) 점수와 게임이 끝난 단계로 매기는 경제 리포트 카드 [사후], 리플레이 [사후], 세트 전환 토글 — [TFTAcademy Overlay Updates](https://tftacademy.com/overlay/updates)
- Mobalytics: 컴패니언 앱이 모든 아이템 조합법과 챔피언별로 잘 맞는 아이템을 보여 준다고 소개하고, TFT 앱이 Overwolf 플랫폼을 프레임워크로 쓴다고 밝힌다(검색 스니펫) — [Mobalytics 앱 다운로드](https://mobalytics.gg/tft/glp/app-download); 홍보 링크 제목은 '게임 안에서 증강 추천과 덱 가이드'를 내세운다 — [Mobalytics 홍보 링크](https://moba.lol/3PxSdbz), [Mobalytics Overwolf 다운로드](https://mobalytics.gg/tft/glp/overwolf-download)
- MetaBot.GG Desktop: 골드를 쓰기 전에 원하는 유닛을 뽑을 확률을 계산하는 Rolldown Odds [수동(추정) — 게임 상태를 읽는지 미확인], Custom Set Creator, Team Builder, 아이템 조합법(Item Recipes) 오버레이 [정적]를 내세우며, Overwolf 기반으로 Riot 가이드라인 안에서 동작하고 Vanguard와 호환된다고 자체 주장(검색 스니펫, Riot 확인 아님) — [MetaBot.GG](https://metabot.gg/en/download/teamfight-tactics)
- Blitz: 덱, 드롭(뽑기) 확률, 읽기 쉬운 아이템 오버레이를 보여 준다는 기사(날짜 미상이라 낡았을 수 있음, 검색 스니펫) — [Dot Esports](https://dotesports.com/tft/news/best-teamfight-tactics-overlays)
- 오픈소스 'TFT-Overlay'(아이템 조합 치트시트형으로 알려진 오래된 프로젝트, 본문 미확인) — [GitHub golol/TFT-Overlay](https://github.com/golol/TFT-Overlay)

**모바일(Android/iOS)**
- 'Team Builder: Comps for TFT': 패치마다 갱신되는 덱 티어리스트(덱별 승률·픽률), 플로팅 오버레이, 팀 코드를 게임에 복사하는 기능을 내세운 비공식 앱(검색 스니펫) [정적] — [Google Play](https://play.google.com/store/apps/details?id=com.hanisoft.team.builder.guide&hl=en_US)
- 'Overlay Guides for TFT': 게임 위에 떠 있는 플로팅 창에서 MetaTFT·Mobalytics·커뮤니티 가이드의 최신 덱, 추천 아이템, 우선 챔피언, 시너지를 한 화면으로 보여 준다(검색 스니펫) [정적] — [Google Play](https://play.google.com/store/apps/details?id=pt.tftzadas.overlay&hl=en)
- 'Builds for TFT - LoLChess': 덱 티어리스트, 팀 빌더, 오버레이, 소환사 전적 검색(검색 스니펫) — [Google Play](https://play.google.com/store/apps/details?id=com.lolchess.tft&hl=en_US)
- 'TFTER': 현재 패치 덱 티어와 덱 가이드(배치, 아이템 우선순위, 후반 판단), 팀 빌더, LP 곡선·전적 — [Google Play](https://play.google.com/store/apps/details?id=com.rmo.tftactics); 'LoLCHESS.GG': 메타·챔피언·아이템·시너지 통계와 전적 — [Google Play](https://play.google.com/store/apps/details?id=gg.lolchess); 'Builds for TeamFight Tactics': 팀 빌더와 아이템 계산기 — [Google Play](https://play.google.com/store/apps/details?id=com.romerock.apps.utilities.guideteamfighttactics&hl=en_US&gl=US); 'TFT Companion'은 스토어에서 내려갔다가 다시 올라왔고 버전이 오래됐다 — [Google Play](https://play.google.com/store/apps/details?hl=gsw&id=com.app4all.tftcompanion) (모두 검색 스니펫)
- 위 Play 목록의 본문(평점, 최종 업데이트일, Set 19 지원 여부, 리뷰)은 가져오기에서 잘려 확인하지 못했다 — [Google Play 'Overlay Guides for TFT'](https://play.google.com/store/apps/details?id=pt.tftzadas.overlay&hl=en), [Google Play 'Team Builder: Comps for TFT'](https://play.google.com/store/apps/details?id=com.hanisoft.team.builder.guide&hl=en_US)
- 한국: '롤체지지' iOS 앱은 순위표·시너지·아이템·패치노트를 주는 참고형이며 오버레이 기능은 확인되지 않았다(검색 스니펫) — [App Store 롤체지지](https://apps.apple.com/KR/app/id1470197564)
- iOS: 'Floathing: PiP for everything'처럼 PiP(화면 속 화면)로 다른 화면을 띄우는 앱이 App Store에 있다(제목만 확인, 기능 미검증) — [App Store Floathing](https://apps.apple.com/app/id6757504902)

### Inferences
- 기능 축으로 나누면 게임 데이터를 읽지 않는 모바일 오버레이가 할 수 있는 것은 [정적]·[수동]뿐이다. PC의 상점 마커, 보유 챔피언 필터, 보드 기반 아이템·모루 추천, 상황에 따른 자동 탭 전환은 모두 [실시간]이라 따라 할 수 없고 정책상으로도 위험하다(3번 참고).
- TFTAcademy가 Set 19 출시 주간에 서둘러 넣은 것(새 세트 데이터, 고정 덱의 해금 아이콘, 악기 특성 그림, 모루 팁)은 출시 직후 수요 신호로 볼 수 있다(도구 하나의 사례라 일반화는 조심). FloaTFT의 '챔피언 얼굴 해금 마크' 방향과 같다.
- 모바일 경쟁 앱의 공통분모는 '플로팅 덱 가이드 + 팀 코드 복사'다. FloaTFT 오버레이 덱 요약에 팀 코드 복사 한 번 누름이 없다면 가장 값싼 추가 후보다(게임 안 팀 플래너에 붙여 넣기용).
- 게임 중 편의·오조작 기준 추가 우선순위 제안(위가 먼저): ① 덱 요약의 팀 코드 복사 [정적] ② '이번 판 덱 고정' → 오버레이를 한 줄 알약 모양으로 접어 핵심 유닛·아이템·해금 줄만 표시(TFTAcademy 고정 덱 방식) [정적] ③ 아이템 조합표 시트(완성 아이템 ← 재료 두 개) [정적] ④ 레벨별 상점 확률 칩 [정적, Set 19 수치 확보 필요] ⑤ Set 19 규칙 카드(4번 참고) [정적] ⑥ 연승·연패·이자 같은 수동 카운터 [수동] — 누름 수가 늘고 정책 회색지대라 후순위.
- '내 보드를 따라가는 덱 추적', 상대 정찰, 증강 선택 순간의 승률 표시는 모바일에선 화면 읽기가 필요하고 정책 금지 사례와 겹치므로 배제하는 편이 맞다.
- 경제 리포트 카드·리플레이 같은 [사후] 기능은 PC 도구도 게임 밖 화면으로 두고 있어, 오버레이가 아니라 본 앱 쪽 후보로 보는 편이 맞다.

### Gaps
- 플레이어가 게임 중 실제로 어떤 기능을 쓰는지 보여 주는 사용 데이터·설문을 찾지 못했다. Reddit(r/CompetitiveTFT, r/TeamfightTactics, r/TFTMobile)은 이 조사 환경에서 접근이 막혔고, Play 리뷰 본문은 가져오지 못했다.
- MetaTFT의 2026년 현재 오버레이·모바일 기능 출처를 찾지 못했다.
- Blitz의 2026년 기능, Mobalytics 오버레이의 Set 19 기능 상세는 확인하지 못했다.
- Set 19 기준 레벨별 상점 확률, 경험치 표, 이자 규칙 출처는 이번 조사에서 확보하지 못했다(기존 CommunityDragon 파이프라인에서 확인 필요).
- 모바일에서 화면 캡처(MediaProjection)·OCR로 게임 상태를 읽는 TFT 앱이 있는지 확인하지 못했다.
- 회전 초밥(캐러셀) 팁, 정찰 기능을 주는 모바일 앱은 찾지 못했다.

## 2. 게임 중 쓸 수 있는 오버레이의 UX 규칙과 불만

### Takeaway
Android 12 이상에서 TYPE_APPLICATION_OVERLAY 오버레이는 '신뢰되지 않는 창'이라, 터치를 아래 게임으로 통과시키려면 합산 불투명도가 시스템 최대 가림 불투명도(Android 12 기본값 0.8, 이후 버전·제조사 값은 미확인) 이하이거나 완전 투명·숨김이어야 한다는 플랫폼 하드 제약이 있다. PC 도구(TFTAcademy·OP.GG 변경 기록)의 최근 변경은 '표시 전용 요소, 위치를 옮기고 요소별로 숨기는 HUD, 단축키 하나로 열고 닫기, 맞는 클릭 영역'으로 모이며, 모바일 사용자 불만의 직접 증거는 확보하지 못했다.

### Cited Findings
**Android 플랫폼 제약**
- Android 12부터 오버레이가 앱을 안전하지 않게 가리면 그 아래 앱이 터치를 받지 못하게 막는다. FLAG_NOT_TOUCHABLE로 터치를 통과시키는 SYSTEM_ALERT_WINDOW 권한 오버레이(TYPE_APPLICATION_OVERLAY)가 대상이다 — [Android 12 동작 변경(모든 앱)](https://developer.android.com/about/versions/12/behavior-changes-all)
- 통과가 허용되는 예외: 사용자가 내 앱과 상호작용할 때만 뜨는 오버레이, 신뢰 창(접근성·입력기·어시스턴트 창; TYPE_APPLICATION_OVERLAY는 신뢰 창이 아님), 루트 뷰가 GONE/INVISIBLE인 창, alpha 0.0인 창, 그리고 시스템 알림 창들의 '합산' 불투명도가 최대 가림 불투명도 이하인 경우(Android 12 기본값 0.8) — [Android 12 동작 변경(모든 앱)](https://developer.android.com/about/versions/12/behavior-changes-all)
- 터치가 막히면 Logcat에 'Untrusted touch due to occlusion by 패키지명'이 찍히고, 테스트용 adb 명령으로 앱별·전체 차단을 끄고 켤 수 있다 — [Android 12 동작 변경(모든 앱)](https://developer.android.com/about/versions/12/behavior-changes-all)
- 플로팅 오버레이는 SYSTEM_ALERT_WINDOW 권한으로 시스템 창 층에 뷰를 넣는 구조다(오픈소스 플로팅 오버레이 해설, 검색 스니펫) — [MediaFloat 해설](https://ice-ice-bear.github.io/posts/2026-04-03-mediafloat-android)
- 플로팅 오버레이 동작이 기기와 함께 쓰는 앱에 따라 다를 수 있다고 밝힌 Play 앱이 있다(일반 오버레이 앱, 검색 스니펫) — [FloatPrompt](https://play.google.com/store/apps/details?id=com.floatprompt)
- Android 17에서 데스크톱식 플로팅 창 앱 지원이 들어온다는 칼럼 보도(미확정) — [Computerworld](https://www.computerworld.com/article/4143157/android-multitasking.html)

**PC 오버레이가 고친·바꾼 UX(변경 기록에서 드러난 문제점)**
- TFTAcademy: 표시 전용 오버레이 요소 도입과 상점 마커를 표시 전용으로 변경(0.9.2~0.9.7, 2026-04~06), HUD 편집과 요소 이동(0.9.21, 09-27), 알약형/원형 표시 모드, 증강 숨기기 버튼, 스테이지 팁 숨김, 자동 모니터 이동 끄기 옵션(0.8.3), 세로 모니터 대응(0.7.8), 작은 화면에서 플래너 위치·토글 클릭 영역·'3성 버튼을 두 번 눌러야 하던 문제' 수정(0.9.29, 12-02), 게임 중 오버레이를 다시 열 때의 오작동 수정(0.9.25), 연결이 끊겼을 때 재시도 버튼(0.9.24), 첫 실행 튜토리얼(0.9.0), 리플레이 말풍선 메뉴는 사용자가 건드릴 때까지 열려 있음 — [TFTAcademy Overlay Updates](https://tftacademy.com/overlay/updates)
- OP.GG: TFT 오버레이 열기를 Tab 한 키로 통일하고 단축키 안내를 컨트롤 박스 아래 상시 표시, 고해상도 게임 창에 맞춘 크기 조정 — [OP.GG Desktop 3.4.0 패치노트](https://op.gg/desktop/en/patch-notes/2026.11.23-v3.4.0)

**외형·광고 규칙**
- Overwolf의 Riot 준수 지침: Riot 공식 로고 사용을 피하고, Riot이 보증하지 않는다는 고지문을 사용자가 볼 수 있는 곳에 두며 Riot 승인을 암시하지 말 것 — [Overwolf Riot 준수 가이드](https://dev.overwolf.com/ow-native/guides/game-compliance/riot-games)
- Overwolf 지침에는 오버레이가 Riot 공식 게임 UI의 일부처럼 보이면 안 된다는 문구와, Riot 정책상 서드파티 인게임 광고(오버레이 속 광고, 로딩 화면, Riot Client 광고 포함)가 더 이상 허용되지 않는다는 인용이 있다(검색 스니펫, 시행일과 정확한 원문 위치 미확인) — [Overwolf Riot in-game ads](https://dev.overwolf.com/ow-native/guides/game-compliance/riot-in-game-ads)
- TFTAcademy 사이트 하단에도 Riot 비보증 고지가 있다 — [TFTAcademy Overlay Updates](https://tftacademy.com/overlay/updates)

### Inferences
- '터치 통과 반투명' 모드를 만들려면 오버레이 창 alpha를 최대 가림 불투명도(Android 12 기본 0.8) 이하로 둬야 하고(기기별 실제 값은 실기기에서 확인 필요), 버블과 패널처럼 창을 둘 이상 겹치면 합산 불투명도가 기준이라 창별 alpha만으로는 모자랄 수 있다. 0.8을 넘는 패널은 아래 게임 터치를 막으므로 '보기 전용(통과)'과 '조작(터치 받음)' 상태를 명시적으로 나누는 설계가 맞다.
- PC 도구가 수렴한 원칙을 모바일로 옮기면: 기본은 표시 전용, 조작은 한 번 누름 토글(두 번 누름·길게 누름 요구 금지 — TFTAcademy가 '두 번 눌러야 하던 3성 버튼'을 버그로 고침), 위치 이동과 마지막 위치 기억, 요소별 숨기기, 첫 실행 안내 1회, 연결 실패 시 재시도. '오조작·게임 이탈이 가장 나쁜 결함'이라는 FloaTFT 기준과 맞는다.
- Riot UI처럼 보이지 않게(색·테두리·아이콘) 하고 오버레이에 광고를 넣지 않는 편이 안전하다. 비보증 고지문은 설정·정보 화면 한 곳이면 '사용자가 볼 수 있는 곳' 조건을 채울 가능성이 높다(추정).
- 상점·증강 선택지·벤치를 가리지 않는 기본 위치를 정하려면 TFT 모바일 HUD 배치를 실측해야 한다(출처 없음, 아래 Gaps).

### Gaps
- 모바일 TFT 오버레이 사용자의 직접 불만(화면 가림, 오터치, 배터리, 발열, 렉)을 담은 리뷰·스레드를 확보하지 못했다(Reddit 접근 차단, Play 리뷰 본문 미수집).
- iOS에서 게임 위에 정보를 띄울 수 있는 범위(PiP 외 방법)와 제약에 대한 공식 출처를 찾지 못했다.
- TFT 모바일 HUD 배치(상점·증강 선택·벤치 위치)와 한 손 조작 범위에 대한 출처가 없다.
- 오버레이의 배터리·발열 영향 수치는 찾지 못했다.

## 3. Riot 서드파티 정책이 인게임 오버레이에 허용·금지하는 것

### Takeaway
Riot TFT 개발자 정책은 '게임 전에 알 수 있는 정적 데이터를 보여 주는 오버레이'를 승인 사례로 두고, 게임 중 현재 상태를 바탕으로 한 제안, 성능을 높이는 실시간 데이터, 정찰(상대 보드 추적), 상대·로비 통계 표시를 금지한다. PC 클라이언트 메모리 접근은 2026-10-06부터 기본 차단(승인 도구는 2027-04까지 유예)이며, TFT 모바일 위 오버레이를 따로 다룬 규정은 찾지 못했다.

### Cited Findings
**Riot TFT 개발자 정책(페이지에 갱신일 없음, '© 2021' 표기)**
- 증강 통계 메타데이터는 게임 전에 알 수 있는 정보라 제공할 수 있다. 다만 레전드(Legends)와 레전드 기반 증강의 승률은 웹사이트·앱·오버레이 어디서도 보여 줄 수 없다 — [Riot Developer: TFT](https://developer.riotgames.com/docs/tft)
- 게임 전 정적 추천은 괜찮지만, 플레이어의 게임 중 행동에 따라 추천이 실시간으로 바뀌면 문제다. 앱은 플레이어의 현재 게임 상태를 바탕으로 제안할 수 없고, 게임 전에 없던 정보를 제공할 수 없다 — [Riot Developer: TFT](https://developer.riotgames.com/docs/tft)
- 게임 중 앱·오버레이는 성능을 높이는 실시간 데이터를 넣을 수 없고, 로딩 화면을 포함해 상대의 챔피언·플레이를 추적하거나 다음 수를 예측할 수 없다. 개인·로비 집계 통계, 플레이어/로비의 최다 사용 챔피언·시너지·증강, 보드 기반 다음 수 예측도 게임 중 표시 금지다 — [Riot Developer: TFT](https://developer.riotgames.com/docs/tft)
- 승인되지 않는 사례: 정찰(상대 보드의 챔피언 추적), 동적·실시간 정보를 주는 앱, 플레이어 결정을 대신 정해 주는 앱. 승인 사례: 게임 전에 알 수 있는 정적 데이터를 주는 게임 오버레이 — [Riot Developer: TFT](https://developer.riotgames.com/docs/tft)
- 원칙: 실력 테스트 우회 금지, 치트 같은 불공정 이점 금지, 공식 랭크를 대체하는 MMR·ELO 계산기 금지, 숨겨진 플레이어 식별 금지, 게임 결정을 없애지 말되 중요한 결정을 강조하는 것은 가능, 결정의 다양성을 줄이지 말고 늘릴 것, 시간이 지나며 실력을 키우는 제품 장려(코칭은 게임과 게임 사이에) — [Riot Developer: TFT](https://developer.riotgames.com/docs/tft)
- 이 페이지는 모바일, 하이퍼 롤, 더블 업을 따로 다루지 않는다 — [Riot Developer: TFT](https://developer.riotgames.com/docs/tft)
- 일반 개발자 정책 페이지 제목에 'LAST UPDATED: MARCH 11, 2025'가 보인다(본문 미확인) — [Riot Developer Policies](https://developer.riotgames.com/policies/general)

**Riot 서드파티 앱 입장(2025-02-10 게시)**
- 금지: 의도적으로 가린 정보 노출, 자동 조작(봇·스크립트), 경기 중 플레이어 대신 결론을 내려 주는 분석(분석은 경기 뒤에), 시야 범위를 바꾸는 것(줌핵·전역 궁극기 알림 등), 에셋 무단 이용(스킨 핵) — [Riot Support: Third-Party Applications](https://support.riotgames.com/en-us/riot/events/third-party-applications)
- 허용 예: 신규 플레이어 안내, 전적, 팀원 찾기, 대회 운영 앱. 공식 Riot API 기반 앱은 문제가 거의 없다. 대상 게임에 TFT와 Wild Rift가 포함되지만 모바일 전용 규정은 없다 — [Riot Support: Third-Party Applications](https://support.riotgames.com/en-us/riot/events/third-party-applications)
- 제재: 고의 위반 앱은 검토 뒤 내려갈 수 있고, 계정 정지(상습·노골적 사용 시 영구), 랭크로 올랐다면 시즌 랭크 보상 박탈 가능 — [Riot Support: Third-Party Applications](https://support.riotgames.com/en-us/riot/events/third-party-applications)

**메모리 접근 차단(2026-09-29 게시)**
- 2026-10-06부터 알려지지 않은 서드파티 앱의 게임 메모리 접근을 모든 타이틀(LoL, TFT, VALORANT 명시)에서 기본 차단한다. 알려진·승인된 도구는 2027-04까지 유예 뒤 공식 API로 옮겨야 하며, 공식 API가 게임 데이터를 얻는 유일한 허용 수단이 된다. 이 변경 자체로 계정이 정지되지는 않는다 — [Riot Support: Game memory access removed](https://support.riotgames.com/en-us/riot/performance/game-memory-access-removed-for-third-party-apps)
- 기존 개발자의 선택지는 승인된 API로 기능 이전, 새 API 데이터 요청, 대안 없는 기능 종료이며, Overwolf·Blitz·Mobalytics·MetaTFT를 따로 언급하지 않는다 — [Riot Support: Game memory access removed](https://support.riotgames.com/en-us/riot/performance/game-memory-access-removed-for-third-party-apps)

**Overwolf 준수 지침(2차 자료)**
- TFT 표시 금지: 레전드 승률, 증강 승률, 증강 평균 등수(13.12 패치 변경 기록 인용) — [Overwolf Riot 준수 가이드](https://dev.overwolf.com/ow-native/guides/game-compliance/riot-games)
- Riot 게임과 연동하는 앱은 Riot API를 쓰지 않아도 Riot 서드파티 신청 절차를 거쳐야 하고, 승인 없이 게시된 앱은 승인 제출을 요구받는다. 2026-11-01부터 Overwolf는 Overwolf 수익화를 쓰는 앱만 승인한다 — [Overwolf Riot 준수 가이드](https://dev.overwolf.com/ow-native/guides/game-compliance/riot-games)
- LoL 쪽 금지 예(참고): 파워 스파이크 알림, 게임 상태에 따라 행동을 지시하는 알림, 적 쿨다운·궁극기 타이머 — [Overwolf Riot 준수 가이드](https://dev.overwolf.com/ow-native/guides/game-compliance/riot-games)
- 충돌: Riot 개발자 페이지는 증강 통계 메타데이터를 허용한다고 쓰지만, Overwolf 지침은 증강 승률·평균 등수 표시를 금지로 적는다. Overwolf 규칙이 인게임 오버레이에 한정되는지는 페이지에 명시가 없다 — [Riot Developer: TFT](https://developer.riotgames.com/docs/tft); [Overwolf Riot 준수 가이드](https://dev.overwolf.com/ow-native/guides/game-compliance/riot-games)

### Inferences
- 기능 축으로 정리하면: [정적](덱 가이드, 아이템 조합표, 해금 조건, 레벨별 상점 확률표, 증강 설명·등급)은 승인 사례에 해당한다. [실시간](보드·상점을 읽고 추천, 정찰, 로비 통계)은 금지 사례다. [수동](사용자가 골드·연승을 입력하면 계산)은 명시 규정이 없는 회색지대이며, '경기 중 대신 결론을 내려 주는 앱' 금지에 걸리지 않으려면 계산 결과를 '지금 리롤하라' 같은 결정으로 바꾸지 않는 편이 안전하다.
- 게임 데이터를 전혀 읽지 않는 정적 오버레이(FloaTFT 현재 형태)는 정책상 가장 안전한 범주다. 메모리 접근 차단은 PC 클라이언트 대상이라 모바일 정적 오버레이에는 직접 영향이 없어 보인다(모바일 명시 없음).
- 증강 선택 순간 오버레이에 증강 승률·평균 등수를 띄우는 것은 Overwolf 기준과 충돌하므로 넣지 않는 편이 안전하다. 덱을 고른 뒤 고정되는 '덱별 추천 증강 목록'(정적)은 Riot 정책의 '게임 전 정적 추천은 괜찮다'는 문구가 근거가 된다. TFTAcademy·OP.GG도 비슷한 기능을 운영하지만 그 자체를 허용 근거로 삼지는 않는다.
- 정찰은 수동 입력이라도 '상대 보드 추적'이라는 금지 사례와 목적이 같으므로 피해야 한다.
- 해석상 긴장: OP.GG의 '내 보드에 가장 좋은 모루 선택 표시'는 '현재 게임 상태 기반 제안 금지' 문구와 겉보기에 충돌한다. 별도 승인·해석이 있었는지 알 수 없으므로 FloaTFT가 따라 할 근거로 쓰면 안 된다.
- 등급 필터 기본값(S·A 위주)은 '결정 다양성을 줄이지 말 것' 원칙과 약한 긴장이 있지만, 사용자가 고르는 필터라 문제 될 가능성은 낮다(추정).
- 경제 리포트 카드·판별 기록 같은 [사후] 복기는 '게임과 게임 사이 코칭' 장려 방향과 맞아, 게임 중 기능보다 정책 위험이 낮다.

### Gaps
- TFT 모바일(Android/iOS) 위 오버레이를 직접 다룬 Riot 규정을 찾지 못했다.
- 수동 입력형 계산기(이자·리롤 확률·경험치)의 허용 여부를 명시한 문구가 없다.
- Overwolf가 인용한 13.12 변경 원문과 시점을 확인하지 못했다(레전드는 과거 세트 시스템으로 보이며 현재 적용 대상인지 불명).
- 해금 진행 추정, 영웅 증강 통계 표시에 대한 Riot 규정은 찾지 못했다.
- 개발자 일반 정책 페이지 본문은 열지 않았다.

## 4. 도구들이 Set 19 특화 요소를 보여 주는 방식

### Takeaway
OP.GG Set 19 페이지는 챔피언 카드마다 'Unlock condition' 칸에 숫자가 든 조건(예: 레벨 10 + Collab 영감 20회)을 붙이고, 특성 설명에 Collab의 '(—/7)' 같은 진행 표기를 그대로 둔다. TFTAcademy 오버레이는 고정 덱에 해금 아이콘을 붙였다. 출시 전 기사와 출시 후 페이지 사이에 해금 수치가 다르고, 출시일도 12-01(PST)·12-02·12-03으로 갈린다.

### Cited Findings
**출시일과 규모**
- 출시일 기록이 갈린다: Inven Global(출시 전 11-15 기사)은 19.1을 12-01(PST) 예정으로, patched.gg는 19.1을 2026-12-01로(검색 결과), OP.GG Set 19 페이지는 '12월 2일 수요일 출시'로 적고, TFTAcademy는 12-02에 Set 19를 기본 세트로 바꿨다. 과제 설명의 12-03과도 다르다(시간대·지역 차이일 수 있으나 확정 못 함) — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour); [patched.gg](https://patched.gg/games/teamfight-tactics/teamfight-tactics-patch-191); [OP.GG Set 19](https://op.gg/tft/set/19); [TFTAcademy Overlay Updates](https://tftacademy.com/overlay/updates)
- 챔피언 94명, 밴드 14개, 솔로 아티스트 10명, 해금형 7코스트와 별개로 5코스트 23명(출시 전) — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour); 94명 중 32명이 해금형(검색 결과 제목) — [player.one](https://www.player.one/teamfight-tactics-set-19-has-94-units-players-must-complete-special-quests-unlock-32-them-164664); OP.GG는 '94명 중 30명 넘게 해금형, 7코스트 포함', 덱을 놓고 음악을 들어 보는 Music Mixer, 독립 클라이언트와 보상 미션을 함께 소개 — [OP.GG Set 19](https://op.gg/tft/set/19)
- 해금 유닛 역할 분류: Flex(여러 덱에 맞음, 예: 4코스트 원거리 캐리 Vayne), Capstone(주로 특정 특성 덱을 완성하는 5코스트), Chase(조건이 맞을 때만 노릴 도전 보상, 예: Baron Nashor). 해금은 Set 19에서 상시 시스템이 됐다(출시 전) — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour)

**해금 조건 표시(OP.GG 챔피언 카드 = 능력치 블록 + 스킬 + 'Unlock condition' 칸)**
- Smeech(7코스트, Jazz/Slayer): 레벨 9 + 비고유 특성 9개 이상 활성 — [OP.GG Set 19](https://op.gg/tft/set/19)
- Sona(7코스트, Producer/Collab): 레벨 10 + 플레이어 전투 중 Collab 챔피언 영감(inspired) 20회 — [OP.GG Set 19](https://op.gg/tft/set/19)
- Baron Nashor(7코스트, One Monster Band): Baron 앙상블의 다섯 구성원(같은 페이지 Composer 설명상 신비한 악기 5개)을 모두 모으고 가장 강한 Malzahar로 피해 60,000 — [OP.GG Set 19](https://op.gg/tft/set/19)
- Rakan(7코스트, Boy Band/Choreographer): 레벨 8 이상 4연승 관련 조건과 3연패 관련 조건 두 가지가 적혀 있다(둘 중 하나인지 둘 다인지 미확인) — [OP.GG Set 19](https://op.gg/tft/set/19). 충돌: Inven(출시 전)은 7코스트로 Baron·Sona·Smeech 셋만 들었고, Rakan의 7코스트 표기는 잘린 OP.GG 페이지를 한 번 추출한 결과에서만 나왔다(미확정) — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour)
- Akali(True Damage): K/DA Akali 미해금 상태로 True Damage Bling 320 획득 / Mordekaiser: Pentakill 고유 별 수 9 / Teemo: Hyperpop Hype 900 수집 / Gwen: Ionic Spark 팬 환호 250회 — [OP.GG Set 19](https://op.gg/tft/set/19)
- Lulu: 특성 활성 상태로 Hyperpop 챔피언 스킬 10회 / Seraphine(Indie): 2단계 회전 초밥 전 리롤 4회 / Tristana: Hyperpop 활성 상태로 처치 5회 / Kobuko: 아이템 1개를 든 2성 Ziggs / Samira: Classical·Renegade·Trickshot 챔피언에 아이템 2개 — [OP.GG Set 19](https://op.gg/tft/set/19)
- 출시 전 수치와 충돌: Inven(출시 전)은 Sona를 'Collab 특성을 쓰며 플레이어 레벨 10 달성', Smeech를 '특성 8개 플레이'로 설명했고, Mobalytics 해금 가이드 스니펫은 숫자 자리를 'X'로 비워 둔 PBE 시점 문서였다 — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour); [Mobalytics 해금 챔피언 가이드](https://mobalytics.gg/tft/guides/set-19-unlockable-champions) (본문 403, 검색 스니펫)

**7코스트·악기·Collab**
- 개발진은 7코스트 모두 까다로운 해금 조건을 갖는다고 설명했다. Baron Nashor는 3코스트 Malzahar를 쓰면 상점에 악기가 나오고 악기 5개를 모으면 해금되며 일반 유닛 풀에 없다(출시 전) — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour)
- 'Mystical Instruments'는 실제로 있다: Composer 특성의 신비한 악기는 희귀도별로 하나씩이고, 보유한 악기마다 팀 주문력 3%(Malzahar는 두 배), 악기 5개 + 피해 60,000이면 Malzahar가 Baron Nashor를 해금한다 — [OP.GG Set 19](https://op.gg/tft/set/19)
- Beach Pop도 '악기'를 쓴다: 3명 시 악기 1개(인접 아군 공격 속도 25%, 마나 5), 5명 시 악기 2개(공격 속도 45%, 마나 9), 7명 시 10초마다 체력 20% 회복과 마나 30 — [OP.GG Set 19](https://op.gg/tft/set/19)
- 'Collab' 특성도 실제로 있다: 피해를 8번 주거나 받으면 영감 상태(공격력·주문력 증가), 플레이어 전투 중 영감 7회마다 Collab 챔피언 복제본 지급('(—/7)'로 표기), 구간 3·5, 판마다 다른 챔피언들이 이 특성을 얻는다 — [OP.GG Set 19](https://op.gg/tft/set/19); Sona만 고정 멤버이며 복제본은 별 올리기·판매해 레벨 올리기·후반 전력에 쓴다(출시 전) — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour)

**다른 Set 19 시스템**
- K/DA: 유닛 수가 아니라 보드 위 K/DA 챔피언 별 수 합으로 구간을 센다(3성 1명이면 첫 구간), Gragas 합류·Leona(4코스트 탱커)가 매니저(출시 전) — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour)
- True Damage: A면(연승 보상)과 B면(연패 경제)을 상대 강도에 따라 골라 바꾸며, B면 연패는 B면 상태로 치른 연속 패배만 세고, A면으로 바꿔 이겨도 B면 연패 기록은 유지(출시 전) — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour); OP.GG에는 True Damage Akali의 B면 패시브(처치 4회마다 플레이어 체력 1/1/10)가 적혀 있다 — [OP.GG Set 19](https://op.gg/tft/set/19)
- Prismatic Quests: 엠블럼 모으기 대신 'Prismatic Tour' 증강을 고르면 특별 퀘스트가 생기고 완료하면 그 특성의 프리즘 단계가 열린다. 대상: Pentakill, Ionic Spark, True Damage, Heartsteel, K/DA(출시 전) — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour); 예: True Damage 5 활성 상태로 승패 패턴 완수(출시 전, 검색 스니펫) — [The Game Haus](https://thegamehaus.com/teamfight-tactics/tft-set-19-prismatic-quests/2026/11/25/)
- 영웅 증강 6종(예: Tibbers를 타고 화염구를 던지는 Annie, 적 후열로 뛰어들어 독을 거는 Lillia, 전투 전반을 자다가 합류하는 Renekton), 전체 증강 363개(역대 최다), 'Blind Box II'(골드 8을 내고 무작위 프리즘 증강) — 모두 출시 전 — [Inven Global](https://www.invenglobal.com/articles/28609/music-changes-with-your-board-tft-set-19-prismatic-tour)

**도구별 표시 방식**
- TFTAcademy 오버레이: 고정 덱에 해금 챔피언 아이콘(0.9.27, 12-01), Set 19 빌더·플래너에 특성 악기 그림(0.9.26에서 누락 수정), 'All That Shimmers' 모루 팁(0.9.28) — [TFTAcademy Overlay Updates](https://tftacademy.com/overlay/updates)
- OP.GG: Set 19 소개 페이지에서 챔피언 카드마다 능력치·스킬·해금 조건을 한 카드에 묶고, 특성 설명 안에 진행 카운터 표기('(—/7)')를 그대로 둔다 — [OP.GG Set 19](https://op.gg/tft/set/19)
- Mobalytics: Set 19 전용 해금 페이지(/tft/set19/unlocks)와, 'tier' 매개변수(tier=2, tier=3)가 붙은 Set 19 증강 페이지 주소가 검색 결과에 보인다(본문은 403으로 미확인, 매개변수의 뜻도 미확인) — [Mobalytics Set 19 증강](https://mobalytics.gg/tft/set19/augments?tier=2); [Mobalytics Set 19 해금](https://mobalytics.gg/tft/set19/unlocks)
- Riot 개발자 TFT 문서의 Data Dragon 절에 2026-12-01 데이터 형식 변경 언급이 있다(변경 내용 미확인) — [Riot Developer: TFT](https://developer.riotgames.com/docs/tft)

### Inferences
- FloaTFT 오버레이 반영안(정적, 누름 수 최소): ① 덱 요약 '해금 줄'을 숫자가 든 짧은 조건으로(예: 'Lv10·Collab 영감 20') — OP.GG가 카드마다 수치를 붙이는 방식 ② 해금 조건을 '시기'로 묶기: 초반에만 가능한 것(Seraphine: 2단계 회전 초밥 전 리롤 4회)은 게임 시작 직후 봐야 하므로 오버레이 첫 화면 쪽, 레벨 8~10 조건(Rakan·Smeech·Sona)은 후반 묶음 ③ 7코스트 카드 묶음(Baron·Sona·Smeech는 두 출처에서 확인, Rakan은 확인 필요 — 목록은 라이브 데이터에서 뽑을 것) ④ 'Set 19 규칙 카드' 한 장: Collab(판마다 멤버 바뀜, 영감 7회마다 복제), Mystical Instruments(5개·피해 60,000·개당 주문력 3%), True Damage A/B면 연패 규칙, K/DA 별 수 합 구간, Prismatic Quest 대상 5개 특성.
- 게임 안에 이미 진행 표기가 있는 것(예: Collab '(—/7)')을 수동 체크로 또 만들면 누름만 는다. 수동 진행 체크는 게임이 보여 주지 않는 누적 조건(피해 60,000 등)에 한정하는 편이 낫다 — 단, 게임이 어떤 진행을 화면에 보여 주는지는 미확인.
- 챔피언 얼굴에 해금 마크·영웅 증강 그림을 작게 붙이는 FloaTFT 방향은 TFTAcademy의 '고정 덱 해금 아이콘'과 같은 패턴이며, TFTAcademy가 출시 주간(12-01)에 넣은 기능이다.
- 출시 전 기사 수치와 라이브 수치가 다르므로, 해금 조건 문구는 라이브 게임 데이터(CommunityDragon 등) 기준으로 만들고 출시 전 기사를 근거로 쓰지 않는 편이 안전하다.
- Mobalytics 증강 URL의 'tier' 매개변수는 증강 등급(실버·골드·프리즘) 필터일 수도, 티어리스트 순위(S·A…) 필터일 수도 있다. 전자라면 코덱스 증강 탭에 등급 칩 필터를 두는 것이 관행이라는 근거가 되지만 확인되지 않았다.

### Gaps
- 영웅 증강 6종 전체 목록과, 도구들이 영웅 증강을 어떻게 표시하는지(챔피언 카드에 붙이는지, 별도 탭인지) 확보하지 못했다.
- '단계별 증강 등급'(2-1·3-2·4-2에 어떤 등급이 나오는지)과 도구의 단계별 표시 방식에 대한 Set 19 출처를 찾지 못했다.
- 'Tour Collection'(세트 진행 수집)은 검색 요약에만 보였고 신뢰할 출처로 확인하지 못했다.
- OP.GG 페이지의 True Damage 이후 절(증강, Prismatic Quest, 나머지 해금 목록)은 가져오기에서 잘려 확인하지 못했다.
- Mobalytics·MetaTFT·tactics.tools의 Set 19 해금·증강 화면 본문은 403·JS 페이지라 보지 못했다.
- 해금 진행이 게임 안에서 어떻게 보이는지(공식 UI) 출처가 없다.
- 공식 19.1 패치노트 URL을 추측해 열었으나 404였다(공식 패치노트 미확인).
