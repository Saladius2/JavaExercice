@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    http://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@echo off
setlocal EnableExtensions EnableDelayedExpansion

set MAVEN_PROJECTBASEDIR=%~dp0

if "%MAVEN_PROJECTBASEDIR:~-1%"=="\" set MAVEN_PROJECTBASEDIR=%MAVEN_PROJECTBASEDIR:~0,-1%

set WRAPPER_JAR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar

if not exist "%WRAPPER_JAR%" (
  echo Downloading Maven Wrapper...
  if not exist "%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.properties" (
    echo Maven Wrapper properties not found: %MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.properties
    exit /b 1
  )

  for /f "usebackq tokens=2 delims==" %%A in (`findstr /b /c:"wrapperUrl=" "%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.properties"`) do set WRAPPER_URL=%%A

  if "!WRAPPER_URL!"=="" (
    echo wrapperUrl is missing from maven-wrapper.properties
    exit /b 1
  )

  powershell -NoProfile -ExecutionPolicy Bypass -Command "(New-Object Net.WebClient).DownloadFile('!WRAPPER_URL!','%WRAPPER_JAR%')" 1>nul
  if errorlevel 1 (
    echo Failed to download maven-wrapper.jar from !WRAPPER_URL!
    exit /b 1
  )
)

set MAVEN_WRAPPER_JAR=%WRAPPER_JAR%

set MAVEN_OPTS=

if not "%JAVA_HOME%"=="" (
  set "JAVA_EXE=%JAVA_HOME%\bin\java"
) else (
  set "JAVA_EXE=java"
)

"%JAVA_EXE%" %MAVEN_OPTS% -classpath "%MAVEN_WRAPPER_JAR%" -Dmaven.multiModuleProjectDirectory="%MAVEN_PROJECTBASEDIR%" org.apache.maven.wrapper.MavenWrapperMain %*
