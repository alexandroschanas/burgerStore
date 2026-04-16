# Drinks and burgers are items

### Drink and burger is-a item. They have a composition relationship.

### The current refactoring process should target the responsibilities and relationship between the files and the correct architecture

So drink is an item , and burger is an item

# About item

What states and behaviors does item need?
- states → name , type , size price
- behaviors → calculateCost() , addToppings(), print() 


What are the responsibilities of this class ?
- Hold the above states and behaviors
- Execute the behaviors

# About drink

### What states and behaviors does drink needs?
- About state → type , size, price , and changing price per size

# About burger

### What states and behaviors does burger need?
- States → burger type , base price , max 3 extra topping
- constructor(burger type, price)
- Extra topping to be counted based on their type

### Deluxe burger bonus
- Has a set price , additional toppings
- The deluxe burger has additional toppings
- Topics are free on this burger






