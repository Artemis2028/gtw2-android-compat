#!/usr/bin/env python3
"""Manual fixes for jadx output that does not compile. Run after import.sh. Idempotent."""
from pathlib import Path
ROOT = Path(__file__).resolve().parents[1]
FIXES = []
def fix(path, old, new, count=1):
    FIXES.append((path, old, new, count))

# ProGuard stripped the (unused) constructor of this subclass; javac needs one.
fix('core/src/main/java/com/apollodevelopments/GNW/b/Ce.java',
    'public class Ce extends com.apollodevelopments.GNW.b.Ca {\n',
    'public class Ce extends com.apollodevelopments.GNW.b.Ca {\n    private Ce() {\n        super(null); // never instantiated in the original game\n    }\n\n')

# Vector2/Vector3.scl(float) only survives as the bridge returning the Vector interface (Cj).
V2 = 'com.badlogic.gdx.math.Ck'; V3 = 'com.badlogic.gdx.math.Cl'
fix('core/src/main/java/com/apollodevelopments/GNW/b/d/Cm.java',
    V2 + ' ckB = ck.a(ck3)', V2 + ' ckB = (' + V2 + ') ck.a(ck3)')
fix('core/src/main/java/com/apollodevelopments/GNW/b/d/Cd.java',
    V3 + ' clB = cl2.a(cc2.h)', V3 + ' clB = (' + V3 + ') cl2.a(cc2.h)')

# Vector3.limit(): jadx lost the len2 temporary.
fix('core/src/main/java/com/apollodevelopments/GNW/common/b/a/Ca.java',
    '            if (clB.b() > f) {\n                clB.b((float) java.lang.Math.sqrt(f / r2));',
    '            float r2 = clB.b();\n            if (r2 > f) {\n                clB.b((float) java.lang.Math.sqrt(f / r2));')

# jadx lost a temporary (list.get(list.size() - 1)).
fix('core/src/main/java/com/apollodevelopments/GNW/common/c/a/Cb.java',
    'com.apollodevelopments.GNW.common.c.a.a.Cb cb = this.a.c.a().get(r0.a().size() - 1);',
    'java.util.List<com.apollodevelopments.GNW.common.c.a.a.Cb> r0 = this.a.c.a();\n        com.apollodevelopments.GNW.common.c.a.a.Cb cb = r0.get(r0.size() - 1);')

# The bytecode throws IOException without declaring it; javac needs it handled.
fix('core/src/main/java/com/apollodevelopments/GNW/c/d/Ca.java',
    '            com.apollodevelopments.GNW.c.d.Cd.a = new com.apollodevelopments.GNW.c.d.Cd();\n',
    '            try {\n                com.apollodevelopments.GNW.c.d.Cd.a = new com.apollodevelopments.GNW.c.d.Cd();\n            } catch (java.io.IOException e) {\n                throw new java.io.UncheckedIOException(e);\n            }\n')

# SVG loader: checked exceptions undeclared in bytecode (callers catch Exception).
fix('core/src/main/java/com/apollodevelopments/GNW/common/c/a/Ca.java',
    'public final com.apollodevelopments.GNW.common.c.a.a.Cd a(java.lang.String str) {',
    'public final com.apollodevelopments.GNW.common.c.a.a.Cd a(java.lang.String str) throws java.lang.Exception {')

# jadx dropped the loop exit of the mesh-building loop (bytecode: if-ge i, size -> next
# outer iteration). Without it the loading screen spins forever on the GL thread.
fix('core/src/main/java/com/apollodevelopments/GNW/common/b/a/Ca.java',
    '                    i3 = i4 + 1;\n                }\n            }\n        }\n        return this.b.b();',
    '                    i3 = i4 + 1;\n                } else {\n                    break;\n                }\n            }\n        }\n        return this.b.b();')

# jadx dropped int-to-float casts: Cell.a(float) (width) became Cell.a(int) (colspan), which
# broke every game button's layout (labels not centred, frames misplaced).
fix('core/src/main/java/com/apollodevelopments/GNW/c/a/Cc.java',
    'c(this.T).a(this.O).b(this.P)',
    'c(this.T).a((float) this.O).b((float) this.P)')
fix('core/src/main/java/com/apollodevelopments/GNW/c/a/Ce.java',
    '.a(this.O).m()',
    '.a((float) this.O).m()', count=2)

# jadx emptied this switch (per-nation HUD colours: USA blue, RUSSIA orange, CHINA green).
# Since feat/more-nations the colours (original values kept) live in nations/Nations.hudColor.
fix('core/src/main/java/com/apollodevelopments/GNW/c/a/Cf.java',
    '        switch (com.apollodevelopments.GNW.c.a.Cg.a[ia.ordinal()]) {\n        }\n'
    '        return new com.badlogic.gdx.graphics.Cb(0.0f, 0.52f, 1.0f, 0.3f);\n',
    '        return com.apollodevelopments.GNW.nations.Nations.hudColor(ia);\n')

# jadx overwrote the found element with null after the search loop, so destroyed units were
# never removed from the render list.
fix('core/src/main/java/com/apollodevelopments/GNW/b/d/Cb.java',
    """            if (this.a != null) {
                java.util.Iterator<com.badlogic.gdx.graphics.a.Cg> it = this.a.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if ((next.g instanceof com.apollodevelopments.GNW.b.Ca) && ((com.apollodevelopments.GNW.b.Ca) next.g) == ca) {
                        break;
                    }
                }
                next = null;
                this.a.remove(next);
            } else {
                next = null;
                this.a.remove(next);
            }""",
    """            next = null;
            if (this.a != null) {
                java.util.Iterator<com.badlogic.gdx.graphics.a.Cg> it = this.a.iterator();
                while (it.hasNext()) {
                    com.badlogic.gdx.graphics.a.Cg candidate = it.next();
                    if ((candidate.g instanceof com.apollodevelopments.GNW.b.Ca) && ((com.apollodevelopments.GNW.b.Ca) candidate.g) == ca) {
                        next = candidate;
                        break;
                    }
                }
            }
            this.a.remove(next);""")

