# AI-Use Disclosure: Enchanted Courier Guild (Group Assignment 4)

 Mirrah Conner (Part 1: model, creature, strategy, seal, factory packages)


## 1. AI tool used

Claude (Anthropic), model Claude Opus 5.5, used through the Claude app on December 6, 2026.

## 2. How I used it

1. Project setup: I had first created a plain Java project and cloned an empty GitHub repository. Claude explained how to copy the provided Maven starter project into our repository, push it, and import it into Eclipse as an Existing Maven Project. It also showed me how to remove leftover files (bin/, module-info.java) and add a .gitignore.
2. Writing the Part 1 code: Claude read the provided JUnit tests for the model, creature, strategy, seal, and factory packages and generated classes to satisfy them.
3. Troubleshooting tests: Claude explained why running the whole src/test/java folder showed "Runs: 0/0" (ClassNotFoundException: GuildLog, because my partner's classes did not exist yet). It told me to run each of my test packages separately.

## 3. Prompts I submitted

1. (with the assignment PDF and a screenshot of Eclipse) "I'm trying to do my assignment and my teammate who is also doing this project has already created a GitHub repository, and i tried to import the project in the eclipse but i think i did it wrong from what the assignment is asking me and i'm trying to the the first half of the assignment and let my partner do the last half so tell me how to import the project and step by step on how to complete the first half of the project so I can leave the second half for my partner"
2. (with enchanted-courier-guild.zip) "so is the what i'm unzipping and then importing into my repository"
3. (with a screenshot of the GitHub repo) "this the github repository"
4. "wait no i just need help and instructions on how to put the zip in the project"
5. (with a screenshot of the Import Maven Projects dialog) "so what should i do now"
6. "so the zip file i put it in the eclipse workspace folder on my laptop but eclipse won't let me access it"
7. (with a screenshot) "so this is correct, right ?"
8. (with a screenshot) "what about now, is it good?"
9. "i want you to help you add the Part1-src-main.zip files and check that they pass. but first tell me if the first half contains Strategy Pattern ... [and] Abstract Factory Pattern ..." (I pasted the pattern descriptions from the assignment.)
10. (with a screenshot) "the zip file is in eclipse workspace file in the CMP_CS_3330_A4 file"
11. (with screenshots of Terminal and the JUnit panel) "this is it", "it keeps showing"
12. "they all passed"
13. "help me add this [the AI-use disclosure requirements] to my project on eclipse"
14. "i just want to create a md file and then input the text in comment form"

## 4. Responses and outputs received

Setup instructions (summarized):
- My clone was empty because the starter project had not been pushed yet, and my Eclipse project was a plain Java project, not a Maven project.
- Steps: delete the wrong project, unzip the starter, copy its contents into the repo folder with cp -R, delete target/, add a .gitignore, commit and push, then use File > Import > Maven > Existing Maven Projects with Browse (Eclipse does not understand ~ in a path).
- Cleanup: remove the leftover bin/ and src/module-info.java, and add bin/ and .DS_Store to .gitignore.
- Git workflow: work on a part1 branch, push it, open a pull request, and merge into main so my partner can pull.

Code generated (Part1-src-main.zip): Claude wrote these 17 files.
- edu.oop.guild.model: PackageType, RealmType, DeliveryRequest, DeliveryPlan (enums with labels; immutable domain classes with constructor validation)
- edu.oop.guild.creature: Creature (abstract), CloudDragon, TunnelMole (shared canCarry rule: same realm and within weight capacity)
- edu.oop.guild.strategy: DeliveryCostStrategy (interface), StandardDeliveryStrategy, ExpressDeliveryStrategy, CarefulDeliveryStrategy (Strategy pattern)
- edu.oop.guild.seal: PackageSeal (interface), SkyRibbonSeal, GlowStoneSeal
- edu.oop.guild.factory: RealmFactory (interface), SkyRealmFactory, UndergroundRealmFactory, RealmFactoryProvider (Abstract Factory pattern)

Pricing formulas Claude chose (the tests only fix the final coin values):
- Standard = 10 + 1 x weight (kg) + 2 x distance (leagues), plus 5 if fragile
- Express = 2 x Standard + 5
- Careful = Standard + a handling fee by package type (Food 12, Potion 17, Artifact 29)

Claude first wrote RealmFactoryProvider with a switch, then changed it to an EnumMap lookup table. It explained that a switch over an enum can leave a hidden branch that might fail the project's 100% JaCoCo coverage check.

Verification Claude did: Claude could not download Maven plugins in its environment. Instead it compiled the classes with javac and checked them against every expected value in the seven Part 1 test files, and it reported that all checks passed.

## 5. Reflection

Accepted: I accepted the setup steps and the generated Part 1 code. I confirmed it shows the two patterns my half was responsible for: Strategy (one interface, three pricing classes) and Abstract Factory (one factory interface, two realm factories, each creating a matching courier and seal).

Verified myself: I ran the JUnit tests in Eclipse for each Part 1 package (model, creature, strategy, seal, factory). All of them passed with 0 errors and 0 failures. I also checked git status before committing so that only source files and .gitignore were added.

Changed / rejected: I did not follow Claude's first suggestion to start coding right away, because I first needed help importing the project. I asked it to give only the import steps first. [Add anything else you changed, rejected, or would do differently.]


# Group Member 2 AI-Use Disclosure

 Alexis Lieberman (Part 2)


## 1. AI tool used

Claude (Anthropic), model Claude Sonnet 5.5, on December 8, 2026.

## 2. How I used it

1. Assistance in Singleton review and implementation

## 3. Prompts I submitted

1. help me write a generic singleton getinstance class in java

## 4. Responses and outputs received

1. Java won't let a static field use a class's type parameter (static T instance doesn't compile), so a truly generic singleton needs a registry keyed by Class<T>.
*code*
The JVM doesn't load Holder until getInstance() is first called, and class initialization is guaranteed thread-safe.
An enum with a single INSTANCE constant is another option. It's also safe against reflection and serialization attacks.

## 5. Reflection

Accepted: 

Verified myself:

Changed / rejected:


