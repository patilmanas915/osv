#!/bin/bash

# Read number
echo -n "Enter a number: "
read num

# Handle edge cases
if [ $num -le 1 ]; then
    echo "$num is NOT a prime number."
    exit 0
fi

# Assume prime
is_prime=1

# Check divisibility from 2 to sqrt(num)
for (( i=2; i*i<=num; i++ ))
do
    if [ $((num % i)) -eq 0 ]; then
        is_prime=0
        break
    fi
done

# Output result
if [ $is_prime -eq 1 ]; then
    echo "$num is a PRIME number."
else
    echo "$num is NOT a prime number."

echo "Enter a number: "
read -mm
fi
