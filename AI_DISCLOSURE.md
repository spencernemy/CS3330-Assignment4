# AI Use

## Spencer Niemeyer

I used AI for my submission. I used ChatGPT Sol 6.2 on Medium reasoning. I used AI to help me come up with the assignment code and understand the requirements for each part of the assignment.

### Prompts 

i have an assignment I need to do for my OOP class. here is the assignment and the provided project. go through everything and tell me exactly what i need to do, no more no less.

help me implement the enums and DeliveryRequest. keep everything as simple as possible and explain how it works very simply.

now help me implement the creatures and DeliveryPlan.

now help me implement the strategies and seals.

now help me implement the factories and factory provider.

how do i verify that everything so far works and meets the assignment requirements? help me test

I'm getting an error trying to test, help: C:\Users\spenc\eclipse-workspace\enchanted-courier-guild>mvn -version 'mvn' is not recognized as an internal or external command, operable program or batch file.

(pasted maven output)

(pasted new maven output after fixing syntax error)

### AI Outputs

```
I went through the assignment PDF, the provided Maven project, the README, the `pom.xml`, and all 10 Java test files.

Your assignment is to implement the **Enchanted Courier Guild** from scratch using the provided tests as your specification. There is no existing production Java code to complete.

You need **22 Java source files across 8 packages**, implementing four design patterns, passing all provided tests, and achieving 100% line and instruction coverage.


# **1. Overall requirements**

- Use Eclipse IDE.
- Use Java 17 and the provided Maven project.
- Implement all production code under `src/main/java`.
- Leave the provided tests unchanged.
- Implement the Strategy, Abstract Factory, Singleton, and Adapter design patterns.
- Demonstrate encapsulation, abstraction, inheritance, and polymorphism.
- Use meaningful names and readable, maintainable code.
- Avoid unnecessary duplication and hard-coding individual test cases.
- Pass `mvn clean test`.
- Pass `mvn clean verify`.
- Include an AI-use disclosure document.

# **2. Required project structure**

Inside `src/main/java`, create the following structure:

**edu/oop/guild/**

**model**

4 files

PackageType.java

RealmType.java

DeliveryRequest.java

DeliveryPlan.java

**creature**

3 files

Creature.java

CloudDragon.java

TunnelMole.java

**strategy**

4 files

DeliveryCostStrategy.java

StandardDeliveryStrategy.java

ExpressDeliveryStrategy.java

CarefulDeliveryStrategy.java

**seal**

3 files

PackageSeal.java

SkyRibbonSeal.java

GlowStoneSeal.java

**factory**

4 files

RealmFactory.java

SkyRealmFactory.java

UndergroundRealmFactory.java

RealmFactoryProvider.java

**log**

1 files

GuildLog.java

**notification**

3 files

NotificationChannel.java

LegacyOwlScroll.java

OwlScrollNotificationAdapter.java

**service**

1 files

DeliveryPlanner.java

These are all 22 production types needed by the provided tests.

# **3. Domain model (**`model`**)**

## `PackageType.java`

Create an enum with three values:

| Value      | Label              |
| ---------- | ------------------ |
| `FOOD`     | `Snack crate`      |
| `POTION`   | `Potion case`      |
| `ARTIFACT` | `Ancient artifact` |

Required method:


String label()


Return the corresponding label.

## `RealmType.java`

Create an enum with two values:

| Value         | Display name         |
| ------------- | -------------------- |
| `SKY`         | `Sky Kingdom`        |
| `UNDERGROUND` | `Underground Market` |

Required method:


String displayName()


Return the corresponding display name.

## `DeliveryRequest.java`

Create a class that stores the details of a delivery request.

Required constructor:


DeliveryRequest(
    PackageType packageType,
    int weightKg,
    int distanceLeagues,
    RealmType destinationRealm,
    boolean fragile
)


Required getters:


PackageType getPackageType()
int getWeightKg()
int getDistanceLeagues()
RealmType getDestinationRealm()
boolean isFragile()


Validation requirements:

| Invalid input                       | Exception                  |
| ----------------------------------- | -------------------------- |
| Null package type                   | `NullPointerException`     |
| Weight less than or equal to zero   | `IllegalArgumentException` |
| Distance less than or equal to zero | `IllegalArgumentException` |
| Null destination realm              | `NullPointerException`     |

Store the constructor values in private fields and return them through the getters.

## `DeliveryPlan.java`

Create a class that represents a completed delivery plan.

Required constructor:


DeliveryPlan(
    DeliveryRequest request,
    Creature courier,
    String sealedLabel,
    int priceInCoins
)


Required methods:


DeliveryRequest getRequest()
Creature getCourier()
String getSealedLabel()
int getPriceInCoins()
String summary()


Validation requirements:

| Invalid input     | Exception                  |
| ----------------- | -------------------------- |
| Null request      | `NullPointerException`     |
| Null courier      | `NullPointerException`     |
| Null sealed label | `NullPointerException`     |
| Negative price    | `IllegalArgumentException` |

The `summary()` method must dynamically produce a string in this format:


[courier name] delivers [sealed label] for [price] coins


Exact tested example:


Nimbus the Cloud Dragon delivers ☁ Snack crate to Sky Kingdom ☁ for 22 coins


# **4. Courier creatures (**`creature`**)**

## `Creature.java`

Create a shared creature abstraction. An abstract class is a straightforward choice because both creatures share carrying logic.

Required methods:


String name()
int carryingCapacityKg()
RealmType nativeRealm()
boolean canCarry(DeliveryRequest request)


`canCarry()` must return true only when both conditions are satisfied:

- The request's weight is less than or equal to the creature's carrying capacity.
- The request's destination realm matches the creature's native realm.

Throw `NullPointerException` for a null request.

Avoid duplicating the carrying logic in both creature classes.

## `CloudDragon.java`**&#x20;and&#x20;**`TunnelMole.java`

Create two concrete implementations of `Creature`.

| Property     | `CloudDragon`           | `TunnelMole`            |
| ------------ | ----------------------- | ----------------------- |
| Name         | Nimbus the Cloud Dragon | Grumble the Tunnel Mole |
| Capacity     | 80 kg                   | 30 kg                   |
| Native realm | `SKY`                   | `UNDERGROUND`           |

Both must support no-argument constructors.

# **5. Pricing strategies (**`strategy`**)**

**Required design pattern: Strategy**

## `DeliveryCostStrategy.java`

Create a common interface containing:


int estimateCoins(DeliveryRequest request)


Implement this interface in all three concrete pricing strategies.

Every strategy must throw `NullPointerException` when given a null request.

## `StandardDeliveryStrategy.java`

The provided tests require the following results:

| Weight | Distance | Fragile | Price |
| ------ | -------- | ------- | ----- |
| 3      | 4        | No      | 21    |
| 3      | 4        | Yes     | 26    |
| 2      | 5        | No      | 22    |

A simple formula satisfying all provided tests is:

\\[ 10+w+2d+f \\]

Where:

- \\(w\\) = weight in kilograms.
- \\(d\\) = distance in leagues.
- \\(f\\) = 5 if fragile, otherwise 0.

## `ExpressDeliveryStrategy.java`

The provided tests require:

| Weight | Distance | Fragile | Price |
| ------ | -------- | ------- | ----- |
| 3      | 4        | No      | 47    |
| 3      | 4        | Yes     | 57    |
| 10     | 3        | Yes     | 67    |

A simple formula satisfying all provided tests is:

\\[ 25+2w+4d+f \\]

Where \\(f\\) = 10 if fragile, otherwise 0.

## `CarefulDeliveryStrategy.java`

The provided tests require:

| Package type | Weight | Distance | Fragile | Price |
| ------------ | ------ | -------- | ------- | ----- |
| `FOOD`       | 2      | 2        | No      | 28    |
| `POTION`     | 2      | 2        | No      | 33    |
| `ARTIFACT`   | 2      | 2        | No      | 45    |

One possible general formula is:

\\[ 20+2w+2d+p \\]

Where the package surcharge \\(p\\) is:

| Package type | Surcharge |
| ------------ | --------- |
| `FOOD`       | 0         |
| `POTION`     | 5         |
| `ARTIFACT`   | 17        |

**Important:** The assignment does not explicitly specify the pricing formulas. These formulas are inferred from the expected test results and are not uniquely determined. The careful strategy's treatment of fragile packages is also unspecified. You need a general pricing implementation, not hard-coded test inputs and outputs.

# **6. Package seals (**`seal`**)**

## `PackageSeal.java`

Create an interface with two methods:


String apply(String label)
int durability()


## `SkyRibbonSeal.java`**&#x20;and&#x20;**`GlowStoneSeal.java`

Both classes implement `PackageSeal`.

| Property       | `SkyRibbonSeal` | `GlowStoneSeal` |
| -------------- | --------------- | --------------- |
| Opening symbol | ☁               | ◆               |
| Closing symbol | ☁               | ◆               |
| Durability     | 7               | 12              |

The `apply()` method wraps the supplied label in the corresponding symbols, with a single space on each side of the label.

Exact tested examples:


☁ Cookies ☁
◆ Mushrooms ◆


Both implementations must throw `NullPointerException` when `apply(null)` is called.

# **7. Realm factories (**`factory`**)**

**Required design pattern: Abstract Factory**

## `RealmFactory.java`

Create a common factory interface containing:


Creature createCourier()
PackageSeal createSeal()


## `SkyRealmFactory.java`

Implement `RealmFactory`.

- `createCourier()` returns a `CloudDragon`.
- `createSeal()` returns a `SkyRibbonSeal`.

## `UndergroundRealmFactory.java`

Implement `RealmFactory`.

- `createCourier()` returns a `TunnelMole`.
- `createSeal()` returns a `GlowStoneSeal`.

Each concrete factory creates a matching family of courier and seal objects.

## `RealmFactoryProvider.java`

Create a class containing:


RealmFactory forRealm(RealmType realmType)


Required behavior:

| Input                   | Return type                  |
| ----------------------- | ---------------------------- |
| `RealmType.SKY`         | `SkyRealmFactory`            |
| `RealmType.UNDERGROUND` | `UndergroundRealmFactory`    |
| `null`                  | Throw `NullPointerException` |

# **8. Guild log (**`log`**)**

**Required design pattern: Singleton**

## `GuildLog.java`

Create a singleton class that stores delivery log entries.

Use a private constructor and a single shared instance.

Required methods:


static GuildLog getInstance()
void record(String entry)
List<String> entries()
int size()
void clear()


Required behavior:

- `getInstance()` always returns the same object.
- `record()` adds an entry to the log.
- `record(null)` throws `NullPointerException`.
- `entries()` returns the recorded strings in insertion order.
- The returned list cannot be modified externally. Attempts to add to it must throw `UnsupportedOperationException`.
- `size()` returns the number of entries.
- `clear()` removes all entries.

An internal `ArrayList<String>` is sufficient for storing the entries.

# **9. Notifications (**`notification`**)**

**Required design pattern: Adapter**

## `NotificationChannel.java`

Create an interface containing:


String send(DeliveryPlan plan)


## `LegacyOwlScroll.java`

Create a class containing:


String dispatchScroll(String recipient, String inscription)


Return a string using this exact format:


Owl scroll sent to [recipient]: [inscription]


Exact tested example:


Owl scroll sent to Sky Kingdom: The muffins have landed


Throw `IllegalArgumentException` if either parameter is:

- Null.
- Empty.
- Entirely whitespace.

## `OwlScrollNotificationAdapter.java`

Implement `NotificationChannel`.

Required constructor:


OwlScrollNotificationAdapter(LegacyOwlScroll owlScroll)


Required method:


String send(DeliveryPlan plan)


The method must:

1. Get the destination realm's display name from the delivery plan's request.
2. Get the delivery plan's summary.
3. Pass those two strings into the legacy object's `dispatchScroll()` method.
4. Return the legacy method's result.

Throw `NullPointerException` for a null constructor argument or a null delivery plan.

**NotificationChannel**

send(plan)

**OwlScrollNotificationAdapter**

Extract destination and summary

**LegacyOwlScroll**

dispatchScroll(recipient, inscription)

Exact tested output:


Owl scroll sent to Sky Kingdom: Nimbus the Cloud Dragon delivers ☁ Potion case to Sky Kingdom ☁ for 26 coins


# **10. Delivery planning service (**`service`**)**

## `DeliveryPlanner.java`

This class connects the previously implemented components.

Required constructor:


DeliveryPlanner(
    RealmFactory factory,
    DeliveryCostStrategy strategy,
    GuildLog log
)


Throw `NullPointerException` if any of the constructor arguments are null.

Required method:


DeliveryPlan plan(DeliveryRequest request)


Implement the following process:

Specifically:

1. Reject a null request with `NullPointerException`.
2. Create a courier using the supplied factory.
3. Check whether the courier can carry the request.
4. If it cannot, throw `IllegalStateException` without recording anything in the log.
5. Create a package seal using the supplied factory.
6. Construct the package label using the package type label and destination realm display name.
7. Apply the seal to the label.
8. Calculate the price using the supplied pricing strategy.
9. Create a `DeliveryPlan`.
10. Record the plan's summary in the supplied guild log.
11. Return the delivery plan.

The unsealed label format must be:


[package type label] to [destination realm display name]


### **Required integration results**

| Property     | Sky delivery                   | Underground delivery                       |
| ------------ | ------------------------------ | ------------------------------------------ |
| Package      | `FOOD`                         | `ARTIFACT`                                 |
| Weight       | 2 kg                           | 10 kg                                      |
| Distance     | 5 leagues                      | 3 leagues                                  |
| Fragile      | No                             | Yes                                        |
| Strategy     | Standard                       | Express                                    |
| Courier      | `CloudDragon`                  | `TunnelMole`                               |
| Sealed label | ☁ Snack crate to Sky Kingdom ☁ | ◆ Ancient artifact to Underground Market ◆ |
| Price        | 22                             | 67                                         |

A successful delivery must add exactly one log entry. A failed delivery must not add any entries.

The planner does not need to send notifications itself. Notifications are tested separately.

# **11. Required design patterns summary**

| Pattern          | Implementation                                                                     |
| ---------------- | ---------------------------------------------------------------------------------- |
| Strategy         | `DeliveryCostStrategy` and its three implementations                               |
| Abstract Factory | `RealmFactory` and its two concrete factories                                      |
| Singleton        | `GuildLog`                                                                         |
| Adapter          | `OwlScrollNotificationAdapter` adapting `LegacyOwlScroll` to `NotificationChannel` |

Use these patterns properly rather than simply creating classes with the corresponding names.

# **12. Testing and coverage requirements**

The provided `pom.xml` already configures:

| Configuration                 | Value  |
| ----------------------------- | ------ |
| Java                          | 17     |
| JUnit                         | 5.10.2 |
| Maven Surefire                | 3.2.5  |
| JaCoCo                        | 0.8.12 |
| Required line coverage        | 100%   |
| Required instruction coverage | 100%   |

You do not need to change the Maven configuration or add dependencies.

Run this regularly during development:


mvn clean test


Run this before submitting:


mvn clean verify


View the generated coverage report at:


target/site/jacoco/index.html


**100% branch coverage is not required.** Only line and instruction coverage are enforced by the provided Maven configuration.

# **13. Recommended implementation order**

This follows the dependencies between the required classes and the assignment's suggested development process.

### **Assignment checklist**

0 of 15 completed

Import the Maven project into Eclipse

Implement PackageType and RealmType

2 files

Implement DeliveryRequest

1 file

Implement Creature, CloudDragon, and TunnelMole

3 files

Implement DeliveryPlan

1 file

Implement the pricing strategies

4 files

Implement the package seals

3 files

Implement the realm factories and provider

4 files

Implement GuildLog

1 file

Implement the notification interface, legacy class, and adapter

3 files

Implement DeliveryPlanner

1 file

Run mvn clean test

Run mvn clean verify

Complete the AI-use disclosure

Clean and ZIP the project

# **14. AI-use disclosure**

AI is explicitly permitted by the assignment. However, because you are using AI, your submission must contain a disclosure document with:

- The name of the AI tool or model used.
- An explanation of how you used it.
- The prompts and questions you submitted.
- The responses and outputs you received.
- A short reflection explaining what you accepted, changed, rejected, or independently verified.

This conversation should be included in that disclosure.

You must be able to understand, test, explain, and defend every part of your submitted code.

# **15. Submission requirements**

Submit a compressed ZIP containing your completed Maven project.

Include:

- `pom.xml`
- All 22 production Java files under `src/main/java`
- All 10 original test files under `src/test/java`
- Your AI-use disclosure document
- README (optional)

Do not include compiled `target/` folders, IDE-specific build folders, or unrelated files.

The provided ZIP already contains a `target/` directory with compiled test classes. Do not include that directory in your final submission.

Make sure the resulting ZIP can be extracted and imported into Eclipse as a Maven project. The assignment explicitly states that an invalid project export can receive a zero.

# **16. Grading rubric**

# **40 points**

Total assignment value

Correctness and test completion

14

Required design patterns

8

OOP design and package organization

6

Code quality and maintainability

5

AI-use disclosure

4

Maven and coverage verification

3

# **17. What you do not need to implement**

There are no requirements for:

- A `Main.java` file or executable application.
- A graphical user interface.
- A command-line interface.
- A database or persistent storage.
- Actual email or network notifications.
- Additional creatures, realms, package types, or strategies.
- Additional design patterns.
- Additional unit tests.
- External dependencies.
- 100% branch coverage.
- Multithreading.

**That's the entire assignment.** Implement the 22 Java files, properly use the four design patterns, pass both Maven commands, document your AI use, and submit the cleaned project ZIP.

The only substantive ambiguity I found is the pricing formulas, which must be inferred from the tests. Everything else has a fairly straightforward specification.




Start by creating these three files inside `src/main/java/edu/oop/guild/model/`.

I checked `EnumLabelTest.java` and `DeliveryRequestTest.java` directly. The following implementations satisfy their requirements without adding unnecessary functionality.

## **1.&#x20;**`PackageType.java`


package edu.oop.guild.model;

public enum PackageType {
    FOOD("Snack crate"),
    POTION("Potion case"),
    ARTIFACT("Ancient artifact");

    private final String label;

    PackageType(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}


### **How it works**

An enum represents a fixed set of possible values. In this case, there are three possible package types.

- Each enum value has an associated string label.
- The constructor stores that label.
- `label()` returns the stored label.
- `final` means the label cannot be changed after initialization.

For example:


PackageType.FOOD.label()


Returns `"Snack crate"`.

## **2.&#x20;**`RealmType.java`


package edu.oop.guild.model;

public enum RealmType {
    SKY("Sky Kingdom"),
    UNDERGROUND("Underground Market");

    private final String displayName;

    RealmType(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }
}


### **How it works**

This works exactly the same way as `PackageType`, except it represents the two possible destination realms.

For example:


RealmType.SKY.displayName()


Returns `"Sky Kingdom"`.

There is no need for switch statements because each enum value stores its own string.

## **3.&#x20;**`DeliveryRequest.java`


package edu.oop.guild.model;

public class DeliveryRequest {
    private final PackageType packageType;
    private final int weightKg;
    private final int distanceLeagues;
    private final RealmType destinationRealm;
    private final boolean fragile;

    public DeliveryRequest(PackageType packageType, int weightKg,
            int distanceLeagues, RealmType destinationRealm, boolean fragile) {

        if (packageType == null) {
            throw new NullPointerException();
        }

        if (weightKg <= 0) {
            throw new IllegalArgumentException();
        }

        if (distanceLeagues <= 0) {
            throw new IllegalArgumentException();
        }

        if (destinationRealm == null) {
            throw new NullPointerException();
        }

        this.packageType = packageType;
        this.weightKg = weightKg;
        this.distanceLeagues = distanceLeagues;
        this.destinationRealm = destinationRealm;
        this.fragile = fragile;
    }

    public PackageType getPackageType() {
        return packageType;
    }

    public int getWeightKg() {
        return weightKg;
    }

    public int getDistanceLeagues() {
        return distanceLeagues;
    }

    public RealmType getDestinationRealm() {
        return destinationRealm;
    }

    public boolean isFragile() {
        return fragile;
    }
}


### **How it works**

This class simply stores information about a delivery.

**Fields:** The five private fields hold the delivery information. They are `final` because a request does not need to change after it is created.

**Constructor validation:** Before storing anything, the constructor checks that the provided values are valid.

| Invalid value          | Exception                  |
| ---------------------- | -------------------------- |
| Null package type      | `NullPointerException`     |
| Weight ≤ 0             | `IllegalArgumentException` |
| Distance ≤ 0           | `IllegalArgumentException` |
| Null destination realm | `NullPointerException`     |

**Assignment:** `this.weightKg = weightKg` assigns the constructor parameter to the object's field.

**Getters:** Each getter simply returns its corresponding field. This demonstrates encapsulation because the fields are private and accessed through public methods.

### **Example usage**


DeliveryRequest request = new DeliveryRequest(
    PackageType.POTION, 4, 9, RealmType.SKY, true
);


Calling its methods would produce:

| Method                          | Return value |
| ------------------------------- | ------------ |
| `request.getPackageType()`      | `POTION`     |
| `request.getWeightKg()`         | `4`          |
| `request.getDistanceLeagues()`  | `9`          |
| `request.getDestinationRealm()` | `SKY`        |
| `request.isFragile()`           | `true`       |

## **What you've completed**

- `PackageType.java`
- `RealmType.java`
- `DeliveryRequest.java`

These implementations are sufficient for all 14 test cases in `EnumLabelTest` and `DeliveryRequestTest`. I have checked them against the test source, but have not executed Maven.

Maven will still encounter compilation errors because the remaining production classes do not exist yet. That's expected at this stage.

No setters, additional constructors, helper methods, or dependencies are necessary for these three files.


You'll need to create four more Java files. We'll use an abstract class for `Creature` so that both creatures can share the same `canCarry()` logic without duplicating code.

## **1.&#x20;**`Creature.java`

Location: `edu/oop/guild/creature/`


package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

public abstract class Creature {

    public abstract String name();

    public abstract int carryingCapacityKg();

    public abstract RealmType nativeRealm();

    public boolean canCarry(DeliveryRequest request) {
        if (request == null) {
            throw new NullPointerException();
        }

        return request.getWeightKg() <= carryingCapacityKg()
                && request.getDestinationRealm() == nativeRealm();
    }
}


### **How it works**

- `abstract class` means you cannot directly create a `Creature` object.
- The three abstract methods must be implemented by any concrete subclass.
- `canCarry()` is already implemented, so subclasses automatically inherit it.
- A creature can carry a package if its weight is within the creature's capacity and its destination matches the creature's native realm.

This demonstrates **abstraction and inheritance**.

## **2.&#x20;**`CloudDragon.java`

Location: `edu/oop/guild/creature/`


package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

public class CloudDragon extends Creature {

    @Override
    public String name() {
        return "Nimbus the Cloud Dragon";
    }

    @Override
    public int carryingCapacityKg() {
        return 80;
    }

    @Override
    public RealmType nativeRealm() {
        return RealmType.SKY;
    }
}


### **How it works**

`extends Creature` means `CloudDragon` inherits from `Creature`.

It implements the three abstract methods by returning its specific name, weight capacity, and native realm.

`@Override` indicates that a method implements or overrides a method from the parent class.

There is no need to implement `canCarry()` again because it is inherited.

## **3.&#x20;**`TunnelMole.java`

Location: `edu/oop/guild/creature/`


package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

public class TunnelMole extends Creature {

    @Override
    public String name() {
        return "Grumble the Tunnel Mole";
    }

    @Override
    public int carryingCapacityKg() {
        return 30;
    }

    @Override
    public RealmType nativeRealm() {
        return RealmType.UNDERGROUND;
    }
}


### **How it works**

This works exactly like `CloudDragon`, but returns different values.

Both subclasses inherit the same carrying logic but provide their own values.

This also demonstrates **polymorphism**. A variable of type `Creature` can hold either type of creature:


Creature creature = new CloudDragon();


When `canCarry()` calls `carryingCapacityKg()`, Java uses the implementation from the actual creature.

## **4.&#x20;**`DeliveryPlan.java`

Location: `edu/oop/guild/model/`


package edu.oop.guild.model;

import edu.oop.guild.creature.Creature;

public class DeliveryPlan {
    private final DeliveryRequest request;
    private final Creature courier;
    private final String sealedLabel;
    private final int priceInCoins;

    public DeliveryPlan(DeliveryRequest request, Creature courier,
            String sealedLabel, int priceInCoins) {

        if (request == null || courier == null || sealedLabel == null) {
            throw new NullPointerException();
        }

        if (priceInCoins < 0) {
            throw new IllegalArgumentException();
        }

        this.request = request;
        this.courier = courier;
        this.sealedLabel = sealedLabel;
        this.priceInCoins = priceInCoins;
    }

    public DeliveryRequest getRequest() {
        return request;
    }

    public Creature getCourier() {
        return courier;
    }

    public String getSealedLabel() {
        return sealedLabel;
    }

    public int getPriceInCoins() {
        return priceInCoins;
    }

    public String summary() {
        return courier.name() + " delivers " + sealedLabel
                + " for " + priceInCoins + " coins";
    }
}


### **How it works**

This is very similar to `DeliveryRequest`. It simply stores information, validates constructor arguments, and provides getters.

The difference is that `DeliveryRequest` represents what someone wants delivered, while `DeliveryPlan` represents how it will be delivered.

The constructor rejects null objects and negative prices. A price of zero is allowed.

The `summary()` method combines the stored information into a readable string:


Nimbus the Cloud Dragon delivers ☁ Snack crate to Sky Kingdom ☁ for 22 coins


Notice that the courier field is of type `Creature`, not `CloudDragon` or `TunnelMole`. This allows the plan to work with either creature without needing separate implementations.

## **Progress**

**Production files**

**7 / 22**

PackageType.java

RealmType.java

DeliveryRequest.java

Creature.java

CloudDragon.java

TunnelMole.java

DeliveryPlan.java

I checked these implementations against the original `CreatureTest.java`, `DeliveryPlanTest.java`, and `DeliveryPlannerTest.java`. They satisfy the relevant requirements, although I have not executed Maven.

I chose an abstract class rather than an interface for `Creature` to keep the shared logic simple. No additional fields, constructors, or helper methods are needed.

**Next up:** the four pricing strategy files.


Next, create seven Java files: four in the `strategy` package and three in the `seal` package. We'll keep everything simple and use interfaces for both.

# **1. Strategies**

Location: `src/main/java/edu/oop/guild/strategy/`

## `DeliveryCostStrategy.java`


package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public interface DeliveryCostStrategy {
    int estimateCoins(DeliveryRequest request);
}


### **How it works**

This interface defines a common method that every pricing strategy must implement. Each strategy calculates the delivery price differently.

## `StandardDeliveryStrategy.java`


package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {

    @Override
    public int estimateCoins(DeliveryRequest request) {
        int cost = 10 + request.getWeightKg()
                + 2 * request.getDistanceLeagues();

        if (request.isFragile()) {
            cost += 5;
        }

        return cost;
    }
}


### **How it works**

The standard delivery price consists of:

- 10 base coins.
- 1 coin per kilogram.
- 2 coins per league.
- 5 additional coins if fragile.

For example, a fragile package weighing 3 kg traveling 4 leagues costs:

\\(10+3+2(4)+5=26\\)

A null request automatically throws `NullPointerException` when we attempt to call its getter, so a separate null check is unnecessary.

## `ExpressDeliveryStrategy.java`


package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {

    @Override
    public int estimateCoins(DeliveryRequest request) {
        int cost = 25 + 2 * request.getWeightKg()
                + 4 * request.getDistanceLeagues();

        if (request.isFragile()) {
            cost += 10;
        }

        return cost;
    }
}


### **How it works**

This works just like the standard strategy but charges more:

- 25 base coins.
- 2 coins per kilogram.
- 4 coins per league.
- 10 additional coins if fragile.

For example, a fragile package weighing 10 kg traveling 3 leagues costs:

\\(25+2(10)+4(3)+10=67\\)

## `CarefulDeliveryStrategy.java`


package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {

    @Override
    public int estimateCoins(DeliveryRequest request) {
        int cost = 20 + 2 * request.getWeightKg()
                + 2 * request.getDistanceLeagues();

        if (request.getPackageType() == PackageType.POTION) {
            cost += 5;
        } else if (request.getPackageType() == PackageType.ARTIFACT) {
            cost += 17;
        }

        return cost;
    }
}


### **How it works**

The careful strategy charges based on the package type instead of fragility.

- 20 base coins.
- 2 coins per kilogram.
- 2 coins per league.
- 5 additional coins for potions.
- 17 additional coins for artifacts.

The provided tests expect these results for a 2 kg package traveling 2 leagues:

| Package type | Calculation     | Cost |
| ------------ | --------------- | ---- |
| FOOD         | 20 + 4 + 4      | 28   |
| POTION       | 20 + 4 + 4 + 5  | 33   |
| ARTIFACT     | 20 + 4 + 4 + 17 | 45   |

**Note:** The exact pricing formulas are not explicitly provided by the assignment. I inferred these formulas from the strategy and planner tests. The careful strategy's weight and distance rates are design choices, and the tests do not specify a fragile surcharge for it.

### **Why this is the Strategy pattern**

All three classes implement the same interface. This allows another class to use any pricing strategy without knowing how it calculates its price.


DeliveryCostStrategy strategy = new ExpressDeliveryStrategy();
int cost = strategy.estimateCoins(request);


You could replace `ExpressDeliveryStrategy` with `StandardDeliveryStrategy` without changing anything else.

# **2. Seals**

Location: `src/main/java/edu/oop/guild/seal/`

## `PackageSeal.java`


package edu.oop.guild.seal;

public interface PackageSeal {
    String apply(String label);
    int durability();
}


### **How it works**

Every package seal must implement two methods:

- `apply()` formats the package label.
- `durability()` returns the strength of the seal.

## `SkyRibbonSeal.java`


package edu.oop.guild.seal;

public class SkyRibbonSeal implements PackageSeal {

    @Override
    public String apply(String label) {
        if (label == null) {
            throw new NullPointerException();
        }

        return "☁ " + label + " ☁";
    }

    @Override
    public int durability() {
        return 7;
    }
}


### **How it works**

The `apply()` method surrounds the given label with cloud symbols.

For example:


new SkyRibbonSeal().apply("Cookies")


Returns:


☁ Cookies ☁


The null check is necessary because Java string concatenation would otherwise convert a null label into the string `"null"` instead of throwing an exception.

## `GlowStoneSeal.java`


package edu.oop.guild.seal;

public class GlowStoneSeal implements PackageSeal {

    @Override
    public String apply(String label) {
        if (label == null) {
            throw new NullPointerException();
        }

        return "◆ " + label + " ◆";
    }

    @Override
    public int durability() {
        return 12;
    }
}


### **How it works**

This works exactly like `SkyRibbonSeal`, except it uses diamond symbols and has a durability of 12.


new GlowStoneSeal().apply("Mushrooms")


Returns:


◆ Mushrooms ◆


Both seals implement the same interface so the delivery planner can use either one without needing to know which specific seal it received.

# **3. Progress**

**Production files implemented**

**14 / 22**

Model

4/4

Creatures

3/3

Strategies

4/4

Seals

3/3

Factories

0/4

Guild log

0/1

Notifications

0/3

Delivery planner

0/1

I checked these implementations against the original `DeliveryCostStrategyTest.java`, `PackageSealTest.java`, and `DeliveryPlannerTest.java`. They satisfy the expected results, but I have not executed Maven.

No additional constructors, fields, helper methods, or dependencies are necessary.

**Next up:** the factories and factory provider.



You'll need to create four Java files in `src/main/java/edu/oop/guild/factory/`.

These implement the **Abstract Factory pattern**, which allows us to create related objects (a creature and a seal) for a particular realm.

## **1.&#x20;**`RealmFactory.java`


package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;

public interface RealmFactory {
    Creature createCourier();
    PackageSeal createSeal();
}


### **How it works**

This interface defines two methods that every realm factory must implement. Each factory is responsible for creating a courier and a package seal.

## **2.&#x20;**`SkyRealmFactory.java`


package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.creature.CloudDragon;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.seal.SkyRibbonSeal;

public class SkyRealmFactory implements RealmFactory {

    @Override
    public Creature createCourier() {
        return new CloudDragon();
    }

    @Override
    public PackageSeal createSeal() {
        return new SkyRibbonSeal();
    }
}


### **How it works**

The sky realm factory creates the two objects associated with the sky realm:

- A `CloudDragon` as the courier.
- A `SkyRibbonSeal` as the package seal.

Each method simply creates and returns a new object.

## **3.&#x20;**`UndergroundRealmFactory.java`


package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.creature.TunnelMole;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.seal.GlowStoneSeal;

public class UndergroundRealmFactory implements RealmFactory {

    @Override
    public Creature createCourier() {
        return new TunnelMole();
    }

    @Override
    public PackageSeal createSeal() {
        return new GlowStoneSeal();
    }
}


### **How it works**

This works exactly like `SkyRealmFactory`, except it creates the objects associated with the underground realm.

## **4.&#x20;**`RealmFactoryProvider.java`


package edu.oop.guild.factory;

import edu.oop.guild.model.RealmType;

public class RealmFactoryProvider {

    public RealmFactory forRealm(RealmType realmType) {
        if (realmType == null) {
            throw new NullPointerException();
        }

        if (realmType == RealmType.SKY) {
            return new SkyRealmFactory();
        }

        return new UndergroundRealmFactory();
    }
}


### **How it works**

The provider simply determines which factory to return based on the realm.

- If the realm is null, throw an exception.
- If the realm is `SKY`, return a sky factory.
- Otherwise, return an underground factory, since there are only two possible realms.

## **How everything works together**

For example:


RealmFactoryProvider provider = new RealmFactoryProvider();
RealmFactory factory = provider.forRealm(RealmType.SKY);

Creature courier = factory.createCourier();
PackageSeal seal = factory.createSeal();


The courier will be a `CloudDragon`, and the seal will be a `SkyRibbonSeal`.

This is the Abstract Factory pattern because we can create a family of related objects without needing to know their concrete classes.

## **Progress**

**Production files implemented**

**18 / 22**

Model

4/4

Creatures

3/3

Strategies

4/4

Seals

3/3

Factories

4/4

Guild log

0/1

Notifications

0/3

Delivery planner

0/1

I checked all four implementations against the seven test cases in the original `RealmFactoryTest.java`. They meet the tested requirements, although I have not executed Maven.

No additional fields, constructors, or helper methods are needed.

**Next up:** the singleton guild log and notification adapter.

Since you've implemented the model, creatures, strategies, seals, and factories, you can test all of those components before moving on.

**The only issue is that&#x20;**`mvn clean test`**&#x20;will currently fail to compile the entire test suite** because you haven't implemented the guild log, notifications, or delivery planner yet.

Instead, we'll temporarily run only the seven test classes corresponding to the code you've written, without modifying any of the provided tests.

## **1. Check your Maven and Java installations**

Open a terminal in the project directory containing `pom.xml`.

Run:


mvn -version


Make sure Maven is available and is using Java 17 or a compatible newer version.

## **2. Verify your production code compiles**

Run:


mvn clean compile


You should see:


BUILD SUCCESS


This compiles your production code without compiling or running the tests. It verifies that your packages, imports, class definitions, and method implementations compile together correctly.

## **3. Run the tests for your completed classes**

The simplest way to do this without changing your original project is to make a temporary copy of the entire project folder.

In the **temporary copy only**, remove these three test files:


log/GuildLogTest.java
notification/NotificationAdapterTest.java
service/DeliveryPlannerTest.java


These depend on classes you haven't implemented yet.

Then, from the temporary project's root directory, run:


mvn clean test


I counted the individual test cases directly from your provided test files. You should get these results:

| Test class                 | Expected passing tests |
| -------------------------- | ---------------------- |
| `EnumLabelTest`            | 5                      |
| `DeliveryRequestTest`      | 9                      |
| `DeliveryPlanTest`         | 9                      |
| `CreatureTest`             | 13                     |
| `DeliveryCostStrategyTest` | 10                     |
| `PackageSealTest`          | 6                      |
| `RealmFactoryTest`         | 7                      |
| **Total**                  | **59**                 |

Your expected output is:


Tests run: 59, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS


Do not remove any tests from your actual assignment project.

## **4. Verify code coverage**

Still in the temporary copy, run:


mvn clean verify


Your assignment's Maven configuration requires both:

- 100% line coverage.
- 100% instruction coverage.

Open the following generated file in your browser to inspect the coverage:


target/site/jacoco/index.html


If coverage is below 100%, the report will show which lines have not been tested.

## **5. Verify the assignment requirements so far**

**Verification checklist**

0/10

All 18 production files are in the correct packages.

Production code compiles successfully.

All 59 currently applicable tests pass.

100% line coverage.

100% instruction coverage.

Strategy pattern implemented using a shared interface.

Abstract Factory pattern implemented using a shared interface.

Creatures use inheritance and polymorphism.

Model fields are private, demonstrating encapsulation.

Original tests and pom.xml remain unchanged.

## **6. What remains unfinished**

| Component                 | Status          |
| ------------------------- | --------------- |
| Model                     | Implemented     |
| Creatures                 | Implemented     |
| Strategies                | Implemented     |
| Seals                     | Implemented     |
| Factories                 | Implemented     |
| Singleton guild log       | Not implemented |
| Notification adapter      | Not implemented |
| Delivery planner          | Not implemented |
| Full project verification | Pending         |
| AI-use disclosure         | Pending         |

I reviewed the original tests and Maven configuration, but I haven't inspected your locally written code or executed your implementation. The expected results above assume you implemented the code as discussed.

**Start by running&#x20;**`mvn clean compile`**&#x20;in your actual project and send me the terminal output.** We can work through any issues from there.

That means Maven either isn't installed on Windows or isn't added to your system's PATH.

Since you're already using Eclipse, **you can use Eclipse's built-in Maven installation without installing anything separately.**

## **Run Maven through Eclipse**

1. Right-click `enchanted-courier-guild` in the Package Explorer.
2. Select **Run As → Maven build...**
3. In the **Goals** field, enter:
   
   clean compile
   
4. Leave everything else at its default.
5. Click **Run**.

The Eclipse Console should display the Maven build output.

If everything you've implemented so far compiles correctly, you should see:


[INFO] BUILD SUCCESS


## **Available Maven goals**

You can use the same process for all the required Maven commands:

| Goals           | Purpose                         |
| --------------- | ------------------------------- |
| `clean compile` | Verify production code compiles |
| `clean test`    | Run all unit tests              |
| `clean verify`  | Run tests and verify coverage   |

These are equivalent to running the corresponding `mvn` commands in your terminal.

For now, just run `clean compile` and send me the console output. We'll verify compilation before attempting the tests.

Maven is working correctly. All the dependencies downloaded successfully, and Maven found all 18 of your production source files.

However, there is a syntax error in `DeliveryPlan.java`.

## **The error**


DeliveryPlan.java:[13,1] not a statement
DeliveryPlan.java:[13,4] ';' expected


Both errors point to **line 13** of the same file.

## **How to fix it**

1. Open `DeliveryPlan.java` in Eclipse.
2. Press `Ctrl + L`.
3. Enter `13` and press Enter.
4. Check for accidentally inserted text, a typo, or a missing semicolon.

The constructor should look like this:


public DeliveryPlan(DeliveryRequest request, Creature courier,
        String sealedLabel, int priceInCoins) {

    if (request == null || courier == null || sealedLabel == null) {
        throw new NullPointerException();
    }

    if (priceInCoins < 0) {
        throw new IllegalArgumentException();
    }

    this.request = request;
    this.courier = courier;
    this.sealedLabel = sealedLabel;
    this.priceInCoins = priceInCoins;
}


## **Current verification status**

| Check                        | Status           |
| ---------------------------- | ---------------- |
| Maven working                | PASS             |
| Dependencies downloaded      | PASS             |
| Java compiler working        | PASS             |
| All 18 source files detected | PASS             |
| Production code compilation  | FAIL             |
| Unit tests                   | Not yet run      |
| Code coverage                | Not yet verified |

The Java 17 warning and missing resources directory message are not causing the build failure. You can ignore those for now.

**Paste your current&#x20;**`DeliveryPlan.java`**&#x20;here.** I can identify the exact syntax error rather than guessing from the compiler output.

**Perfect — all 18 of your production files compile successfully.**

The Java 17 warning is nonfatal and does not require any changes.

| Verification                     | Status  |
| -------------------------------- | ------- |
| Maven configuration              | PASS    |
| Dependencies                     | PASS    |
| All 18 production files detected | PASS    |
| Production code compilation      | PASS    |
| Unit tests                       | Pending |
| Code coverage                    | Pending |

## **Next: Run the unit tests**

Since the remaining classes haven't been implemented, make a temporary copy of your project for testing.

1. Copy the entire `enchanted-courier-guild` project folder.
2. Name the copy `enchanted-courier-guild-testing`.
3. In Eclipse, select **File → Import → Maven → Existing Maven Projects**.
4. Select the copied project folder. If Eclipse reports a duplicate project name, rename the temporary project during import.
5. In the temporary copy only, remove these three test classes:
   - `GuildLogTest.java`
   - `NotificationAdapterTest.java`
   - `DeliveryPlannerTest.java`
6. Right-click the temporary project and select **Run As → Maven build...**
7. Enter the following goals:


clean verify


8\. Click **Run**.

This will test your completed components and check their code coverage in one run.

**Do not delete or modify any tests in your original project.**

Send me the console output afterward. Compilation is now confirmed, but we still need to verify that your implementations behave correctly and meet the coverage requirements.
```

