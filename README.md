# DCIT 201 Assignment 1 (Java)

- Name: EVANS OTOO
- Student ID: 22470962
- Repository: https://github.com/bossuevanto/dcit201-assignment1-java-22470962

## Question 1: Encapsulation

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 8000: true
Deposit -50: false
Withdraw 100 with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Kofi withdraws 1000 (more than balance): false
Ama withdraws 4500 (over daily limit): false
Change PIN: true
Caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

There is no setBalance(), so the balance only changes through methods that check the rules. There is no getPin() because no other code needs to know the PIN. If balance were public, any code could change it or make it negative, skipping the PIN check and daily limit.

## Question 2: Inheritance

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 135.00
```

Class hierarchy:

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error from overriding getRegistrationNumber() in Taxi:

```
[PASTE YOUR ERROR HERE]
```

The method is final in Vehicle, so no subclass can override it.

## Question 3: Polymorphism

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akosua Owusu | Salaried | GHS 4500.00
H001 | Yaw Asante | Hourly | GHS 3560.00
C001 | Efua Quaye | Commission | GHS 3500.00
I001 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 12760.00
Bonus (10%): GHS 450.00
Bonus (15%): GHS 675.00
Akosua Owusu is on a fixed amount
Yaw Asante worked 172.0 hours
Efua Quaye sold GHS 30000.00
Kwame Addo is on a fixed amount
```

The two calculateBonus methods show compile-time polymorphism (overloading). The overridden calculatePay() and getRole() show run-time polymorphism. Each employee prints the correct role because Java chooses the method from the actual object's class at run time, not the array type.

## Question 4: Abstraction

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
Email to ama@st.ug.edu.gh: Your exam timetable has been p... (GHS 0.00)
Push to tok_abc12345: Assignment deadline is Friday. (GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: Reminder: register your course... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
```

Compiler error from new Notification(...):

```
[PASTE YOUR ERROR HERE]
```

An abstract class cannot be instantiated. Notification is abstract because its subclasses share fields and code. Schedulable is an interface because it is only an ability that some notifications have.

## AI use

I used AI to understand most of the concept .