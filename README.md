
=======================================================================

# Spring Boot 프로젝트 파일 구성 및 역할

Spring Boot 프로젝트의 주요 파일과 디렉터리의 역할을 정리한다.

## 1. 프로젝트 설정 및 빌드 관련

### `build.gradle`
Gradle 빌드 설정 파일이다.

- Spring Boot 및 라이브러리 의존성 관리
- Java 버전 설정
- 빌드 및 테스트 설정
- Gradle 플러그인 설정

예를 들어 Spring Web, Spring Data JPA, Oracle JDBC 등의 라이브러리를 추가하는 곳이다.

### `settings.gradle`
Gradle 프로젝트의 기본 설정 파일이다.

- 프로젝트 이름 지정
- 멀티모듈 프로젝트 구성
- 하위 프로젝트 포함

예시:
```groovy
rootProject.name = 'demo'
```

### `gradlew`
Linux / macOS 환경에서 사용하는 Gradle Wrapper 실행 파일이다.

별도로 Gradle을 설치하지 않아도 프로젝트에서 지정한 Gradle 버전을 사용할 수 있다.

### `gradlew.bat`
Windows 환경에서 사용하는 Gradle Wrapper 실행 파일이다.

예시:
```bash
gradlew.bat build
```

### `.gitignore`
Git이 버전 관리하지 않을 파일과 디렉터리를 지정한다.

- 컴파일 결과물 제외
- IDE 개인 설정 제외
- 로그 파일 제외
- 임시 파일 제외

예시:
```gitignore
.gradle/
build/
.idea/
*.log
```

### `.gitattributes`
Git에서 파일을 처리하는 방식을 지정한다.

- 줄바꿈 방식 통일 (LF / CRLF)
- 파일의 바이너리 처리 방식 지정
- Git diff 처리 방식 지정

---

## 2. Docker 관련

### `Dockerfile`
Docker 이미지를 만드는 방법을 정의하는 파일이다.

Spring Boot 애플리케이션을 실행할 수 있는 컨테이너 이미지를 생성한다.

예시:
```dockerfile
FROM eclipse-temurin:17-jre
COPY build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

### `compose.yaml`
여러 Docker 컨테이너를 하나의 구성으로 정의하고 실행하는 파일이다.

예를 들어 다음과 같은 서비스들을 함께 구성할 수 있다.

- Spring Boot 애플리케이션
- Oracle 데이터베이스
- Redis

실행 명령:
```bash
docker compose up -d --build
```

### `.dockerignore`
Docker 이미지 빌드 시 빌드 컨텍스트에서 제외할 파일과 디렉터리를 지정한다.

불필요한 파일이 Docker 빌드 과정에 전달되는 것을 방지한다.

예시:
```dockerignore
.git
.gradle
build
.idea
```

---

## 3. 문서 및 테스트 관련

### `README.md`
프로젝트에 대한 설명과 사용 방법을 기록하는 문서이다.

- 프로젝트 소개
- 개발 환경 및 기술 스택
- 설치 및 실행 방법
- 주요 기능 및 구성 설명

### `test/`
테스트 코드가 위치하는 디렉터리이다.

예시:
```text
test/
└── java/
    └── com/
        └── example/
            └── demo/
```

Java 기반의 단위 테스트 및 통합 테스트 코드를 관리한다.

---

## 4. 프로젝트 실행 및 배포 흐름

Spring Boot 프로젝트가 Docker 컨테이너로 실행되는 전체 흐름은 다음과 같다.

```text
1. build.gradle
   └── 라이브러리 및 빌드 설정

2. gradlew / gradlew.bat
   └── Gradle 빌드 실행

3. Spring Boot JAR 생성
   └── build/libs/demo.jar

4. Dockerfile
   └── JAR 파일을 포함한 Docker 이미지 생성

5. Docker 이미지 생성

6. compose.yaml
   └── 애플리케이션 및 데이터베이스 컨테이너 실행
```

### 주요 명령어

Gradle 빌드:
```bash
./gradlew build
```

Windows Gradle 빌드:
```bash
gradlew.bat build
```

Docker 이미지 빌드 및 컨테이너 실행:
```bash
docker compose up -d --build
```

실행 중인 컨테이너 확인:
```bash
docker compose ps
```

컨테이너 로그 확인:
```bash
docker compose logs -f
```

컨테이너 종료:
```bash
docker compose down
```

---

## 5. 헷갈리기 쉬운 파일 비교

| 파일 | 역할 |
|---|---|
| `.gitignore` | Git에 올리지 않을 파일 지정 |
| `.dockerignore` | Docker 빌드에 전달하지 않을 파일 지정 |
| `Dockerfile` | Docker 이미지 생성 방법 정의 |
| `compose.yaml` | 여러 컨테이너의 구성 및 실행 관리 |
| `build.gradle` | Gradle 빌드 및 의존성 관리 |
| `settings.gradle` | Gradle 프로젝트 구조 및 이름 설정 |

**핵심 정리**

- Gradle: Spring Boot 애플리케이션을 빌드한다.
- Dockerfile: 애플리케이션의 Docker 이미지를 만든다.
- Docker Compose: 여러 컨테이너를 함께 실행하고 관리한다.
- Git: 소스 코드와 프로젝트 변경 이력을 관리한다.

=======================================================================

-그래들 빌드에 도커 실행 가능하게 정지 삭제 실행 기능 구현함.
-로컬에서 실행해도 되고 그래들 태스크에서 해당 구현 기능으로 실행해도 됨.
-사용하는 디비는 별도로 분리함. 고로 도커 컨테이너로 실행한다면 디비는 포스트그레1, 오라클1 별도 실행 필요.
-여러가지 스프링 참조 jar를 넣어놨기에 appication.yml과 컨픽파일에 빌드와 실행과정에서 뜨는 오류를 바이패스하는 설정을 많이 넣음.
-로컬에 그래들이 관리하는 jar저장소와 프로젝트 내부에 libs 이중으로 관리시킴. 이렇게 하면 해당 프로젝트내에 jar가 다 들어 있기에
외부 저장소 연결이 안되는 장소에서도 단독 수행이 가능. 하지만 이 구조를 만들기 위한 필요 설정이 build.gradle 파일에 있어야 함.

=======================================================================

-빌드와 도커 실행까지 한번에. 프로젝트 최상단에서 파워쉘 실행후에 입력.
-docker compose up -d --build

