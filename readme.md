# Projet TAC 2023 : Cocktail Recipe App

## Overview
The project is an Android application designed to retrieve data from a web-based API and store a subset of that data locally using Room, a local database solution. Built with Kotlin and Jetpack Compose, the application offers users the ability to browse information fetched from the API in both list and grid views, while allowing various actions such as deletion, sharing, favoriting, and more for each displayed item.

## Table of Contents
- [Projet TAC 2023 : Cocktail Recipe App](#projet-tac-2023--cocktail-recipe-app)
  - [Overview](#overview)
  - [Table of Contents](#table-of-contents)
  - [Autors](#autors)
  - [Architecture](#architecture)
  - [Technologies/Frameworks Used](#technologiesframeworks-used)
  - [Features](#features)
  - [Application specifications](#application-specifications)
  - [API Integration](#api-integration)
  - [Local Data Storage](#local-data-storage)
  - [Code Structure](#code-structure)
  - [Usage Instructions](#usage-instructions)
  - [Future Enhancements](#future-enhancements)
  - [Contributing Guidelines](#contributing-guidelines)
  - [License](#license)
  - [Acknowledgments](#acknowledgments)
- [About the project](#about-the-project)
  - [Shematics](#shematics)
  - [Mockup](#mockup)
  - [Project history](#project-history)

## Autors
- [Jules Barreaux](https://gitlab-etu.fil.univ-lille.fr/jules.barreaux.etu)
- [Samuel Carpentier](https://gitlab-etu.fil.univ-lille.fr/samuel.carpentier.etu)

## Architecture
Explanation of the architectural design pattern used (e.g., MVVM) and the interaction between different layers.

## Technologies/Frameworks Used
- Kotlin
- Jetpack Compose
- Room

## Features
- Highlight cocktail recipes.
- Search for recipes using filters and categories.
- Option to display search results in two modes: Grid or List.
- Ability to create and manage a user account.
- Save recipes to the user account's favorites list.

## Application specifications
Components :
- List view
- Grid view
- Highlight view
- Search bar + Filters
- Navigation bar
- Detailed recepe View (Photo, Describe Tile, Ingredients, Instructions)
- Sign in / Log in screen (Room)
- Account managements

Screens :
- Home (Search, Highlight view)
- Search (Search, List/Grid view)
- Favorites (Access to 'Log in' OR IF LOGGED IN Search favorites, List/Grid view + Access to account management)
- Log in
- Sign in
- Account management

## API Integration
Details about the integration of the chosen API, including endpoints used, request examples, and response formats.

## Local Data Storage
Explanation of the Room database structure, data stored locally (e.g., cached data, favorites), and how it is managed.

## Code Structure
Overview of the project directory structure and key components (activities, fragments, view models, entities, repositories).

## Usage Instructions
Instructions for setting up the project locally, running the application on emulators or physical devices.

## Future Enhancements
List of potential improvements or additional features that could be implemented in the future.

## Contributing Guidelines
Guidelines for contributors, including how to contribute, raise issues, or submit pull requests.

## License
Specify the project's license and usage terms.

## Acknowledgments
Acknowledgments to third-party libraries, resources, or contributors that have contributed to the project.  
Teacher : [Cédric Dumoulin](https://gitlab-etu.fil.univ-lille.fr/dumoulin)

# About the project
Section to talk about the progress of the projet

## Shematics
Here is our first shematics witch representing a selection of our first brainstormed ideas
![First page of schematics](/ForReadMe/scheme0.png)
![Second page of schematics](/ForReadMe/scheme1.png)

## Mockup
Here is a first Figma prototype of search screen in grid mode  
![Gif of prototype of search screen](/ForReadMe/Prototype.gif)  
Here is the second Figma prototype of Home page and search modified in grid mode  
![Gif of 2nd prototype](/ForReadMe/Prototype2.gif)  
Here is the second Figma prototype of Home page and search modified in grid mode  
![Gif of 3rd prototype](/ForReadMe/Prototype3.gif)

## Project history
Week 22/11:
- Brainstorm together to regroup ideas
- Do a selection of ideas
- Make freehand schematics for screens

Week 6/12 :
- API Connexion
- SearchBar Composable (Almost finished)

*Forgot to update, please see commits name*