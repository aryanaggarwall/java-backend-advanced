# java-backend-advanced
Advanced Java concepts implemented with backend engineering context.
Not textbook examples — every concept tied to a real backend problem.

## Why This Repo Exists
Spring Boot abstracts Java internals. This repo ensures I understand 
what's underneath — at the level backend interviews actually probe.

## Modules

### Core Java
- **LRU Cache** — HashMap + Doubly Linked List, O(1) get/put
  (similar eviction strategy used in systems like Redis)
- **Frequency Counter** — tracks request frequency per time window
  (basis of rate limiting logic)
- **Streams** — data transformation pipelines for filtering 
  and aggregating collections

### Concurrency
- **Producer-Consumer** — BlockingQueue, multi-threaded, 
  handles synchronization and thread coordination
- **Custom Thread Pool** — task queue + worker threads 
  (similar to ExecutorService model)
- **Token Bucket Rate Limiter** — thread-safe, controls 
  request rate (pattern used in API throttling systems)

### Design Patterns
- **Strategy** — payment method abstraction, 
  runtime behavior switching (Razorpay-style gateway)
- **Observer** — decoupled publisher-subscriber 
  event notification
- **Factory** — centralized object creation, 
  DB connection abstraction

## Tech
- Java 17
- Pure Java — no frameworks (intentional, 
  this is a fundamentals depth exercise)

## Main Projects
- Real-Time Event Ticketing Platform ← link after build
- Digital Wallet & Payment Service ← link after build
- Distributed Order Processing ← link after build

