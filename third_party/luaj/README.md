# Patched LuaJ (io.github.taoguan:luaj 1.0.3 + wf1)

`luaj-1.0.3-wf1.jar` = Maven `io.github.taoguan:luaj:1.0.3` with one class replaced
(`io/github/taoguan/luaj/compiler/codegen/StatProcessor.class`), built from the upstream
1.0.3 sources plus `StatProcessor-settabup-loadk.patch`.

Bug: an assignment to a global whose name is constant #256 or later in its function
(`x = 1`, `function f() end`) reserved a key register but never loaded the name into it,
so SETTABUP stored the value under whatever that register held (e.g. the `print`
function). Reads were unaffected. Any face script with a large table near the top
(translations etc.) lost every global defined after it — e.g. JB HUD PRO 7.3:
`@wm_script:579 attempt to call nil` and a blank preview.

Rebuild:
    curl -LO https://repo1.maven.org/maven2/io/github/taoguan/luaj/1.0.3/luaj-1.0.3.jar
    curl -LO https://repo1.maven.org/maven2/io/github/taoguan/luaj/1.0.3/luaj-1.0.3-sources.jar
    unzip -q luaj-1.0.3-sources.jar -d src && patch -d src -p1 < StatProcessor-settabup-loadk.patch
    javac --release 8 -cp luaj-1.0.3.jar -d classes src/io/github/taoguan/luaj/compiler/codegen/StatProcessor.java
    cp luaj-1.0.3.jar luaj-1.0.3-wf1.jar
    (cd classes && jar uf ../luaj-1.0.3-wf1.jar io/github/taoguan/luaj/compiler/codegen/StatProcessor.class)
