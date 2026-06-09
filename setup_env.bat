@echo off
echo Setting up Java 21 and Maven environment variables...
echo.

:: Set JAVA_HOME (User level - no admin needed)
setx JAVA_HOME "C:\Users\chandu sai\Java\jdk-21.0.11"
echo [OK] JAVA_HOME = C:\Users\chandu sai\Java\jdk-21.0.11

:: Set MAVEN_HOME (User level)
setx MAVEN_HOME "C:\Users\chandu sai\Maven\apache-maven-3.9.6"
echo [OK] MAVEN_HOME = C:\Users\chandu sai\Maven\apache-maven-3.9.6

:: Add Java and Maven bin to User PATH
for /f "skip=2 tokens=3*" %%A in ('reg query "HKCU\Environment" /v Path 2^>nul') do set "userpath=%%A%%B"
if not defined userpath set "userpath="
setx Path "C:\Users\chandu sai\Java\jdk-21.0.11\bin;C:\Users\chandu sai\Maven\apache-maven-3.9.6\bin;%userpath%"
echo [OK] Java and Maven added to User PATH

echo.
echo ============================================================
echo Setup complete!
echo.
echo Next steps:
echo   1. Close this window
echo   2. Open a NEW Command Prompt (cmd.exe)
echo   3. Verify by running:
echo      java -version
echo      mvn --version
echo.
echo   4. Then launch Eclipse from:
echo      C:\Users\chandu sai\Downloads\eclipse\eclipse.exe
echo ============================================================
pause