### Spencer Reflection

I accepted most of the AI output. A lot of it was actually just information to help me understand the assignment and each task that I needed to complete. I did verify the code and approved it, and it seemed to work correctly. I am satisfied with its results.

## Max Limpiphiphatn

I used claude sonnet 5.5 med for this assignment
### AI IN
i have an assignment where im pretty sure i need to convert java maven test files into the actual source using these design patterns: strategy pattern, abstract factory patter, singleton pattern and adapter pattern. 

What can you with this:



package edu.oop.guild.notification;

import edu.oop.guild.creature.CloudDragon;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;
import edu.oop.guild.model.RealmType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class NotificationAdapterTest {
    @Test
    void legacyOwlScrollDispatchesValidScroll() {
        LegacyOwlScroll owlScroll = new LegacyOwlScroll();
        assertEquals("Owl scroll sent to Sky Kingdom: The muffins have landed",
                owlScroll.dispatchScroll("Sky Kingdom", "The muffins have landed"));
    }

    static Stream<Arguments> invalidScrolls() {
        return Stream.of(
                Arguments.of(null, "Hi"),
                Arguments.of("   ", "Hi"),
                Arguments.of("Sky", null),
                Arguments.of("Sky", "   ")
        );
    }

    @ParameterizedTest
    @MethodSource("invalidScrolls")
    void legacyOwlScrollRejectsBlankInputs(String recipient, String inscription) {
        assertThrows(IllegalArgumentException.class, () -> new LegacyOwlScroll().dispatchScroll(recipient, inscription));
    }

    @Test
    void adapterTurnsDeliveryPlanIntoLegacyScrollMessage() {
        DeliveryRequest request = new DeliveryRequest(PackageType.POTION, 3, 4, RealmType.SKY, true);
        DeliveryPlan plan = new DeliveryPlan(request, new CloudDragon(), "☁ Potion case to Sky Kingdom ☁", 26);
        NotificationChannel channel = new OwlScrollNotificationAdapter(new LegacyOwlScroll());

        assertEquals("Owl scroll sent to Sky Kingdom: Nimbus the Cloud Dragon delivers ☁ Potion case to Sky Kingdom ☁ for 26 coins",
                channel.send(plan));
    }

    @Test
    void adapterRejectsNullLegacyScroll() {
        assertThrows(NullPointerException.class, () -> new OwlScrollNotificationAdapter(null));
    }

    @Test
    void adapterRejectsNullPlan() {
        assertThrows(NullPointerException.class, () -> new OwlScrollNotificationAdapter(new LegacyOwlScroll()).send(null));
    }
}

