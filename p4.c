#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <windows.h>
#include <io.h>
#include <fcntl.h>

void demonstrate_process_calls();
void demonstrate_file_calls();

int main() {
    printf("=== Demonstration of Different System Calls (Windows) ===\n\n");
    
    // Demonstrate process related system calls
    demonstrate_process_calls();
    
    printf("\n");
    
    // Demonstrate file related system calls
    demonstrate_file_calls();
    
    return 0;
}

void demonstrate_process_calls() {
    printf("=== 1. PROCESS RELATED SYSTEM CALLS ===\n");
    printf("Demonstrating: CreateProcess() and WaitForSingleObject()\n\n");
    
    STARTUPINFO si;
    PROCESS_INFORMATION pi;
    DWORD exitCode;
    
    ZeroMemory(&si, sizeof(si));
    si.cb = sizeof(si);
    ZeroMemory(&pi, sizeof(pi));
    
    printf("Parent Process ID: %lu\n", GetCurrentProcessId());
    
    // Create a new process (equivalent to fork + exec)
    // Running cmd.exe to demonstrate child process
    char cmdLine[] = "cmd.exe /c echo Child Process Executing && echo Child PID: && echo %RANDOM% && timeout /t 2 >nul && echo Child Process Completed";
    
    printf("\nCreating child process...\n");
    
    if (!CreateProcess(
            NULL,           // No module name (use command line)
            cmdLine,        // Command line
            NULL,           // Process handle not inheritable
            NULL,           // Thread handle not inheritable
            FALSE,          // Set handle inheritance to FALSE
            CREATE_NEW_CONSOLE, // Creation flags
            NULL,           // Use parent's environment block
            NULL,           // Use parent's starting directory
            &si,            // Pointer to STARTUPINFO structure
            &pi)            // Pointer to PROCESS_INFORMATION structure
    ) {
        printf("CreateProcess failed (%lu).\n", GetLastError());
        return;
    }
    
    printf("\nParent Process:\n");
    printf("  Created child process with PID: %lu\n", pi.dwProcessId);
    printf("  Parent is waiting for child to complete...\n");
    
    // Wait for child process to complete (equivalent to wait())
    WaitForSingleObject(pi.hProcess, INFINITE);
    
    // Get exit code
    GetExitCodeProcess(pi.hProcess, &exitCode);
    printf("\n  Child process exited with status: %lu\n", exitCode);
    printf("  Parent process continues after child completion\n");
    
    // Close process and thread handles
    CloseHandle(pi.hProcess);
    CloseHandle(pi.hThread);
}

void demonstrate_file_calls() {
    printf("\n=== 2. FILE RELATED SYSTEM CALLS ===\n");
    printf("Demonstrating: CreateFile(), WriteFile(), ReadFile(), CloseHandle()\n\n");
    
    HANDLE hFile;
    DWORD bytesWritten, bytesRead;
    char write_buffer[] = "Hello! This is a demonstration of Windows file system calls.\r\nLine 2: CreateFile, WriteFile, ReadFile, CloseHandle operations.\r\n";
    char read_buffer[200];
    
    // 1. CREATE/OPEN - Create/Open a file for writing
    printf("1. CreateFile() - Creating file 'testfile.txt' for writing\n");
    hFile = CreateFile(
        "testfile.txt",           // File name
        GENERIC_WRITE,            // Open for writing
        0,                        // Do not share
        NULL,                     // Default security
        CREATE_ALWAYS,            // Overwrite existing
        FILE_ATTRIBUTE_NORMAL,    // Normal file
        NULL);                    // No template
    
    if (hFile == INVALID_HANDLE_VALUE) {
        printf("   Error opening file for writing (Error: %lu)\n", GetLastError());
        return;
    }
    printf("   File created/opened successfully\n\n");
    
    // 2. WRITE - Write data to the file
    printf("2. WriteFile() - Writing data to file\n");
    if (!WriteFile(
            hFile,                    // Handle to file
            write_buffer,             // Data to write
            strlen(write_buffer),     // Number of bytes
            &bytesWritten,            // Bytes written
            NULL)) {                  // Overlapped
        printf("   Error writing to file (Error: %lu)\n", GetLastError());
        CloseHandle(hFile);
        return;
    }
    printf("   Successfully wrote %lu bytes to file\n\n", bytesWritten);
    
    // 3. CLOSE - Close the file after writing
    printf("3. CloseHandle() - Closing file after writing\n");
    CloseHandle(hFile);
    printf("   File closed successfully\n\n");
    
    // 4. OPEN - Open the file for reading
    printf("4. CreateFile() - Opening file 'testfile.txt' for reading\n");
    hFile = CreateFile(
        "testfile.txt",           // File name
        GENERIC_READ,             // Open for reading
        FILE_SHARE_READ,          // Share for reading
        NULL,                     // Default security
        OPEN_EXISTING,            // Open existing file
        FILE_ATTRIBUTE_NORMAL,    // Normal file
        NULL);                    // No template
    
    if (hFile == INVALID_HANDLE_VALUE) {
        printf("   Error opening file for reading (Error: %lu)\n", GetLastError());
        return;
    }
    printf("   File opened successfully\n\n");
    
    // 5. READ - Read data from the file
    printf("5. ReadFile() - Reading data from file\n");
    if (!ReadFile(
            hFile,                    // Handle to file
            read_buffer,              // Buffer to read into
            sizeof(read_buffer) - 1,  // Number of bytes to read
            &bytesRead,               // Bytes read
            NULL)) {                  // Overlapped
        printf("   Error reading from file (Error: %lu)\n", GetLastError());
        CloseHandle(hFile);
        return;
    }
    
    read_buffer[bytesRead] = '\0';  // Null terminate the string
    printf("   Successfully read %lu bytes from file\n", bytesRead);
    printf("\n   File Contents:\n");
    printf("   ----------------------------------------\n");
    printf("%s", read_buffer);
    printf("   ----------------------------------------\n\n");
    
    // 6. CLOSE - Close the file after reading
    printf("6. CloseHandle() - Closing file after reading\n");
    CloseHandle(hFile);
    printf("   File closed successfully\n\n");
    
    printf("=== File operations completed successfully ===\n");
}
