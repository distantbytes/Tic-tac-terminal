> ### This is a mirror repository, read-only.
> 
> **To contribute**, please visit the [upstream repo](https://codeberg.org/distantbytes/Tic-tac-terminal/) on _Codeberg_.

<div align="center">

 
[![upstream](https://img.shields.io/badge/upstream-Codeberg-2185D0?style=flat-square&logo=codeberg&logoColor=white)](https://codeberg.org/distantbytes/Tic-tac-terminal)
![Kotlin](https://img.shields.io/badge/kotlin-%237F52FF.svg?style=flat-square&logo=kotlin&logoColor=white)
[![MIT licensed](https://img.shields.io/badge/license-MIT-blue.svg?style=flat-square)](https://codeberg.org/distantbytes/Tic-tac-terminal/src/branch/main/LICENSE)

</div>

# Tic-Tac-Terminal

Terminal-based MNK games with a GOFAI opponent, written in *Kotlin* and runs on *JVM*.

### How it works

The bot's strategy is surprisingly straightforward: Scan every square along each line in all directions, then analyze the patterns and play at the spot with the highest weight.

This approach cleverly avoid dealing with fancy math, in a slick way. It also leaves the player a chance to win, which I consider a feature

![](docs/005.png)
___
### How to play
Download the jar from [releases](https://codeberg.org/distantbytes/Tic-tac-terminal/releases), then run:

```shell
java -jar Tic-tac-terminal-<version>.jar
```

Pass argument `1` `2` or `3` to select the board.

(Replace `<version>` with actual version number)

![](docs/006.png)

If you would like to build it yourself:

```shell
git clone https://codeberg.org/distantbytes/Tic-tac-terminal.git
cd Tic-tac-terminal
make run
```
___
### Requirements
- _JDK 11_
___
### Issues
If you encounter any problems, please go to [issues page](https://codeberg.org/distantbytes/Tic-tac-terminal/issues) 
