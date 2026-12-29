# BLADE AND SORCERY MOD MANAGER
This is a fully open source, Mod Manager for Blade and Sorcery made completely using Java + Kotlin for both Windows and Linux. The application should make your life significantly easier with it's profile system, mod disabling, and backup system. Any version of Blade and Sorcery that uses the modern mod management system this will work with. This will NOT work on Nomad since it's a PC Executable and not a mod.

### Warning: 

This is NOT a mod, do not put this in your mods folder, absolutely nothing will happen. This is an executable application for Windows and Linux and has been tested on both.

## SOURCE CODE
If you wish you compile from the source code or modify it or read it, you can. It's on the repo you're on right now!

## LINKS
https://www.nexusmods.com/bladeandsorcery/mods/15549
https://mod.io/g/blade-and-sorcery/m/blade-and-sorcery-mod-manager


## FEATURES
- Easy to use GUI
- Profile System
- Basic backups
- Mod disabling and enabling (via .basdisabled file extension on the folder & manifest.json)
- Fully Open Source
- Available for modification under the GPL 3.0 license

## QUICK START GUIDE
Once you start the program, in the text field at the top, you'll want to input your mods folder path

After doing that, click on File and then select Save Mod Directory. Then press the Load Profile button to load your mods folder.

To toggle a mod on or off, click the check box next to the mod and then press Apply.

To create a backup of your current Profile, click on the Backups menu and then press create backup, if you ever need to load the backup, click Load Backup in the backup menu

To create a new profile, type in the profile name in the Profile Name text field and then click the Create Profile button

To delete a profile, there is not a way to delete it through the GUI but you can go to your home folder, BASModManager, go into the profile folder and delete "profile_<the profile you want to delete>"

## AI DISCLAIMER
The use of AI (artificial intelligence) in this project is very little, I used it occasionally to help me figure out why some bugs were happening and some general quirks of Java and Kotlin's file writing. The github actions build script was also written with ai since I don't got time for writing it.
