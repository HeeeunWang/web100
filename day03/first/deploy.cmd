@echo off
if "%CATALINA_HOME%"=="" set "CATALINA_HOME=C:\apache-tomcat-11.0.29"
call mvn -q package
if errorlevel 1 exit /b 1
copy /Y target\first.war "%CATALINA_HOME%\webapps\" >nul
if errorlevel 1 goto copyfail
echo Copied first.war to %CATALINA_HOME%\webapps
exit /b 0
:copyfail
echo [ERROR] Copy failed: "%CATALINA_HOME%\webapps" - check CATALINA_HOME and Tomcat folder 1>&2
exit /b 1
