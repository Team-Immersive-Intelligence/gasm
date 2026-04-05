# Gabriel's Assembly (GASM)
GASM is a variation of x86 assembly made by Gabriel (gabriel@iiteam.net) for use with [ImmersiveIntelligence](https://github.com/Team-Immersive-Intelligence/ImmersiveIntelligence).

## Syntax
Syntax is similar to x86 assembly with few differences:
```
; Function definition (comments start with ";" and can't be on the same line as instructions)
fn add:
add eax ebx
ret

; put 10 into register eax
mov eax 10
; put 5 into register ebx
mov ebx 5
; call function "add"
call add
; now eax contains 15
; every gasm code has to contain "end" at the end of the code.
end
```

Functions are defined as `fn <function name>:` while labels remain the same `<label name>:`.

## Instruction Set
GASM has following instructions:<br>
| Instruction | Description |
| ----------- | ----------- |
| add <dst> <src> | Add src to dst with result being stored in dst |
| sub <dst> <src> | Subtract src from dst with result being stored in dst |
| cmp <dst> <src> | Compare dst with src by subtracting src from dst. Only flags are modified |
| inc <dst> | Increment dst by one |
| dec <dst> | Decrement dst by one |
| div <dst> <src> | Divide dst by src storing result in dst |
| mul <dst> <src> | Multiply dst by src storing result in dst |
| jz <dst> | Jump to label dst if zero flag is set |
| jnz <dst> | Jump to label dst if zero flag is not set |
| js <dst> | Jump to label dst if sign flag is not set |
| jns <dst> | Jump to label dst if sign flag is not set |
| mov <dst> <src> | Move src into dst |
| push <src> | Push src onto top of stack |
| pop <dst> | Pop top of stack into dst |
| call <fn> | Call function fn |
| ret | Return from function. Will return back to where call was called |
| end | Used at the end of gasm code |
| xor <dst> <src> | Perform bitwise xor on dst using src. Store result in dst |
| or <dst> <src> | Perform bitwise or on dst using src. Store result in dst |
| shl <dst> <count> | Perform bitwise left shift by count |
| shr <dst> <count> | Perform bitwise right shift by count |
| and <dst> <src> | Perform bitwise and on dst and src keeping result in dst |