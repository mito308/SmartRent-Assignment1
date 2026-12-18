# SmartRent

Assignment 1 · Project 20 · Vehicle Rental Service

A Java console application that compares two vehicles by daily price and demonstrates a rental. Prices are in whole Kazakhstani tenge (KZT).

## Run in IntelliJ IDEA

1. Open the SmartRent directory and select a JDK as the project SDK.
2. If needed, right-click src and choose Mark Directory as → Sources Root.
3. Open src/Main.java and run Main.main().

## Run from the project directory with a JDK

~~~sh
javac -d out src/Main.java src/Vehicle.java src/Client.java src/RentalService.java
java -cp out Main
~~~

## Classes

- Vehicle stores the model, daily price and availability.
- Client stores the customer's name and ID.
- RentalService checks availability and rental duration, calculates the total and marks the vehicle as rented.
- Main creates the objects, prints their details, compares prices and attempts two bookings of the same vehicle.

## Sample output

~~~text
Rental service: SmartRent
Client #1 | Meirzhan
Toyota Camry | 15000 KZT/day | Available: true
Hyundai Elantra | 12000 KZT/day | Available: true
Hyundai Elantra is cheaper.
Meirzhan rented Hyundai Elantra for 3 days. Total: 36000 KZT
Hyundai Elantra | 12000 KZT/day | Available: false
Hyundai Elantra is already rented.
~~~
