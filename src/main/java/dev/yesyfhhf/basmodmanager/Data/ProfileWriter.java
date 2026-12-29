package dev.yesyfhhf.basmodmanager.Data;

import dev.yesyfhhf.basmodmanager.Services.ProfileManager;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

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

    public void writeProfiles(String profileNm, String profilePath) throws IOException {
        profileNames.add(String.join(",", profileNm));
        profilePaths.add(String.join(",", profilePath));

        Files.write(fProfileNamesListFile.toPath(), profileNames);
        Files.write(fProfileDirsListFile.toPath(), profilePaths);
    }
}
