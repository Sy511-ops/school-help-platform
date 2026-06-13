@echo off
REM 获取当前用户的 APPDATA 路径
set APPDATA_PATH=%APPDATA%

REM 定义要删除的文件夹路径
set LOCAL_JETBRAINS=%LOCALAPPDATA%\JetBrains
set ROAMING_JETBRAINS=%APPDATA_PATH%\JetBrains

REM 删除 Local 文件夹中以 IntelliJIdea 开头的文件夹
echo 正在清理 %LOCAL_JETBRAINS%...
for /d %%D in ("%LOCAL_JETBRAINS%\IntelliJIdea*") do (
    echo 删除文件夹: %%D
    rmdir /s /q "%%D"
)

REM 删除 Roaming 文件夹中以 IntelliJIdea 开头的文件夹
echo 正在清理 %ROAMING_JETBRAINS%...
for /d %%D in ("%ROAMING_JETBRAINS%\IntelliJIdea*") do (
    echo 删除文件夹: %%D
    rmdir /s /q "%%D"
)

echo 清理完成！
pause