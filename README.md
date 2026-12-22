# dcit201-assignment1-java--22492531-
Name: Charles Kofi Yeboah Adjapong
ID: 22492531

Link: https://github.com/Cypher-56/dcit201-assignment1-java--22492531-

------------------------------------
Output of Question 1 (Encapsulation)
------------------------------------
Deposit: true
Deposit: false
Withdraw: false
Withdraw: true
Transfer: true
Not Enough Funds: false
Daily Limit Reached: false
Change pin: true
Invalid phone number caught: Invalid phone number
James (024****567) : 2400.00
Kwasi (024****111) : 600.00
------------------------------------
Answer to Question 1
------------------------------------
There is no setBalance() because balance is controlled by other methods such as deposit(), withdraw() and transfer(). Those methods are what make transactions valid.
There is no getPin() because pin is a unique and sensitive information. getPin() would allow other users to retrieve the pin of others which defeats the purpose of transactional security.
If balance were public, other classes would be able to alter the balance without adhering to the transactional rules.
------------------------------------
Output of Question 2 (Inheritance)
------------------------------------
Reg: GR - 3468| Capacity: 13 | Route: Amasaman
20km fare: 20.5
Reg: GX - 1234| Capacity: 4A/C: true
20km fare: 84.0
Reg: GC - 5678| Capacity: 40 | Company Name: CX Holdings
20km fare: 36.0
Reg: FV - 0086| Capacity: 28 | Company Name: Damson AS | Wi-Fi:true
20km fare: 68.25
------------------------------------
Answer to question 2
------------------------------------
                                  Vehicle
                                      |
   -----------------------------------------------------------------------
      |                                |                                  |
   Trotro                        IntercityBus                            Taxi
                                       |
                                      VipBus
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public final String getRegistrationNumber(){
                        ^
  overridden method is final
The final keyword prevents methods from being overridden by other classes or subclasses.
-----------------------------------
Output of Question 3
-----------------------------------
Staff ID: 123456 | Name: Kofi | Role: Salaried| Monthly Salary: 4800.0
Employee is on a fixed amount

Staff ID: 223456 | Name: James | Role: Commission| Monthly Salary: 23850.0
Sold GHc 800.0

Staff ID: 113456 | Name: Akwasi | Role: Hourly| Monthly Salary: 9514.0
Worked 1000.0 hours

Staff ID: 456780 | Name: Farida | Role: Intern| Monthly Salary: 1200.0
Employee is on a fixed amount

Total Payroll: GHc 39364.0
10% Bonus: GHc 480.0
20% Bonus: GHc 960.0
----------------------------------
Answer to Question 3
----------------------------------
The overloading of calculateBonus() in the Payroll file shows compile-time polymorphism. the overriding of calculatePay() and getRole() in the different subclasses shows runtime polymorphism.
Each employee displays the correct role and pay because Java uses the actual object's overriden methods.
-----------------------------------
Output to Question 4
-----------------------------------
SMS | Recipient: 0248889990 | Message: Sent GHc 0.50 | Cost: 0.05
Email | Recipient: someone@gmail.com | Message: Rejected goal | Cost: 0.00
Invalid recipient
Invalid recipient
SMS | Recipient: 0123456789 | Message: I wanna wish you a Merry Chris.... | Cost: 0.15
Total Cost: GHc 0.20
SMS scheduled for 25th December, 2026 00:00
Email scheduled for 25th December, 2026 00:00
SMS scheduled for 25th December, 2026 00:00
-----------------------------------
Answer to Question 4
-----------------------------------
NotificationTest.java:24: error: Notification is abstract; cannot be instantiated
Notification notification = new Notification("0248889990", "Hello");
This fails because Notification is an abstract class and cannot be instantiated. Also Notification has three abstract methods which are not implemented in Notification

Notification is an abstract class because all subclasses of Notification share common data and behaviour but have different implementations.

Schedulable is an interface because it's an additional behavior that only specific notification types can support.

I used AI to help me solve errors in my code and guide me on where I found certain codes difficult to write.
