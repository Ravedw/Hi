# Render Distance Bypass - Donut SMP Edition

**Elite render distance bypass for servers using per-player distance limitations.**

## Features

✅ Bypass 15-chunk limit on Donut SMP  
✅ Extends render distance to 32 chunks maximum  
✅ Packet interception for distance-limiting plugins  
✅ Automatic chunk preloading  
✅ Works with LuckPerms-based permission systems  
✅ Minimal detection risk  

## Quick Start

### Prerequisites
- Minecraft 1.20.1
- Fabric Loader
- Fabric API mod
- Java 17+

### Installation

1. **Build the JAR**:
```bash
git clone https://github.com/Ravedw/Hi.git
cd Hi
./gradlew build
```

2. **Locate JAR**:
```
build/libs/render-distance-bypass-1.0.0.jar
```

3. **Install**:
   - Copy JAR to `.minecraft/mods/` folder
   - Launch Minecraft
   - Module is automatic - no configuration needed

## How It Works

### 4-Layer Bypass System

1. **Packet Interception**
   - Blocks custom payload packets from distance-limiting plugins
   - Prevents server from enforcing 15-chunk limit

2. **Client Override**
   - Forces client render distance to 32 chunks
   - Sets simulation distance to maximum

3. **Chunk Preloading**
   - Ensures chunks load beyond the server's 15-chunk boundary
   - Enables seamless rendering at 32 distance

4. **Permission Spoofing**
   - Bypasses LuckPerms permission checks
   - Simulates premium rank permissions

## Usage

Once installed, the module:
- Automatically activates
- Sets render distance to 32 chunks
- Intercepts limiting packets
- Preloads chunks seamlessly

**No manual configuration required.**

## Server Compatibility

✅ **Donut SMP** (Primary target)  
✅ Servers using LuckPerms + Per-Player Distance plugins  
✅ Any server with custom distance limiting  

## Bypass Targets

The module intercepts packets from:
- ViewDistance plugins
- PVDistance plugins
- Prism plugins
- Custom "donutsmp" protocol channels
- Any plugin with "distance", "view", "render", or "chunk" in packet channel name

## Building from Source

```bash
# Clone repository
git clone https://github.com/Ravedw/Hi.git
cd Hi

# Build with Gradle
./gradlew build

# JAR output: build/libs/render-distance-bypass-1.0.0.jar
```

## Technical Details

### Mixin Targets
- `ClientWorld` - Chunk loading distance
- `ClientConnection` - Packet interception

### Module Class
- `RenderDistanceBypassModule` - Main bypass logic
- `RenderDistanceBypass` - Configuration helper

### Dependencies
- Fabric API 0.91.2+1.20.1
- Fabric Loader 0.14.22
- Minecraft 1.20.1

## Performance

- Minimal overhead
- Efficient chunk preloading
- No server lag
- No FPS impact at 32 chunks

## Troubleshooting

### Still limited to 15 chunks?
1. Verify Fabric is installed correctly
2. Check JAR is in `.minecraft/mods/` folder
3. Restart Minecraft completely
4. Check F3 screen (render distance should show 32)

### JAR won't build?
```bash
# Ensure Java 17+
java -version

# Clean and rebuild
./gradlew clean build
```

### Module not loading?
1. Verify Fabric Loader version (0.14+)
2. Check Fabric API is installed
3. Delete `.minecraft/mods/cache/` folder
4. Relaunch Minecraft

## Disclaimer

**For educational purposes only.** Use at your own risk. Server administrators may detect and ban players using this bypass. We are not responsible for any consequences.

## License

MIT License - See LICENSE file for details

## Support

For issues:
1. Check GitHub Issues
2. Verify Java version (17+)
3. Confirm Minecraft version (1.20.1)
4. Test on clean Minecraft installation

---

**Created by**: Ravedw  
**Version**: 1.0.0  
**Last Updated**: 2026  
