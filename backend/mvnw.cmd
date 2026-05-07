@echo off
set "MAVEN_OPTS=-Xmx512m -Djava.version=17"
set "MAVEN_BATCH_OPTS=-Dspring.profiles.active=dev"

%MAVEN_CMD% %*
if "%MAVEN_CMD%" == "" (
    echo "Maven command not specified"
    exit /b 1
)

%MAVEN_JAVA_EXE% "%JAVA_HOME%\bin\java.exe"
%MAVEN_OPTS% %MAVEN_OPTS%

%MAVEN_CMD% %*
