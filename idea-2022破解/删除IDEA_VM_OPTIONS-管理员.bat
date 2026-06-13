@echo off
setlocal

:: 要删除的环境变量名称
set "envVarName=IDEA_VM_OPTIONS"

:: 删除用户环境变量
reg delete "HKCU\Environment" /v "%envVarName%" /f >nul 2>&1
if errorlevel 1 (
    echo 用户环境变量 "%envVarName%" 不存在。
) else (
    echo 用户环境变量 "%envVarName%" 已删除。
)

:: 删除系统环境变量
reg delete "HKLM\SYSTEM\CurrentControlSet\Control\Session Manager\Environment" /v "%envVarName%" /f >nul 2>&1
if errorlevel 1 (
    echo 系统环境变量 "%envVarName%" 不存在。
) else (
    echo 系统环境变量 "%envVarName%" 已删除。
)

endlocal
pause
