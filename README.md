# Pizza Ordering Concurrent System (Java)

## Overview
This project simulates a pizza ordering system using Java concurrency. It demonstrates how multiple pizza orders can be processed in parallel using ExecutorService and thread pools.

## Features
- Pizza order creation and processing
- Concurrent execution using fixed thread pool
- Handling multiple orders simultaneously
- Future-based result retrieval
- Simulated order processing using callable tasks

## Technologies Used
- Java
- ExecutorService
- Fixed Thread Pool
- Callable and Future
- Collections (ArrayList)

## How It Works
- A list of pizza orders is created
- Each order is submitted to a thread pool executor
- Each task runs concurrently using a fixed number of threads
- Results are retrieved using Future objects

## Key Concepts
- Multithreading with ExecutorService
- Thread pooling
- Callable and Future handling
- Concurrent task execution

## Output
- Each pizza order is processed concurrently
- Final status/result of each order is printed after completion

