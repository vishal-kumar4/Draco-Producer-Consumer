# Draco -- Producer--Consumer Service

## Introduction

Thought of creating a producer--consumer service, created it and named
it **Draco**.

## The Next Problem

But producers should have something to store, and consumers need a place
to check from --- so I introduced a **database**.\
(Think of it like giving both of them a common fridge so they stop
blaming each other.)

## The Next Problem

Then I wondered:
**"How will a consumer know that their wish-listed product is now
available?"**

Obviously, they're not going to refresh the fridge every 2 seconds.\
So I introduced **Kafka**, the guy who shouts updates in real time.

## The Next Problem

**Problem:** Repeated DB hits slowed everything down.

Every time someone asked for a product, it was like opening the fridge
door again and again.\
Not efficient.\
Not fun.

## Solution: Redis

**Tool:** Redis

So Redis became the **"post-it note" on the fridge** ---\
if someone already checked the product recently, we keep a quick copy in
Redis.\
Fast, simple, and saves a lot of unnecessary DB jogging.
