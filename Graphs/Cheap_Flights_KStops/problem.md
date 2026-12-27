# Cheapest Flight Within K Stops

## Problem:

Given flights between cities with prices, find the cheapest price from source to destination using at most K stops.


` n = 4 `

` flights = {
    
    { 0, 1, 100},
    {1, 2, 50},
    {2, 3, 100},
    {0, 2, 200},
    {1, 3, 300}
} `

`src = 0`

`dst = 3`

`k = 1 `


You are given:
- n cities, numbered from 0 to n-1.
- flights[i] = [from, to, price] represents a flight and its ticket price.
- src = starting city.
- dst = destination city.
- k = maximum number of stops allowed.


**Approach:** Bellman-Ford

Why Bellman-Ford?

Because we need to limit the number of edges used.

- K stops means at most K + 1 flights.

- Run relaxation K + 1 times.

- Use a copy of the previous distances in every iteration to prevent using more than one flight in a single iteration.