//

open pom.xml for further information

//

the rest of the files were completed already, thesse are the ones left to be compleyed

GuildLogTest.java

DeliveryPlannerTest.java 
 
NotificationAdapterTest.java

//

sorry, here are the already completed filess for you to reference.

CloudDragon.java

Creature.java

TunnelMole.java

RealmFactory.java

RealmFactoryProvider.java

SkyRealmFactory.java

UndergroundRealmFactory.java

DeliveryPlan.java

DeliveryRequest.java

PackageType.java

RealmType.java

GlowStoneSeal.java

PackageSeal.java

SkyRibbonSeal.java

CarefulDeliveryStrategy.java

DeliveryCostStrategy.java

ExpressDeliveryStrategy.java

StandardDeliveryStrategy.java

what did you reference in order to write the code, give example as if i were to do this by hand

### AI Outputs

This test only exercises the **Adapter pattern**: `LegacyOwlScroll` is the adaptee, `NotificationChannel` is the target interface, and `OwlScrollNotificationAdapter` bridges the two. The other three patterns (Strategy, Abstract Factory, Singleton) will have to come from your other test files, so send those over when you're ready.

Here are the three classes this test needs, all in `edu.oop.guild.notification`.

**NotificationChannel.java** (target interface)
```java
package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

public interface NotificationChannel {
    String send(DeliveryPlan plan);
}
```

