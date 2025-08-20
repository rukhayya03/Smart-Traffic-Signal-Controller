Smart Traffic Signal Controller (Java + DSA)
Project Overview

This is a Java mini project that simulates a traffic signal at an intersection.
Emergency vehicles (Ambulance, FireTruck, Police) get priority.
Normal vehicles (Car, Bus, Bike) are processed in order of arrival.
Green light duration changes depending on the number of vehicles.

Features

->Works with Car, Bus, Bike, Ambulance, FireTruck, Police

->Priority for emergency vehicles

->FIFO for normal vehicles

->Dynamic green light timing

->Interactive console input


How to Run

->Save the code as SmartTrafficSignal.java.

->Compile in terminal:

->javac SmartTrafficSignal.java


Run the program:

java SmartTrafficSignal


SAMPLE RUN:

Welcome to Smart Traffic Signal Simulator!
Directions: North, South, East, West
Vehicles: Car, Bus, Bike, Ambulance, FireTruck, Police
Emergency vehicles (Ambulance, FireTruck, Police) get priority!

Enter vehicle type (or 'stop' to finish): Car
Enter vehicle direction: North
Added Car from North

Enter vehicle type (or 'stop' to finish): Bus
Enter vehicle direction: North
Added Bus from North

Enter vehicle type (or 'stop' to finish): Ambulance
Enter vehicle direction: North
Added Ambulance from North [Emergency]

Enter vehicle type (or 'stop' to finish): Bike
Enter vehicle direction: East
Added Bike from East

Enter vehicle type (or 'stop' to finish): Bus
Enter vehicle direction: East
Added Bus from East

Enter vehicle type (or 'stop' to finish): Bus
Enter vehicle direction: East
Added Bus from East

Enter vehicle type (or 'stop' to finish): Police
Enter vehicle direction: South
Added Police from South [Emergency]

Enter vehicle type (or 'stop' to finish): Car
Enter vehicle direction: West
Added Car from West

Enter vehicle type (or 'stop' to finish): Car
Enter vehicle direction: West
Added Car from West

Enter vehicle type (or 'stop' to finish): stop

Processing Traffic:
Green Light for North | Vehicle: Ambulance [Emergency] | Time: 2 sec
Green Light for South | Vehicle: Police [Emergency] | Time: 2 sec
Green Light for North | Vehicle: Car | Time: 4 sec
Green Light for North | Vehicle: Bus | Time: 6 sec
Green Light for East | Vehicle: Bike | Time: 2 sec
Green Light for East | Vehicle: Bus | Time: 4 sec
Green Light for East | Vehicle: Bus | Time: 6 sec
Green Light for West | Vehicle: Car | Time: 2 sec
Green Light for West | Vehicle: Car | Time: 4 sec
All traffic processed.
