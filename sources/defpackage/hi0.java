package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hi0 {
    public static final hi0 a;
    public static final hi0 b;
    public static final hi0 c;
    public static final hi0 d;
    public static final hi0 e;
    public static final /* synthetic */ hi0[] f;

    static {
        hi0 hi0Var = new hi0("TRACK", 0);
        a = hi0Var;
        hi0 hi0Var2 = new hi0("FILL", 1);
        b = hi0Var2;
        hi0 hi0Var3 = new hi0("WAVE", 2);
        c = hi0Var3;
        hi0 hi0Var4 = new hi0("FIRE", 3);
        d = hi0Var4;
        hi0 hi0Var5 = new hi0("ANDROID_17", 4);
        e = hi0Var5;
        f = new hi0[]{hi0Var, hi0Var2, hi0Var3, hi0Var4, hi0Var5};
    }

    public static hi0 valueOf(String str) {
        return (hi0) Enum.valueOf(hi0.class, str);
    }

    public static hi0[] values() {
        return (hi0[]) f.clone();
    }
}