**LegacyOwlScroll.java** (adaptee, the old API with its own incompatible method)
```java
package edu.oop.guild.notification;

public class LegacyOwlScroll {
    public String dispatchScroll(String recipient, String inscription) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient must not be blank");
        }
        if (inscription == null || inscription.isBlank()) {
            throw new IllegalArgumentException("Inscription must not be blank");
        }
        return "Owl scroll sent to " + recipient + ": " + inscription;
    }
}
```

**OwlScrollNotificationAdapter.java** (adapter)
```java
package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;
import java.util.Objects;

public class OwlScrollNotificationAdapter implements NotificationChannel {
    private final LegacyOwlScroll legacyOwlScroll;

    public OwlScrollNotificationAdapter(LegacyOwlScroll legacyOwlScroll) {
        this.legacyOwlScroll = Objects.requireNonNull(legacyOwlScroll, "legacyOwlScroll");
    }

    @Override
    public String send(DeliveryPlan plan) {
        Objects.requireNonNull(plan, "plan");

        String recipient = plan.request().realm().getDisplayName();   // "Sky Kingdom"
        String inscription = plan.creature().getName() + " delivers "
                + plan.description() + " for " + plan.cost() + " coins";

        return legacyOwlScroll.dispatchScroll(recipient, inscription);
    }
}
```

