# 교실 채팅 (Classroom Chat)

## 프로젝트 소개
수업시간에 선생님과 학생들이 실시간으로 소통할 수 있는 인터액티브 채팅 애플리케이션입니다.

## 주요 기능

### 1. 역할 기반 접근
- **선생님 모드**: 투표/퀴즈 생성 권한
- **학생 모드**: 메시지 전송 및 투표 참여

### 2. 실시간 채팅
- 선생님과 학생 간의 양방향 메시지 전송
- 발신자 이름과 시간 표시
- 역할별 색상 구분 (선생님: 초록색, 학생: 파란색)

### 3. 투표 시스템
- 선생님이 질문과 최대 4개의 옵션으로 투표 생성
- 학생들이 투표에 참여
- 실시간 투표 결과 확인 (득표수 및 백분율)

### 4. 깔끔한 UI/UX
- Material Design 적용
- 직관적인 인터페이스
- 모바일 최적화

## 기술 스택
- **언어**: Kotlin
- **최소 SDK**: API 24 (Android 7.0)
- **타겟 SDK**: API 34 (Android 14)
- **주요 라이브러리**:
  - AndroidX Core, AppCompat
  - Material Components
  - RecyclerView, CardView
  - ConstraintLayout

## 프로젝트 구조
```
app/src/main/
├── java/com/classroom/chat/
│   ├── RoleSelectionActivity.kt    # 역할 선택 화면
│   ├── MainActivity.kt              # 메인 채팅 화면
│   ├── Message.kt                   # 메시지 데이터 모델
│   ├── Poll.kt                      # 투표 데이터 모델
│   ├── ChatAdapter.kt               # 채팅 RecyclerView 어댑터
│   └── PollAdapter.kt               # 투표 RecyclerView 어댑터
├── res/
│   ├── layout/                      # XML 레이아웃 파일들
│   ├── values/                      # 문자열, 색상, 테마
│   └── drawable/                    # 이미지 리소스
└── AndroidManifest.xml
```

## 설치 및 실행 방법

### 1. 필수 요구사항
- [Android Studio](https://developer.android.com/studio?hl=ko) 최신 버전
- JDK 8 이상

### 2. 프로젝트 실행
1. 이 저장소를 클론합니다:
   ```bash
   git clone https://github.com/Jaram2017/create-android-app.git
   ```

2. Android Studio에서 프로젝트를 엽니다

3. Gradle 동기화가 완료될 때까지 기다립니다

4. 에뮬레이터를 실행하거나 실제 Android 기기를 연결합니다

5. 'Run' 버튼을 클릭하여 앱을 실행합니다

## 사용 방법

### 시작하기
1. 앱을 실행하면 역할 선택 화면이 나타납니다
2. 이름을 입력합니다
3. 선생님 또는 학생 역할을 선택합니다

### 채팅하기
1. 하단의 입력창에 메시지를 입력합니다
2. '전송' 버튼을 클릭하여 메시지를 보냅니다
3. 모든 참가자의 메시지가 실시간으로 표시됩니다

### 투표 만들기 (선생님만)
1. '투표' 버튼을 클릭합니다
2. 질문과 2-4개의 옵션을 입력합니다
3. '만들기' 버튼을 클릭하면 모든 학생에게 투표가 전달됩니다

### 투표 참여하기
1. 투표가 생성되면 대화상자가 나타납니다
2. 원하는 옵션을 선택합니다
3. '투표' 버튼을 클릭하여 의견을 제출합니다
4. 투표 결과가 실시간으로 업데이트됩니다

## 향후 개선 계획
- [ ] 퀴즈 기능 구현
- [ ] Firebase 연동으로 실제 실시간 동기화
- [ ] 파일/이미지 공유 기능
- [ ] 출석 체크 기능
- [ ] 손들기/질문 대기열 기능
- [ ] 채팅 히스토리 저장

## 라이선스
이 프로젝트는 교육 목적으로 만들어졌습니다.

## 개발자
CreateAndroid_Application Study Group

## 원래 스터디 정보
### Where?
> 3공 지하 웹실
### When?
> 매주 수요일 19시 30분
### Team
- 정회성(스터디장)[MultiCal](https://github.com/Jaram2017/MultiCal)
- 강진수 [passworld](https://github.com/ja01001/My_Passwords-)
- 김나연 [android](https://github.com/na2na8/Festival)
- 여채린 [android](https://github.com/ChaeLinYeo/jaram-android-project)
- 윤지상 [Android](https://github.com/beargrllys/Android)
- 이수진 [android](https://github.com/Lee-Su-Jin/android)
