@echo off
REM 获取当前脚本所在的目录
set CURRENT_DIR=%~dp0

REM 设置 IntelliJ IDEA 的可执行文件路径（相对于当前目录）
set IDEA_PATH="%CURRENT_DIR%..\idea-2022.3.2.win\bin\idea64.exe"

REM 检查文件是否存在
if exist %IDEA_PATH% (
    echo 正在启动 IntelliJ IDEA 2022.3.2...
    start "" %IDEA_PATH%
) else (
    echo 错误：未找到 IntelliJ IDEA 的可执行文件。
    echo 请检查路径是否正确：%IDEA_PATH%
)

