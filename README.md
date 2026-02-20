# Java Stream API gti 

Projekt zawiera zestaw rozwiązań zadań programistycznych demonstrujących praktyczne zastosowanie **Stream API** w Javie. Zadania obejmują szeroki zakres operacji: od prostego filtrowania, po zaawansowane grupowanie i transformację struktur danych.

## Zawartość Projektu

### [Zadanie 1] Filtrowanie liczb parzystych
- **Opis**: Filtrowanie i sortowanie listy liczb całkowitych.
- **Kluczowe operacje**: `filter()`, `sorted()`.

### [Zadanie 2] Przetwarzanie listy produktów
- **Opis**: Selekcja produktów z kategorii "Elektronika" powyżej określonej ceny oraz ich sortowanie malejące.
- **Kluczowe operacje**: `filter()`, `sorted(Comparator.reversed())`, `map()`.

### [Zadanie 3] Analiza danych pracowników
- **Opis**: Grupowanie pracowników według działów, obliczanie średniej pensji oraz filtrowanie wyników na podstawie kryteriów finansowych.
- **Kluczowe operacje**: `collect(groupingBy)`, `averagingDouble()`, `entrySet().stream()`.

### [Zadanie 4] Analiza zamówień e-commerce
- **Opis**: Złożona analiza zrealizowanych zamówień. Wyciąganie produktów, liczenie ich wystąpień w kategoriach i wyłanianie "Top 3" najpopularniejszych przedmiotów.
- **Kluczowe operacje**: `flatMap()`, `Collectors.groupingBy()`, `collectingAndThen()`, `limit()`.

## Wymagania Techniczne
- **Java**: 25 (OpenJDK)
- **Build Tool**: Maven
- **IDE**: IntelliJ IDEA