**What the test tells you**
- `NullPointerException` for a null scroll or null plan means `Objects.requireNonNull`, while `IllegalArgumentException` for blank inputs is the legacy class's own validation.
- The expected output, `"Nimbus the Cloud Dragon delivers ☁ Potion case to Sky Kingdom ☁ for 26 coins"`, is built from three parts of the plan: the creature's full name ("Nimbus the Cloud Dragon"), the description string, and the cost.
- The recipient, `"Sky Kingdom"`, comes from `RealmType.SKY`.

**What I had to guess**
The accessors in the adapter (`plan.request().realm().getDisplayName()`, `plan.creature().getName()`, `plan.description()`, `plan.cost()`) are placeholders. They depend on how `DeliveryPlan`, `DeliveryRequest`, `RealmType` and `CloudDragon` are written, and those classes come from other tests. Once you share those (or tell me their constructors and getters), I can fix the names, and I can also build out Strategy, Abstract Factory and Singleton from the rest of the tests.

I haven't opened your `pom.xml`. If you want, I can check the Java version and JUnit setup so the code matches (for example, whether you can use `record` for `DeliveryPlan`).

//

The pom tells me a few things that change how the code should be written.

**What it says**
- **Java 17.** You can use `record` for `DeliveryPlan` and `DeliveryRequest`, and `String.isBlank()` (which my `LegacyOwlScroll` already uses) is available. Records also fit the test: `new DeliveryPlan(request, new CloudDragon(), "...", 26)` and the adapter's `plan.request()` and `plan.cost()` calls both match record accessor style.
- **JUnit 5.10.2 via the `junit-jupiter` aggregate.** That includes `junit-jupiter-params`, so `@ParameterizedTest` and `@MethodSource` work without extra dependencies.
- **No Mockito or other libraries.** Nothing can be mocked, so your classes need real, testable implementations.
- **UTF-8 source encoding.** The `☁` characters in the test strings are fine.

