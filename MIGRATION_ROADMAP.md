# OpenComputers Reimagined - Migration Roadmap (Minecraft 1.21.11 / NeoForge / Java 21)

## Phase 1: Foundation & Build Setup
- [x] Establish NeoForge Gradle project structure (`build.gradle`, `neoforge.mods.toml`)
- [x] Configure Java 21 toolchain and dependencies (LuaJ)
- [ ] Establish Block/Item DeferredRegister infrastructure
- [ ] Setup core API interfaces (`li.cil.oc.api`)

## Phase 2: Core Components & Network System
- [ ] Port Network graph node system (`Node`, `Connector`, `Component`)
- [ ] Port TileEntity traits to NeoForge `BlockEntity` & `BlockState`
- [ ] Port Screen and GPU rendering systems to modern BlockEntityRenderer / client pipelines
- [ ] Port Keyboard, Mouse, and Input handling

## Phase 3: Lua Computer Architecture & OS
- [ ] Integrate LuaJ / JNLua runtime on Java 21
- [ ] Port `Machine` execution loop, call budgets, and signals
- [ ] Port OpenOS and built-in filesystems/EEPROM booting
- [ ] Verify persistence and NBT serialization across saves

## Phase 4: Robots, Drones, & Peripherals
- [ ] Port Robot proxy / afterimage movement mechanics
- [ ] Port Tiered components (cards, memory, hard drives)
- [ ] Port Redstone, inventory, and fluid integrations

## Phase 5: Testing, Validation & Polish
- [ ] Unit testing for Network graph and Lua execution
- [ ] In-game validation of golden path (Computer -> Screen -> GPU -> Lua prompt)
- [ ] Performance profiling and memory optimization on Java 21
