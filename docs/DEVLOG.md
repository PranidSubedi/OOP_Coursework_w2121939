## 2026-12-24
Did: Created repository and service for the entity "Agent" and "SupportRequest"

Problem: When trying to implement the business rule about not assigning unavailable agents, realized no field in Agent model reflects this. Fixed by adding boolean availabilityStatus.(In commit 4182377)

Decision: Agent model should have a field to denote availability

## 2026-12-26
Did: Created all three layers of Customer Entity

Problem: Injection of CustomerService was missed. Fixed by adding constructor injection into CustomerController

Decision: Classes that need DI need to be double checked.

## 2026-12-27
Did: Added abstract class in Support Request model

Problem: Polymorphism was not implemented. Fixed by adding public String getEstimatedSlaDeadline() function. (In commit  1ae7412)

Decision: Polymorphism should reflect the variant rule to show every subclass may have different deadline.

## 2026-12-30
Did: Added three JUnit tests for Incident model

Problem: When testing i realized, no check for negative ids in setters for any of the models. Fixed using id == null || id >= 0 (In commit 46e9e34)

Decision: Every model class should have id validation in their setters.

## 2026-12-31
Did: Created personal extension rule class.

Problem: Had the personal extension rule enforced by a few lines of code instead of a class as specified in the brief. Fixed by extracting the logic into a separate class. (In commit 54e643a)

Decision: Personal extension rule should be its own class and should be injected into the SupportRequestService class.

## 2027-1-1
Did: Added summary endpoint for Agent

Problem: Summary endpoint was not implemented. Fixed by adding getSummary method to Agent model, getSummaries method to AgentService and AgentController. (In commit 278e320)

Decision: stream was used to traverse through the list of agents.




 

