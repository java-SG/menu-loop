A simple means to facilitate a branching-menu paradigm, using basic inheritance principles
Given is an App where Data consists of a list of players, which can be created, selected and deleted.
When selecting a player, the player can continue to adventure and continue on deeper layers of menus, all with a simple looping mechanism.

With the dynamic options branch, you can test methods if they should be active, based on whatever criteria... e.g. if there are not players -> players.isEmpty() -> method will set its method return type key to false -> menu's dynamic options will not add this method -> method goes out of scope and is not indexed, thus the method is dynamic and the selectable options share a single source of truth, so when the option doesnt show, the index is also not available to choose from, which was the original problem with a switch-case approach.
