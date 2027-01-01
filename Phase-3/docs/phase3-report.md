# MiniComputer Final Project Report

## Project design

MiniComputer is a console simulation. The user configures a computer, manages its hardware, and writes or runs small programs.

| Class | Responsibility |
|---|---|
| `Main` | Reads input, displays the menu, keeps a list of programs for the session, and reports failures. |
| `Computer` | Owns the CPU, RAM, storage and peripheral connections. It checks power, loads each program and releases its memory. |
| `CPU` | Fetches instructions from RAM using PC, decodes each opcode with a switch, and executes it using ACC and RAM. |
| `RAM` | Manages capacity, holds loaded instructions, and checks data addresses. |
| `Program` and `Instruction` | Describe a named program with a memory requirement and an instruction list. Each instruction supplies an opcode and its operand when needed. |
| `Storage`, `HDD` and `SSD` | Share storage capacity rules and simulate different read and write speeds. |
| `Connectable`, `Printer` and `Keyboard` | Describe a shared connection contract and device-specific responses. |
| `ComputerException` and its four subclasses | Represent checked failures for power, available RAM, invalid instructions, and invalid data addresses. |

The hardware and register fields are private. The computer has a CPU, RAM and storage. Its storage reference can point to an HDD or SSD, and its device list holds objects through their Connectable interface. Programs use an ArrayList of instructions. RAM keeps written addresses in one ArrayList and their values in another. The same list index links each address to its value.

## Execution and addressing

The CPU begins each run with ACC and PC set to zero. It asks RAM for the instruction at PC, decodes it, executes it, and advances PC after each successful instruction. HALT advances PC once and ends the run. If an instruction fails, PC remains at that instruction. Option 20 shows the register values.

| Instruction | Action |
|---|---|
| `LOAD n` | Set ACC to the integer n. |
| `ADD n` and `SUB n` | Add or subtract n from ACC. |
| `DIV n` | Divide ACC by n using Java integer division. Zero is rejected. |
| `STORE a` | Save ACC at data address a. |
| `PRINT` | Print the current ACC value. |
| `HALT` | End execution. |

Each simulated MB reserved by a program provides one logical slot. A program with N instructions and M reserved slots holds its instructions in slots 0 through N-1. Slots N through M-1 are data addresses. With six instructions and 128 MB, address 100 is valid. RAM rejects writing into the instruction slots or outside the reserved block. Reading a valid unwritten data slot gives 0. A second write to the same address replaces the old value. Arithmetic uses ordinary Java signed integers.

The computer checks that it is on and that the full reservation fits in the available RAM. Existing manual reservations count against the free capacity. After a successful run, the console reads and displays the written addresses before release. A `finally` block frees the program reservation and clears its temporary instructions and data after success or execution failure. Any manual reservation remains. Programs saved in the menu are available for the current application session.

## Built-in test programs

Choose option 19 to run these programs.

| Program | RAM | Instructions in order | Expected result |
|---|---:|---|---|
| Calculator | 128 MB | `LOAD 10`, `ADD 20`, `SUB 5`, `STORE 100`, `PRINT`, `HALT` | Prints 25 and displays `RAM[100] = 25`. |
| Memory example | 16 MB | `LOAD 8`, `STORE 10`, `LOAD 3`, `STORE 11`, `PRINT`, `HALT` | Prints 3 and displays values 8 and 3 at addresses 10 and 11. |
| Division by zero | 8 MB | `LOAD 12`, `DIV 0`, `PRINT`, `HALT` | Reports an invalid instruction, releases RAM, and returns to the menu. |

## Live demonstration

Start with a computer that has 256 MB of RAM, a 256 GB HDD and a four-core CPU.

1. Run Calculator before turning on the computer. The power check rejects it. Turn the computer on and run it again.
2. Use option 6 to reserve 200 MB, then run Calculator. It needs 128 MB and only 56 MB remains. Release the 200 MB with option 7 and retry.
3. Run Division by zero. Use option 5 to verify that the program's RAM was freed. Run Memory example to show recovery.
4. In option 18, create a program with 8 MB and three instructions `LOAD 7`, `STORE 8`, `HALT`. Address 8 is outside the block, so the program fails and frees RAM. Change the demonstration by creating another program with `STORE 7` and rerunning.
5. Connect the printer and keyboard, and show the list. Try replacing storage while the computer is on, then shut down and replace it with an SSD.

The [final UML](phase3-uml.svg) shows the relationships between the application, the computer, its hardware, the programs and checked exceptions.