**The important one: JaCoCo requires 100% coverage**
The `verify` phase fails the build unless **100% of lines and 100% of instructions** in the whole project are covered by tests. For you this means:
- **Don't add code the tests don't exercise.** Extra getters, `toString()` overrides, helper methods or fallback branches will fail `mvn verify` unless a test calls them. Write only what the tests demand.
- **The adapter code I gave you is safe.** Every line is hit: the null-scroll and null-plan tests cover both `requireNonNull` calls, and the four invalid-scroll cases cover both `throw` lines in `LegacyOwlScroll`.
- **Records and enums are mostly fine.** JaCoCo 0.8.12 ignores compiler-generated `equals`, `hashCode` and `toString` on records, and `values()` and `valueOf()` on enums.
- **Singletons need care.** A private constructor is only covered if a test calls `getInstance()`, and any extra branches (like lazy-init null checks) need tests that reach both paths.

This also helps you work backwards from the tests: if a line can't be justified by an assertion in some test, it probably shouldn't exist.

For the other three patterns, send me the remaining test files (or paste them) and I'll build the Strategy, Abstract Factory and Singleton code the same way. I can also write the model classes (`DeliveryPlan`, `DeliveryRequest`, `PackageType`, `RealmType`, `CloudDragon`) so the adapter's guessed accessors line up with real ones.

