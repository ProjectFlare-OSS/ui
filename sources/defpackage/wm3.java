package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wm3 {
    public static final wm3 a;
    public static final wm3 b;
    public static final /* synthetic */ wm3[] c;

    static {
        wm3 wm3Var = new wm3("EXPANDED", 0);
        a = wm3Var;
        wm3 wm3Var2 = new wm3("COLLAPSED", 1);
        b = wm3Var2;
        c = new wm3[]{wm3Var, wm3Var2};
    }

    public static wm3 valueOf(String str) {
        return (wm3) Enum.valueOf(wm3.class, str);
    }

    public static wm3[] values() {
        return (wm3[]) c.clone();
    }
}
