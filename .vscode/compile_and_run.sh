#!/bin/bash
# C语言编译运行脚本
# 用法: compile_and_run.sh <source_file.c>

if [ -z "$1" ]; then
    echo "Usage: compile_and_run.sh <source_file.c>"
    exit 1
fi

SOURCE_FILE="$1"

# 检查文件是否存在
if [ ! -f "$SOURCE_FILE" ]; then
    echo "Error: File '$SOURCE_FILE' not found!"
    exit 1
fi

# 获取文件名（不含扩展名）
FILENAME=$(basename "$SOURCE_FILE" .c)

echo "========================================"
echo "   Compiling: $SOURCE_FILE"
echo "========================================"
echo ""

# 编译
gcc "$SOURCE_FILE" -o "${FILENAME}.exe" 2>&1

if [ $? -ne 0 ]; then
    echo ""
    echo "Compilation failed!"
    exit 1
fi

echo ""
echo "========================================"
echo "   Running: ${FILENAME}.exe"
echo "========================================"
echo ""

# 运行
"./${FILENAME}.exe"

echo ""
echo "========================================"
echo "   Program finished."
echo "========================================"
