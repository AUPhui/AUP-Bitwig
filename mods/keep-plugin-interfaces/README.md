# Window: Keep Plug-in Interfaces Visible When Inactive (macOS)

Bitwig 6.1.7 / macOS 专属的 BML mod 源码。

打开开关后，Bitwig 失去前台焦点（点浏览器、点桌面）时，插件窗口不再被收起；关闭开关则完全恢复原生行为。切换设备、关闭窗口、点击 Bitwig 内部其它位置仍然照原生隐藏。

> 已知限制：Bitwig 的插件窗口是引擎/插件宿主进程里的原生浮动面板（`NSPanel`），mod 只能阻止它被隐藏，无法降低它的窗口层级。所以 Bitwig 非激活期间它会浮在其他 app 之上。

## 原理

Bitwig 失焦时的调用链（实测）：

```
gEH.uzt()            // app 即将失活
  → gEH.BEX()        // 应用级"收起所有窗口"步骤
    → bMt.SQL()      // 文档接口："Temporarily hiding all device windows"
      → BsG.beI() → 每个设备 R1c.waK() → XAJ.eXf() → 通知引擎
```

mod 用 `REPLACE_CALL` 精确替换 `gEH.BEX()` 里的**那一次** `bMt.SQL()` 调用：

- 开关开：跳过调用，窗口保留；
- 开关关：在 hook 里原样调用 `document.SQL()`，行为与原生完全一致。

因此它只影响"失焦"这一条路径，不影响其它任何隐藏逻辑。

## 文件

| 路径 | 作用 |
|---|---|
| `src/com/aup/kpw/Hooks.java` | 唯一的 hook：替换 `gEH.BEX()` 中的 `bMt.SQL()` 调用 |
| `src/com/aup/kpw/State.java` | 设置读写（`keep_on_deactivate`，默认 `false`） |
| `src/com/aup/kpw/SettingsProvider.java` | 通过 Framework: Settings 在 Settings → Mods 增加勾选框 |
| `preferences.properties` | Framework: Settings 的注册描述符 |
| `mod.json` | 清单：hook 目标、设置注册、依赖 `preferences-composition-framework` |
| `build.sh` | 一条命令完成编译与打包 |

## 构建

需要 JDK 21+，以及一份 Patchbay（BML）安装目录（自带 mod kit 和 Framework: Settings）：

```sh
BML="$HOME/Downloads/BML-0.36.0-dev.16-macos" sh build.sh
```

产物在 `build/keep-plugin-interfaces/`，把它整个复制进 `<BML>/mods/`（Bitwig 需关闭），再从 Patchbay 勾选并 Load。

`mod.json` 是手写的清单（mod kit 的 `finish` 会校验其中的每个 hook；构建产物 `build/hooks.json` 是它校验后的结果，可与 `mod.json` 里的 `hooks` 对照）。

## 卸载

在 Patchbay 里取消勾选，或删除 `<BML>/mods/keep-plugin-interfaces/`。设置文件在 `~/Library/Application Support/BML/mods/keep-plugin-interfaces/`，可一并删除。
