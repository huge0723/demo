

=======================================================================

# 이클립스 설정 참고
-터미널을 열때 처음 잡히는 기준 디렉토리를 해당 프로젝트의 루트로 변경함. 그래야 바로 도커나 그래들 명령어 입력하기 좋음.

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


## 6. 프로젝트 빌드 및 Docker 실행 구조

### 6-1. Gradle을 통한 Docker 실행 관리

Gradle 빌드 환경에서 Docker 컨테이너의 실행, 중지, 삭제 기능을 사용할 수 있도록 구성했다.

- Gradle Task를 통한 Docker 실행 기능 구현
- Docker 컨테이너 중지 기능 구현
- Docker 컨테이너 삭제 기능 구현
- 로컬에서 직접 실행하거나 Gradle Task를 통해 실행 가능

즉, 개발자가 실행 환경에 따라 로컬 실행 방식과 Gradle 기반 실행 방식을 선택할 수 있다.

### 6-2. 데이터베이스 실행 환경 분리

Spring Boot 애플리케이션과 데이터베이스 실행 환경을 분리하여 관리한다.

사용하는 데이터베이스는 다음과 같다.

- PostgreSQL 1개
- Oracle 1개

Docker Compose를 통해 애플리케이션을 실행하는 경우 데이터베이스 컨테이너도 별도로 실행해야 한다.

애플리케이션과 데이터베이스가 독립적으로 구성되어 있으므로 각각의 실행 및 관리가 가능하다.

### 6-3. Spring 참조 라이브러리 및 설정 관리

여러 종류의 Spring 관련 참조 JAR 라이브러리를 프로젝트에 포함하고 있다.

이로 인해 빌드 및 실행 과정에서 발생할 수 있는 설정 충돌이나 자동 설정 오류 등을 처리하기 위해 `application.yml` 및 별도의 Config 파일에 관련 설정을 구성했다.

- Spring 참조 JAR 라이브러리 관리
- 자동 설정 충돌 및 불필요한 자동 구성 제외
- 빌드 및 실행 과정에서 발생하는 오류 대응
- 프로젝트 환경에 맞는 설정 분리 및 관리

### 6-4. JAR 라이브러리 이중 관리 구조

외부 저장소 연결이 불가능한 환경에서도 프로젝트를 독립적으로 빌드하고 실행할 수 있도록 JAR 라이브러리를 이중으로 관리한다.

**① Gradle 로컬 캐시 저장소**

Gradle이 다운로드한 라이브러리를 로컬 저장소에 보관한다.

**② 프로젝트 내부 `libs` 디렉터리**

프로젝트에서 사용하는 참조 JAR 파일을 프로젝트 내부에 직접 포함한다.

이러한 구조를 통해 프로젝트에 필요한 JAR 파일을 프로젝트 자체에 보유할 수 있으며, 외부 Maven 저장소나 인터넷 연결이 제한된 환경에서도 빌드할 수 있도록 구성한다.

단, 이를 위해서는 `build.gradle`에 로컬 JAR 파일을 의존성으로 등록하고 관리하기 위한 별도 설정이 필요하다.

예시:
```groovy
dependencies {
    implementation fileTree(dir: 'libs', include: ['*.jar'])
}
```

**구성 목적**

- 외부 저장소 연결이 불가능한 환경에 대응
- 참조 라이브러리의 프로젝트 내부 보관
- 프로젝트 단위의 독립적인 빌드 환경 구성
- 외부 의존성으로 인한 빌드 실패 가능성 최소화

---

## 7. Docker 빌드 및 실행

### 7-1. 통합 실행 명령어

프로젝트 빌드와 Docker 이미지 생성 및 컨테이너 실행을 한 번에 수행할 수 있다.

**실행 방법**

1. 프로젝트 최상위 디렉터리로 이동한다.
2. PowerShell을 실행한다.
3. 아래 명령어를 입력한다.

```powershell
docker compose up -d --build
```

**명령어 구성**

| 옵션 | 역할 |
|---|---|
| `docker compose up` | Compose에 정의된 서비스 실행 |
| `-d` | 백그라운드 모드로 실행 |
| `--build` | 컨테이너 실행 전에 이미지 빌드 |

**실행 과정**

```text
프로젝트 최상위 디렉터리
        |
        v
docker compose up -d --build
        |
        v
Docker 이미지 빌드
        |
        v
Docker 컨테이너 생성 및 실행
        |
        v
Spring Boot 애플리케이션 실행
```

※ 데이터베이스가 별도 구성되어 있으므로 PostgreSQL과 Oracle 컨테이너도 실행 환경에 맞게 별도로 준비해야 한다.
