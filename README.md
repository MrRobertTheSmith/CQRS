# Command Query Responsibility separation demo


## Summary
There are lots of ways to structure an enterprise java application. The most common tend to be splitting packages
- horizontal layering
- by feature

[CQRS](https://martinfowler.com/bliki/CQRS.html) is an alternative which splits packages by read and write.

The underpinning assumption is that the shape of the response objects is fundamentally different from the create and
update objects... i.e., that this isn't a simple CRUD app.

This demo aims to simulate a real world example of this with a demo bike shop dashboard; the user can record sales in
the dashboard and view a summary of top-selling bikes and sales revenue. This deliberately creates a read model that 
is derived from the write model. 

Of course, you would almost certainly want to be able to retrieve the raw events too.

## Disclaimer

This is obviously not a production app. AuthN / AuthZ is deliberately omitted because it is not the point of the demo,
equally other key features are missing.

## Exploring the project:

The controller package contains simple SpringBoot static pages for CRUD operations

The command package contains models for POSTing new data, the BikeSaleAggregator which stores the raw event and emits an 
event, and some persistence types

The query package contains JPA interfaces (spring repos) for several aggregated database tables. It also contains
BikeSaleReader which thinly reads those views 

The two 'sides' are linked by the projector package which listens for the events sent by the aggregator and updates the 
readable tables 