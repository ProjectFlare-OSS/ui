package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fr2 {
    public static final fr2 a;
    public static final fr2 b;
    public static final fr2 c;
    public static final /* synthetic */ fr2[] d;

    /* JADX INFO: Fake field, exist only in values array */
    fr2 EF0;

    static {
        fr2 fr2Var = new fr2("Invalid", 0);
        fr2 fr2Var2 = new fr2("Cancelled", 1);
        fr2 fr2Var3 = new fr2("InitialPending", 2);
        fr2 fr2Var4 = new fr2("RecomposePending", 3);
        a = fr2Var4;
        fr2 fr2Var5 = new fr2("Recomposing", 4);
        b = fr2Var5;
        fr2 fr2Var6 = new fr2("ApplyPending", 5);
        c = fr2Var6;
        d = new fr2[]{fr2Var, fr2Var2, fr2Var3, fr2Var4, fr2Var5, fr2Var6, new fr2("Applied", 6)};
    }

    public static fr2 valueOf(String str) {
        return (fr2) Enum.valueOf(fr2.class, str);
    }

    public static fr2[] values() {
        return (fr2[]) d.clone();
    }
}
