@echo off
rem Helper script to run Maven using IntelliJ IDEA bundled Maven or system Maven
if exist "C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.1\plugins\maven\lib\maven3\bin\mvn.cmd" (
    "C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.1\plugins\maven\lib\maven3\bin\mvn.cmd" %*
) else (
    mvn %*
)