//

Those tests show my earlier guesses for the adapter were wrong (`DeliveryPlan` isn't accessed like a record). I'll check whether any of the already-completed files were uploaded too.

I'll write the five classes these three tests need: `GuildLog`, `DeliveryPlanner` and the three notification classes.

I wrote the five missing classes, but `DeliveryPlanner` and the adapter call methods on your finished classes that I couldn't see, so I guessed some names. I haven't compiled or run any of it.

| Class | Pattern | Test it satisfies |
|---|---|---|
| `GuildLog` | Singleton | `GuildLogTest` |
| `NotificationChannel`, `LegacyOwlScroll`, `OwlScrollNotificationAdapter` | Adapter | `NotificationAdapterTest` |
| `DeliveryPlanner` | Uses Abstract Factory, Strategy and Singleton together | `DeliveryPlannerTest` |

**What the tests fix**
- **`GuildLog`:** it uses eager initialization, a private constructor and an unmodifiable `entries()` view. `record(null)` throws `NullPointerException`, as the test expects.
- **`DeliveryPlan`:** it is not a record. The tests call `getCourier()`, `getSealedLabel()` and `getPriceInCoins()`, and the constructor takes `(request, courier, label, price)`. My first adapter used the wrong accessors; the new one uses these.
- **`DeliveryPlanner`:** it follows the test order. Null checks come first, then the courier is built from the factory and checked, and only then are the label and price computed and the log written. That order is why `failedPlanDoesNotWriteToLog` passes.

**Names I guessed**

If any of these differ in your existing code, fix them; they are the only places where the new code touches your finished classes.

| Where | Guess |
|---|---|
| `DeliveryPlanner` | `RealmFactory.createCourier()` returns a `Courier` (in `edu.oop.guild.creature`) |
| `DeliveryPlanner` | `courier.canCarry(request)` is what throws `IllegalStateException` for the wrong realm |
| `DeliveryPlanner` | `realmFactory.createSealer().seal(request)` builds `"☁ Snack crate to Sky Kingdom ☁"` |
| `DeliveryPlanner` | `costStrategy.calculateCost(request, courier)` returns an `int` |
| Adapter | `plan.getRequest().getRealm().getDisplayName()` returns `"Sky Kingdom"` |
| Adapter and planner | `courier.getName()` returns `"Nimbus the Cloud Dragon"` |

If you paste `RealmFactory`, `DeliveryCostStrategy`, `DeliveryPlan` and the creature base class, I can correct the calls to match.

**Coverage**
These classes add no code that the tests don't exercise, so they shouldn't break the 100% JaCoCo check.

Thanks, that settles the guesses. I'll update the planner and adapter to use your real method names.

I updated `DeliveryPlanner` and `OwlScrollNotificationAdapter` to use your real classes. `GuildLog`, `NotificationChannel` and `LegacyOwlScroll` didn't need changes. I haven't compiled or run `mvn verify`, but I traced the test values by hand and they match.

**What changed**
- **`OwlScrollNotificationAdapter`:**
  - The recipient comes from `plan.getRequest().getDestinationRealm().displayName()`.
  - The message comes from your existing `plan.summary()`, which already produces `"Nimbus the Cloud Dragon delivers ☁ … ☁ for 26 coins"`, so the adapter doesn't rebuild it.
- **`DeliveryPlanner`:**
  - The courier comes from `realmFactory.createCourier()`, and `courier.canCarry(request)` decides whether to throw `IllegalStateException`.
  - The label is `PackageType.label() + " to " + RealmType.displayName()`, then `realmFactory.createSeal().apply(...)`.
  - The price comes from `costStrategy.estimateCoins(request)`.
  - It logs `plan.summary()` only after the `DeliveryPlan` is successfully built.

**Hand-traced against the tests**
- **Sky:** the Food, 2 kg, 5 leagues, Standard request costs 10 + 2 + 10 = 22, with label `☁ Snack crate to Sky Kingdom ☁`. The log entry reads `Nimbus the Cloud Dragon delivers ☁ Snack crate to Sky Kingdom ☁ for 22 coins`.
- **Underground:** the Artifact, 10 kg, 3 leagues, fragile, Express request costs 25 + 20 + 12 + 10 = 67, carried by `TunnelMole` (30 kg capacity).
- **Wrong realm:** a Potion headed Underground with the Sky factory fails `canCarry`, because `CloudDragon` is native to `SKY`. The exception is thrown before `log.record`, so the log stays empty.

**Coverage**
Everything I added is exercised by the tests, so it shouldn't trip the 100% JaCoCo rule. Your own classes may not be fully covered by these tests alone. `RealmFactoryProvider`, `CarefulDeliveryStrategy` and the `durability()` methods in the seal classes aren't used by the three tests you gave me, so I assume your earlier tests cover them. If `mvn verify` still reports a coverage gap, send me the report and I'll track it down.

//