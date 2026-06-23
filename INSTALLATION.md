# Installation Guide - Render Distance Bypass

## Step 1: Prerequisites

Before you start, make sure you have:

✅ **Minecraft 1.20.1** (Java Edition)  
✅ **Fabric Loader** (0.14.22+)  
✅ **Fabric API** mod  
✅ **Java 17+** installed  
✅ **Git** (optional, for cloning)  

## Step 2: Build the JAR

### Method A: Using Git (Recommended)

```bash
# Clone the repository
git clone https://github.com/Ravedw/Hi.git
cd Hi

# Build the JAR
./gradlew build
```

### Method B: Manual Download

1. Go to: https://github.com/Ravedw/Hi
2. Click "Code" → "Download ZIP"
3. Extract the ZIP
4. Open terminal in extracted folder
5. Run: `./gradlew build`

## Step 3: Locate the JAR File

After building, find your JAR here:

```
Your-Project-Folder/
├── build/
│   └── libs/
│       └── render-distance-bypass-1.0.0.jar  ← THIS ONE
```

## Step 4: Install to Minecraft

### Find Your Mods Folder

**Windows:**
```
C:\Users\YourUsername\AppData\Roaming\.minecraft\mods\
```

**Mac:**
```
~/Library/Application Support/minecraft/mods/
```

**Linux:**
```
~/.minecraft/mods/
```

### Copy JAR File

1. Navigate to your `.minecraft/mods/` folder
2. Paste `render-distance-bypass-1.0.0.jar` there
3. Verify Fabric API JAR is also present

## Step 5: Launch Minecraft

1. Open Minecraft Launcher
2. Make sure Fabric Loader is selected as the profile
3. Click "Play"
4. Wait for mods to load

## Step 6: Verify Installation

1. Once in-game, press `F3` (Debug Screen)
2. Look for "Loaded" mods count
3. You should see "render-distance-bypass" listed
4. Your render distance should be 32 chunks

## Troubleshooting

### Issue: JAR Won't Build

**Error**: `gradle command not found` or `./gradlew not executable`

**Solution**:
```bash
# Make gradlew executable (Mac/Linux)
chmod +x gradlew

# Then try again
./gradlew build
```

### Issue: Java Version Error

**Error**: `FAILURE: Build failed with an exception. Could not determine java version`

**Solution**:
```bash
# Check Java version
java -version

# Should be Java 17 or higher
# If not, install Java 17 from oracle.com
```

### Issue: Module Not Showing

**Problem**: F3 screen doesn't show the mod loaded

**Solutions**:
1. Verify JAR is in correct `.minecraft/mods/` folder
2. Delete `.minecraft/mods/cache/` folder
3. Restart Minecraft launcher
4. Try `./gradlew clean build` (rebuild)

### Issue: Fabric Not Working

**Problem**: Fabric Loader won't start

**Solutions**:
1. Reinstall Fabric Loader from https://fabricmc.net
2. Download Fabric API mod: https://modrinth.com/mod/fabric-api
3. Place Fabric API JAR in `.minecraft/mods/`
4. Restart launcher

### Issue: Still Limited to 15 Chunks

**Problem**: Render distance not changing to 32

**Solutions**:
1. Check if mod loaded in F3 screen
2. Make sure Fabric API is installed
3. Verify Minecraft version is 1.20.1
4. Check server isn't blocking bypass (some might have anti-cheat)
5. Increase `simulation distance` in game settings

## Performance Tips

### If Experiencing Lag

1. **Lower video settings**:
   - Graphics: Fast
   - Render distance: 24 (still better than 15)
   - Smooth Lighting: Off

2. **Allocate more RAM**:
   - Launcher → Options → Set RAM to 4GB+

3. **Close other programs**:
   - More RAM available for Minecraft

### For Best Performance

- Allocate 6GB+ RAM
- Use Discrete GPU (if available)
- Enable V-Sync
- Update video drivers
- Keep Minecraft updated

## Verification Checklist

- [ ] Fabric Loader installed (1.20.1 profile)
- [ ] Fabric API mod in `.minecraft/mods/`
- [ ] `render-distance-bypass-1.0.0.jar` in `.minecraft/mods/`
- [ ] Minecraft launched with Fabric profile
- [ ] F3 screen shows mod loaded
- [ ] Render distance shows 32 chunks
- [ ] Can see terrain clearly 32 chunks away

## Uninstalling

If you want to remove the mod:

1. Delete `render-distance-bypass-1.0.0.jar` from `.minecraft/mods/`
2. Restart Minecraft
3. Render distance will revert to server default (15 chunks on Donut SMP)

## Need Help?

1. Check GitHub Issues: https://github.com/Ravedw/Hi/issues
2. Verify Java version: `java -version` (need 17+)
3. Rebuild: `./gradlew clean build`
4. Test on clean Minecraft installation

---

**Still stuck?** Open a GitHub issue with:
- Your Java version
- Your Minecraft version
- Error messages from launcher
- Fabric version you're using
