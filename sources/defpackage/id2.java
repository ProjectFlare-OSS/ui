package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class id2 {
    public static final id2 a;
    public static final id2 b;
    public static final id2 c;
    public static final id2 d;
    public static final id2 e;
    public static final /* synthetic */ id2[] f;

    static {
        id2 id2Var = new id2("UNKNOWN", 0);
        a = id2Var;
        id2 id2Var2 = new id2("ANY", 1);
        b = id2Var2;
        id2 id2Var3 = new id2("LANDSCAPE", 2);
        c = id2Var3;
        id2 id2Var4 = new id2("PORTRAIT", 3);
        d = id2Var4;
        id2 id2Var5 = new id2("SQUARE", 4);
        e = id2Var5;
        f = new id2[]{id2Var, id2Var2, id2Var3, id2Var4, id2Var5};
    }

    public static id2[] values() {
        return (id2[]) f.clone();
    }
}
