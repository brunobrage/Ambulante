@echo off
setlocal

echo ================================
echo SETUP DO PROJETO MARKETPLACE
echo ================================

:: Pasta base
set BASE_DIR=%~dp0
set TOOLS_DIR=%BASE_DIR%tools
set MAVEN_DIR=%TOOLS_DIR%\apache-maven

mkdir %TOOLS_DIR%

:: Verifica Java
echo Verificando Java...
java -version >nul 2>&1
IF %ERRORLEVEL% NEQ 0 (
    echo ERRO: Java nao encontrado. Instale o Java 21 manualmente.
    pause
    exit /b
) ELSE (
    echo Java OK
)

:: Verifica Maven local
IF EXIST "%MAVEN_DIR%" (
    echo Maven ja existe localmente.
) ELSE (
    echo Baixando Maven...

    powershell -Command "Invoke-WebRequest https://downloads.apache.org/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.zip -OutFile %TOOLS_DIR%\maven.zip"

    echo Extraindo Maven...
    powershell -Command "Expand-Archive %TOOLS_DIR%\maven.zip -DestinationPath %TOOLS_DIR%"

    rename "%TOOLS_DIR%\apache-maven-3.9.9" apache-maven

    echo Maven instalado em %MAVEN_DIR%
)

:: Define Maven temporariamente no PATH (sem quebrar Windows)
set MAVEN_HOME=%MAVEN_DIR%
set PATH=%MAVEN_HOME%\bin;%PATH%

echo.
echo ================================
echo VERSOES
echo ================================

java -version
mvn -v

echo.
echo ================================
echo RODANDO PROJETO
echo ================================

cd /d %BASE_DIR%
mvn clean install
mvn spring-boot:run

pause