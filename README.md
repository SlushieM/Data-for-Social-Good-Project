# Data-for-Social-Good-Project# Unit 2 - Data for Social Good Project

## Introduction

Software engineers develop programs to work with data and provide information to a user. Each user has different needs based on the information they are looking for from data. Your goal is to create a data analysis program for your user that stores and analyzes data to provide the information they need.

## Requirements

Use your knowledge of object-oriented programming, one-dimensional (1D) arrays, and algorithms to create your data analysis program:
- **Write a class** – Write a class to represent your user or business and store and analyze their data with no-argument and parameterized constructors.
- **Create at least two 1D arrays** – Create at least two 1D arrays to store the data that your user needs information about.
- **Write a method** – Write a method that finds or manipulates the elements in a 1D array to provide the information your user needs.
- **Implement a toString() method** – Write a toString() method that returns general information about the data (for example, number of values in the dataset).
- **Document your code** – Use comments to explain the purpose of the methods and code segments and note any preconditions and postconditions.

## User Story 

As a basketball fan, I want to know what teams are goiung to be most likely to go to championships this year and which teams have the best record. 

## Dataset 

Include a hyperlink to the source of your dataset used for this project. Additionally, provide a short description of each column used from the dataset, and the data type. 

Example: 

Dataset: https://www.kaggle.com/datasets/sansuthi/global-co2-emissions 
- **Teams** (String) - name of the team 
- **wins** (double) - number wins a team has  
- **Loss** (double) - number of losses a team took
- **championships** (double)  - number of championships a team attended

## UML Diagram 

![UML Diagram for my project](3UMLDiagram.png) 

## Description 

Write a description of your project here. In your description, include as many vocab words from our class to explain your User Story, the chosen dataset and how your project addressed that users goals. If your project used the Scanner class for user input, explain how the user will interact with your project.

My project analyzes NBA team statistics to help basketball fans find out which teams have the strongest performance and which are going to be most likely to go to finals this year. My user story is: "As a basketball fan, I want to know what teams are mots likely to go to championships this yar and which teams have the best record." The dataset my group found lists NBA teams names, their total wins and losses from last year, and how many championships they've attended. 
I used multiple 1D array to store the information form the dataset and created a custom Team class array to organize each team's information in one usin ginstance variables and a parameterized constructor. The UserStory class creates an array of Team objectrs and uses many methods to analyze and make computations with the data. The findChampionship() method iterates throught he championships array and finds the index/team with the highest value and number of championships. the bestREcord() method calculates each team's win ratio by dividing the double wins by the sum of the doulbes wins and loss to determine which team has the best winRatio and winning record. Throughout all my methods, I used iteration and conditional statements to compare values throughou the arrays. The program prints the results rusing method calls in the DataRunner class which allows users to find the see the information calculated by the methods in the UserStory class. The program uses data abstraciotn by separating the organization of individual team stats intot he Team class and the analysis of the dataset into the UserStory class. String values are returned and printed to the console, displaying the results of the calculations of the data analyssi. Users are able to use the resuls to compare teams based on their win ratios and by seeing how many championships they've gone to before, they can tell which teams are more likely to go to championships again this year. 
