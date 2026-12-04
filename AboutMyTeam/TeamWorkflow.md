# Team Workflow — Lab#3 Group FizzBuzz

เอกสารฉบับนี้อธิบายรายละเอียดของสมาชิกภายในทีมและกระบวนการทำงานร่วมกันในการพัฒนาโปรเจกต์ **FizzBuzz TDD** รายวิชา **CP353004 Software Engineering** ด้วยภาษา Java (Maven / JUnit 5) และการทำงานร่วมกันผ่าน **Git / GitHub**

---

## รายละเอียดสมาชิกภายในทีม

| ลำดับ | ชื่อ-สกุล | รหัสนักศึกษา | GitHub | Branch | บทบาทและหน้าที่ความรับผิดชอบ |
| :---: | --- | :---: | --- | --- | --- |
| 1 | นายพีรพัฒน์ แท่นประยุทธ | 673380288-6 | `PeerapatTa3` | `Peerapat_2886` | ดูแล Repository, สร้างโครงสร้างโปรเจกต์ Maven, เขียน Unit Tests ตั้งต้น (`FizzBuzzTest.java`), ตั้งค่า GitHub Actions CI และรวมระบบ |
| 2 | นายพีรพล แก้วเจริญสันติสุข | 673380287-8 | `peerapol0` | `Peerapol_2878` | พัฒนา `FizzRule` (`isFizz` สำหรับเลขที่หาร 3 ลงตัว), สร้าง `Main.java` สำหรับรันผลลัพธ์ 1–100 และอัปเดต `README.md` |
| 3 | นายปุณยวีร์ แทนคำ | 673380282-8 | `punya-wee` | `Poonyawee_2828` | พัฒนา `BuzzRule` (`isBuzz` สำหรับเลขที่หาร 5 ลงตัว) และเพิ่มเงื่อนไขใน `convert()` |
| 4 | นายพงศพัศ เลบ้านแท่น | 673380283-6 | `zeemongteng` | `Pongsapat_2836` | พัฒนา `FizzBuzzRule` (`isFizzBuzz` สำหรับเลขที่หาร 15 ลงตัว), จัดลำดับเงื่อนไขใน `convert()` และจัดทำเอกสาร `TeamWorkflow.md` |

---

## โครงสร้าง Branch (Branching Strategy)

ทีมใช้รูปแบบการแยก Branch เพื่อให้สมาชิกแต่ละคนสามารถทำงานขนานกันได้โดยไม่กระทบโค้ดหลัก:

- **`main`** — Branch หลักสำหรับเก็บโค้ดที่ผ่านการตรวจสอบและทดสอบครบถ้วนแล้ว พร้อมส่งมอบ
- **`develop`** — Branch กลางสำหรับรวมฟีเจอร์จากสมาชิกทุกคนและทดสอบการทำงานร่วมกันก่อนนำขึ้น `main`
- **Member Branches (`<Firstname>_<Last4Digits>`)** — Branch ส่วนตัวสำหรับพัฒนาแต่ละส่วนงาน ได้แก่ `Peerapat_2886`, `Peerapol_2878`, `Poonyawee_2828` และ `Pongsapat_2836`

```text
main
 └── develop
      ├── Peerapat_2886   (Project Setup, Unit Tests, CI, Integration)
      ├── Peerapol_2878   (isFizz, Main.java, README)
      ├── Poonyawee_2828  (isBuzz)
      └── Pongsapat_2836  (isFizzBuzz, TeamWorkflow.md)
```

---

## กระบวนการทำงานร่วมกันของทีม (Team Collaboration Workflow)

### 1. การวางแผนและแบ่งหน้าที่ (Planning & Task Assignment)
- ทีมร่วมกันวิเคราะห์โจทย์ **FizzBuzz** (แสดงผลตัวเลข 1–100 ตามเงื่อนไข หาร 3 ลงตัว = `Fizz`, หาร 5 ลงตัว = `Buzz`, หาร 15 ลงตัว = `FizzBuzz`)
- แบ่งหน้าที่อย่างชัดเจนให้สมาชิกแต่ละคนรับผิดชอบคนละส่วนงาน พร้อมกำหนดชื่อ Branch และมาตรฐานการเขียนโค้ดร่วมกัน

### 2. การพัฒนาแบบ Test-Driven Development (TDD)
ทีมนำหลักการ **Red → Green → Refactor** มาใช้ในการพัฒนา:
1. **Red:** ตั้งต้นโครงสร้างโปรเจกต์และเขียน Unit Tests ใน `FizzBuzzTest.java` ด้วย JUnit 5 ครอบคลุมทั้งการตรวจเงื่อนไข (`isFizz`, `isBuzz`, `isFizzBuzz`, `isOtherNumbers`) และการแปลงค่า (`convertFizz`, `convertBuzz`, `convertFizzBuzz`, `convertOtherNumbers`)
2. **Green:** สมาชิกแต่ละคนพัฒนาเมธอดตามหน้าที่ของตนใน Branch ส่วนตัว และรันทดสอบด้วย Maven (`./mvnw test` หรือ `mvn test`) จนผ่านตามกรณีทดสอบ
3. **Refactor:** ตรวจสอบความถูกต้องของลำดับการทำงานและปรับปรุงโค้ดให้สะอาดอ่านง่าย เช่น การตรวจสอบ `isFizzBuzz(n)` ก่อน `isFizz(n)` และ `isBuzz(n)` ในเมธอด `convert(int n)` เพื่อไม่ให้เลขที่หาร 15 ลงตัวถูกคืนค่าเป็น `"Fizz"`

### 3. การทำงานร่วมกันผ่าน Git และ Pull Request
1. อัปเดตโค้ดล่าสุดจาก `develop` ก่อนเริ่มพัฒนาทุกครั้ง (`git pull origin develop`)
2. พัฒนาและ Commit งานบน Branch ของตนเองพร้อมเขียน Commit Message ที่สื่อความหมายชัดเจน
3. Push โค้ดขึ้น GitHub แล้วเปิด **Pull Request (PR)** เพื่อขอรวมโค้ดเข้าสู่ Branch `develop`
4. ทำการ **Code Review** ร่วมกันภายในทีมเพื่อตรวจสอบความถูกต้องของโค้ดและจัดการ Merge Conflict (หากมี) ก่อน Merge เข้าสู่ `develop`

### 4. การตรวจสอบอัตโนมัติด้วย CI (Continuous Integration)
- ทีมตั้งค่า **GitHub Actions** (`.github/workflows/ci.yml`) ให้ทำงานอัตโนมัติทุกครั้งที่มีการ `push` หรือสร้าง `pull_request` ไปยัง Branch `develop` และ `main`
- ระบบ CI จะติดตั้ง JDK 17 และรันคำสั่ง `mvn -B test` เพื่อยืนยันว่า Unit Tests ทั้งหมดผ่านก่อนที่จะอนุมัติการ Merge
- เมื่อฟีเจอร์ทั้งหมดบน `develop` ครบถ้วนและผ่านการทดสอบทั้งหมดแล้ว จึงทำการ Merge `develop` เข้าสู่ `main` เป็นขั้นตอนสุดท้าย
