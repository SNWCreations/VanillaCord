# VanillaCord
[![Build Status](https://dev.me1312.net/jenkins/job/VanillaCord/badge/icon)](https://dev.me1312.net/jenkins/job/VanillaCord/)
[![Release Verison](https://img.shields.io/github/release/ME1312/VanillaCord/all.svg)](https://github.com/ME1312/VanillaCord/releases)<br>

VanillaCord downloads and patches a vanilla Minecraft server, so proxies can connect to it with your choice of
[BungeeCord](https://www.spigotmc.org/wiki/bungeecord-ip-forwarding/),
[BungeeGuard](https://www.spigotmc.org/resources/bungeeguard.79601/), or
[Velocity](https://docs.papermc.io/velocity/security#velocity-modern-forwarding) IP forwarding enabled.
```
java -jar VanillaCord.jar <versions...>
```

## Supported version

Minecraft versions in range where original project starts to support until Minecraft 26.4.1 (inclusive) are supported.

## Building from source

Use Gradle 9 and JDK 17 or later.

```sh
git submodule update --init --recursive
gradle build
```

The executable JAR is written to `artifacts/VanillaCord.jar`.

## Downloads

See GitHub Releases.

The download site below is no longer available at the moment of fork creation, just kept for minimal change.

*For Minecraft* 1.7, 1.8, 1.9, 1.10, 1.11, 1.12, 1.13, 1.14, 1.15, 1.16, 1.17, 1.18, 1.19, 1.20, 1.21, snapshots, and pre-releases

<a href="https://dev.me1312.net/jenkins/job/VanillaCord">
<pre>https://dev.me1312.net/jenkins/job/VanillaCord</pre>
</a>
