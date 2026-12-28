# dcit201-assignment1-java-22483634
Name: Emmanuel John Quainoo
Student ID: 22483634
Repository: https://github.com/overlord-JF/dcit201-assignment1-java-22483634
Question 1: Encapsulation

Output

=== QUESTION 1: ENCAPSULATION TEST ===
Valid deposit of GHS 4000: true
Invalid deposit of GHS 0: false
Withdrawal with wrong PIN: false
Successful withdrawal of GHS 1000: true
Transfer of GHS 500 to Kojo: true
Withdrawal larger than balance: false
Withdrawal that breaks daily limit: false
Change PIN from 1234 to 4321: true
Try old PIN after change: false
Try new PIN after change: true
Invalid phone number caught: Phone number must be 10 digits and start with 0.

Final wallets:
Ama Mensah (024****567): GHS 5400.00
Kojo Asare (055****543): GHS 500.00
Ama transactions: 4
Kojo transactions: 1

In your README

There is no setBalance(), so the balance can only change through methods that check the rules. There is no getPin(), so code outside the class cannot read the PIN. If balance were public, any code could set it to any value, even a negative one, skipping the PIN check, the daily limit and the transaction count.

Question 2: Inheritance

Output

=== QUESTION 2: INHERITANCE TEST ===
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Legon
Fare for 20 km: GHS 21.00

Reg: GT-4567-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GW-2222-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 55.00

Reg: GV-8888-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00

Class hierarchy

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

Compiler error

Taxi.java:20: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return ""; }
                  ^
  overridden method is final
1 error

getRegistrationNumber() is declared final in Vehicle, so no subclass, including Taxi, can override it.

Question 3: Polymorphism

Output

=== QUESTION 3: POLYMORPHISM TEST ===
ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 4375.00
ID: ST003 | Name: Abena Owusu | Role: Commission | Pay: GHS 2500.00
ID: ST004 | Name: Yaw Boateng | Role: Intern | Pay: GHS 1200.00

Total payroll: GHS 13075.00
Ama's default 10% bonus: GHS 500.00
Ama's 15% bonus: GHS 750.00

Employee descriptions:
Ama Mensah is on a fixed salary.
Kojo Asare worked 170.0 hours.
Abena Owusu made sales of GHS 10000.00.
Yaw Boateng is on a fixed stipend.

In your README

Compile-time polymorphism is shown by the two overloaded calculateBonus() methods. Java chooses between them from the arguments when compiling.

Run-time polymorphism is shown by the overridden getRole() and calculatePay() methods. Although the array type is Employee[], Java uses each object's actual class while the program runs, so each employee prints its own role.

Question 4: Abstraction

Output

PASTE THE NEW Q4 OUTPUT HERE

Compiler error

PASTE THE Q4 COMPILER ERROR HERE

Notification is abstract, so new Notification(...) is not allowed. It is an incomplete idea: getChannel(), isValidRecipient() and getCost() have no code until a subclass provides it. It is an abstract class because it holds shared fields and code such as send(). Schedulable is an interface because it is an extra ability that only some classes have (SMS and email, but not push).

## AI statement
I used Claude to help fix a run error
