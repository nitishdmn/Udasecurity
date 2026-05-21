module com.udacity.catpoint.security {
    // Required libraries for the project
    requires com.udacity.catpoint.image;
    requires java.desktop;
    requires java.prefs;
    requires com.google.gson;
    requires com.google.common;
    requires miglayout.swing;

    // Export packages so the GUI and other modules can use them
    exports com.udacity.catpoint.service;
    exports com.udacity.catpoint.data;
    exports com.udacity.catpoint.application;

    // Open the data package specifically to GSON for reflection
    opens com.udacity.catpoint.data to com.google.gson;
}