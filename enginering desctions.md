1- rather than building one class (Actor) and make (User-Admin) inherate from it ,
i'll use diffrent thing. i'll create one class (Actor) and i'll add attribute(Role) and
create Enum (Roles --> USER, ADMIN) and this is better for avoiding inheratince
2- i'll use (State Desgin Pattern) to handle machine states
3- i supposed all products in the rack are the same and user pulls from the front
and admin inserts into back so i'll tread every rack as queue (FIFO)
