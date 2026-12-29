package dev.yesyfhhf.basmodmanager.Data;

import dev.yesyfhhf.basmodmanager.Services.ProfileManager;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import dev.yesyfhhf.basmodmanager.Services.ProfileManager.*;

import static dev.yesyfhhf.basmodmanager.BASModManager.*;

public class ProfileWriter {
    private ArrayList<String> profileNames = new ArrayList<>();
    private ArrayList<String> profilePaths = new ArrayList<>();

    public void writeCurrentProfile() throws IOException {
        ProfileManager profileManager = new ProfileManager();
        try (FileWriter writer = new FileWriter(fProfileDataFile)) {
            writer.write(profileName);
        }
        try (FileWriter writer = new FileWriter(fProfilePathFile)) {
            writer.write(String.valueOf(profileManager.getProfileDir()));
        }
    }
}
