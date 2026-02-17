# **My Personal Project**

## Find Your Perfect Car 

### Project Overview
- ***What will the application do?***
  - This is a program designed intending to help 
  users to find the most suitable car for them, based
  on their personal preferences, including preferred
  size, preferred pricing, preferred brands etc. To 
  utilize this program, users will be first offered
  to choose from a wide range of characteristics
  of cars based on their personal preferences and 
  personal needs from a variety of perspectives.
  After users declare their preferences, the users
  will be able to manually add vehicles to the list,
  filtered by the preferences that they entered, and the program
  will also be able to search from a built database to provide a list
  of cars that meet most of the requirements.
- ***Who will use it?***
  - From a developer's standpoint, I believe that
  everyone who struggles to make a decision on what
  car to purchase and people who had limited amount
  of knowledge about different models of cars will
  benefit from utilizing this program. Furthermore,
  people who are clear about their ideal car model
  will also gain advantages from this program, by
  viewing a gallery of various cars that meet their
  requirements. It never hurts to have more choices
  when it comes to shopping for a car.
- ***Why is this project of interest to you?***
  - Personally, I have developed a strong interest
  in the vehicle industry since I was young. Developing
  the "Find Your Perfect Car" program provides me with 
  an opportunity to correlate my two interests, which
  are automobiles and computer science. Further, 
  choosing an ideal car is often a difficult job, and
  many people eventually regret on their choices. Thus,
  I believe that it is extremely valuable to develop
  such a program to relieve people's stress and help
  them to make their best decision.


#### User Stories (phase 0)
- As a user, I want to be able to add or remove a model of 
car to a list of potential cars that I might purchase, for
comparisons.
- As a user, I want to compare between vehicles in the list,
and the vehicle that loses the comparison will be dropped,
which will help me narrow the selections
- As a user, I want to be able to modify my first declared
preferences, in order to make my best decision if I changed
my mind throughout the process of browsing for my dream vehicle.
- As a user, I want to prioritize one of the preferences, to
make it the only criteria to help me make a decision

#### User Stories (phase 2)
- As a user, I want to be noticed to save my vehicle choices list 
to file and have the option to do so or not, as I select
the quit option from the application menu
- As a user, when I start the application, I want to be given
the option to load my vehicle choices list from file.

# Instructions for Grader

- You can generate the first required event by: The first event involves displaying
the user's preference. First, you need to enter the information of your
preference to the panel located beside the "Display user's preference"
button, in the order as stated in the PreferenceInformationArea class,
which is preferredBrandName, preferredPrice, preferredSize,
preferredHorsepower and preferredCylinderType. After entering the information,
you can click the "Display user's preference" button to add your preference to
the "PrintPreference" frame, listed in order. This step is the mandatory first
step since adding vehicles to the choiceList requires the preference.

- You can generate the second required event by: the second event involves adding vehicles
to the PrintChoiceSet frame. First, you need to enter the information of the
vehicles you want to add to the panel located beside the "Add Vehicle" button,
in the order as stated in the VehicleInformationArea class, which is modelName,
brandName, price, size, horsepower and cylinderType. After entering the information,
you can click the "add vehicle" button to add your vehicle to the "PrintChoiceSet"
frame, listed in order. If the vehicle you entered meets the preference you setted,
the vehicle will be added to the frame and displayed.

- You can locate my visual component by running the program: The visual component is the 
background image of the GUI, which is a car logo.

- You can save the state of the application by clicking the File menu
located in the menuBar at the top of the GUI, and click save, or clicking command/ctrl S,
after pressing the File menu.

- You can load the state of the application by clicking the File menu
located in the menuBar at the top of the GUI, and click load, or clicking command/ctrl L, 
after pressing the File menu.

- Third event: the user can exit the application by clicking exit in the File menu, or
pressing command/ctrl E, after clicking the File menu.

# Phase 4: Task 2

- Example 1:
Wed Aug 10 21:16:09 PDT 2022
User created their preference

Wed Aug 10 21:16:09 PDT 2022
Added Vehicle: E53

Wed Aug 10 21:16:12 PDT 2022
Added Vehicle: M4

Wed Aug 10 21:16:14 PDT 2022
Added Vehicle: M3

- Example 2:

Wed Aug 10 21:22:49 PDT 2022
User created their preference

Wed Aug 10 21:23:19 PDT 2022
Added Vehicle: IS350

Wed Aug 10 21:23:24 PDT 2022
Added Vehicle: X3

Wed Aug 10 21:23:30 PDT 2022
Added Vehicle: M3

Wed Aug 10 21:23:33 PDT 2022
Added Vehicle: M4 


# Phase 4: Task 3
- After working through the UML diagram, looking back and going over my entire 
project again, I found a plethora of areas that I can improve upon. In general,
I believe that a few classes in my project is lacking of cohesion, violating
the single responsibility principle, especially the classes in my ui package.
From my point of view, if I had more time to work on the project, this is
definitely an area that I need focus on in order to enhance the readability,
efficiency and maintainability. Currently, I believe that my program has a relatively
poor cohesion, which results in increased difficulty to understand and read 
the code and reduced re-usability. Furthermore, what I believe can be refactored is
that I noticed there aren't a lot of interfaces and abstract classes in my project.
Although the more interfaces a project contain do not necessarily make it better,
in my project, having a few interfaces in my ui package is certainly advantageous,
which enforces a tight contract between my classes. For instance, gaining this
insight from the AlarmSystem program, I can create an interface for my
"PreferenceInformationArea" class and my "VehicleInformationArea" class, as well as 
creating an interface for my "PrintChoiceSet" class and my "PrintPreference" class.
In addition, one minor thing that I should refactor is that I should make my
"GuiJsonWriter" class extend the "JsonWriter" class. Another approach I would take
to refactor the structure of these classes is that I could have created two abstract
classes, one for "GuiJsonWriter" and "JsonWriter", and one for "GuiJsonReader" and
"GuiJsonReader", which avoids code duplication, enhances readability as well as
re-usability. Last but not least, from my point of view, applying object-oriented design 
patterns is a great approach to refactor my project, if I have more time to work on the 
project, I would definitely dig into the different patterns and select a suitable one among 
those. Currently, I believe that applying an Observer pattern will effectively enhance
the code structure of my program, as well as reducing coupling.