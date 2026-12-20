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