# Alliance map render (c/Cp.a(boolean)): jadx lost the inner loop's exit (smali: hasNext()==false
# -> continue outer loop) and emitted `while (true) { if (it.hasNext()) {...} }`, an infinite loop
# on the render thread that froze the Alliance screen for every side. Replaced with a bounded loop.
fix('core/src/main/java/com/apollodevelopments/GNW/c/Cp.java',
    """            java.util.Iterator<com.apollodevelopments.GNW.a.Ci> it = this.q.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    com.apollodevelopments.GNW.a.Ci next = it.next();
                    if (z && next.d.contains(cf)) {
                        this.j.a(cg, com.apollodevelopments.GNW.c.b.Ca.a(next.e, this.k));
                        break;
                    } else if (!z) {
                        this.j.a(cg, this.k.a(com.apollodevelopments.GNW.d.Ca.Ia.defaultBorder));
                    }
                }
            }
""",
    """            if (z) {
                com.apollodevelopments.GNW.a.Ci owner = com.apollodevelopments.GNW.nations.AllianceMap.owner(cf, this.q.b);
                if (owner != null) {
                    this.j.a(cg, com.apollodevelopments.GNW.c.b.Ca.a(owner.e, this.k));
                }
            } else {
                // the original draws the neutral border once per side
                for (int n = 0; n < this.q.b.size(); n++) {
                    this.j.a(cg, this.k.a(com.apollodevelopments.GNW.d.Ca.Ia.defaultBorder));
                }
            }
""")  # bounded owner lookup: nations/AllianceMap

# feat/more-nations (EUROPE / AFRICA / SOUTH_AMERICA sides): the Cp fix above was found while testing it.
# Checked while mapping the nation code: the SVG loader's `if (height != null) return;` in
# c/a/Cb.startElement (svg height never stored) matches the original bytecode (if-nez -> skip),
# so it is an original-game quirk, not a decompile error, and is deliberately left as is.
# The obsolete enum switch maps a/Ch, b/d/Cc and c/a/Cg were deleted with the code that used them.

# fix/launch-crash (feat/more-nations): changed by hand in core/ and covered by nations/LaunchSetupTest.
# They are not FIXES entries because they restructure code (new methods and classes):
# - gtw/c/Cw: jadx dropped the BOMBER case's `break` (bomber row showed the submarine). Now Cw.icon().
# - c/a/Cb: the SVG path parser skips closepath "Z" (not a decompile bug; new world.svg outlines use it).
# - gtw/c/Cl: the round setup on Start moved to gtw/b/e/RoundSetup so JVM tests can run it.
# Stray map lines / alaska (same branch, nations/LaunchSetupTest + NationsTest):
# - b/a/Ca: outline miters further than MAX_MITER line widths from the corner are skipped (joined()).
#   A U-turn or an exactly straight corner in world.svg otherwise drew a long sliver.
# - a/Cg: home regions are also marked on the map's own region objects, so the AI opponent cannot
#   ally a region the other side starts with (extra homes chile, alaska).
# - nations/Nations: USA also starts with alaska (extraHomes), like SOUTH_AMERICA with chile.
#
# EGL on API 35+ emulators (not a jadx rewrite; the class lives in the obfuscated libGDX jar):
# backends.android.a.Cg (GdxEglConfigChooser) required an exact RGB565 match and returned null
# when the device only listed RGBA8888 GLES2 configs. Cb$Ib.createContext then passed that
# null config to eglCreateContext, which threw IllegalArgumentException. The replacement is
# android/src/main/java/com/badlogic/gdx/backends/android/a/Cg.java (same name and constructor
# so AndroidGraphics can still new it). Selection/fallback logic is gtw/egl/EglCompat, covered
# by EglCompatTest. core/build.gradle filterGdxJar strips the original a.Cg from the libGDX jar.
# Cb$Ib.createContext already passed {EGL_CONTEXT_CLIENT_VERSION=0x3098, 2, EGL_NONE} and
# EGL_NO_CONTEXT; that attrib list is documented and tested in EglCompat.contextAttribList().
#
# Battle HUD resize (not a jadx rewrite): Caj.a(int,int) used to update only overlay stage t.
# The running HUD stage u (Pause button) was never resized, so it stayed off-screen on
# API 35+ phone AVDs. Both stages are resized through BattleHudLayout.stagesToResize;
# button geometry (160x100, bottom-right, 20px pad, 1920x1080 world) lives in BattleHudLayout
# and is covered by BattleHudLayoutTest.


def main():
    bad = 0
    for path, old, new, count in FIXES:
        p = ROOT / path; s = p.read_text()
        if new in s: continue
        n = s.count(old)
        if n != count:
            print(f'FAILED ({n} matches): {path}: {old[:60]!r}'); bad += 1; continue
        p.write_text(s.replace(old, new))
    print(f'{len(FIXES) - bad}/{len(FIXES)} fixes applied')
    raise SystemExit(1 if bad else 0)
if __name__ == '__main__': main()
