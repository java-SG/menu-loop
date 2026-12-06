package App.Utility.Dynamics;

import App.Utility.Interfaces.Options;

import java.util.ArrayList;

public class BasicOptions extends ArrayList<String> implements Options {}

/*
This variant on options is meant to be used to first collect a list of object names as strings,
then printing them stay uniform, while the underlying logic can remain on the unique type of objects
*/
