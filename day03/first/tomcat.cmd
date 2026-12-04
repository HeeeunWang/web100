@echo off
rem VS Code 작업(Tasks)에서 호출: tomcat.cmd [start|stop]
if "%CATALINA_HOME%"=="" set "CATALINA_HOME=C:\apache-tomcat-11.0.29"
if /i "%~1"=="stop" goto stop
chcp 65001 >nul
call "%CATALINA_HOME%\bin\catalina.bat" run
exit /b
:stop
call "%CATALINA_HOME%\bin\shutdown.bat"
