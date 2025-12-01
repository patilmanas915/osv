#!/bin/bash

# Shell script to check whether entered string is palindrome

echo "=== Palindrome Checker ==="
echo

# Read input string from user
echo -n "Enter a string: "
read str

# Remove spaces and convert to lowercase for comparison
str_clean=$(echo "$str" | tr -d ' ' | tr '[:upper:]' '[:lower:]')

# Reverse the string
reversed=$(echo "$str_clean" | rev)

# Check if original and reversed strings are same
if [ "$str_clean" == "$reversed" ]; then
    echo
    echo "\"$str\" is a PALINDROME"
else
    echo
    echo "\"$str\" is NOT a palindrome"
fi

echo
