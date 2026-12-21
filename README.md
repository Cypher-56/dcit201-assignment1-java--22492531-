# dcit201-assignment1-java--22492531-
Name: Charles Kofi Yeboah Adjapong
ID: 22492531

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
