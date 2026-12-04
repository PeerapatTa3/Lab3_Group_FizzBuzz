# FizzBuzz TDD

โปรเจกต์ Lab#3 วิชา CP353004 Software Engineering 
พัฒนาโปรแกรม **FizzBuzz** ด้วยภาษา Java ตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit 5** และทำงานร่วมกันผ่าน **Git/GitHub**

## รายละเอียดโปรแกรม
แสดงผลตัวเลข 1-100 โดยมีเงื่อนไข
| เงื่อนไข | ผลลัพธ์ |
|---|---|
| หาร 3 ลงตัว | `Fizz` |
| หาร 5 ลงตัว | `Buzz` |
| หาร 3 และ 5 ลงตัว (หาร 15) | `FizzBuzz` |


## สมาชิกในทีม
| ชื่อ-สกุล | รหัสนักศึกษา | Branch | หน้าที่ |
|---|---|---|---|
| นายพีรพล แก้วเจริญสันติสุข | 673380287-8 | Peerapol_2878 | FizzRule (หาร 3) |
| นายปุณยวีร์ แทนคำ   | 673380282-8 | Poonyawee_2828 | BuzzRule (หาร 5) |
| นายพงศพัศ เลบ้านแท่น | 673380283-6  | Pongsapat_2836 | FizzBuzzRule (หาร 15) |
| นายพีรพัฒน์ แท่นประยุทธ | 673380288-6 | Peerapat_2886 | รวมระบบ (FizzBuzz, Main) และดูแล repo |

## โครงสร้างโปรเจกต์
```
├ README.md
├ AboutMyTeam/
│   └ TeamWorkflow.md
└ Project/
    └ project/
        ├ pom.xml
        ├ mvnw
        ├ mvnw.cmd
        ├ .mvn/
        │   └ wrapper/
        │       └ maven-wrapper.properties
        └ src/
            ├ main/
            │   ├ java/com/fizzbuzz/project/
            │   │   ├ FizzBuzz.java
            │   │   ├ Main.java
            │   │   └ ProjectApplication.java
            │   └ resources/
            │       └ application.properties
            └ test/
                └ java/com/fizzbuzz/project/
                    ├ FizzBuzzTest.java
                    └ ProjectApplicationTests.java
```

