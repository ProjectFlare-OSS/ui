package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jj2 {
    public static final jj2 a;
    public static final jj2 b;
    public static final jj2 c;
    public static final jj2 d;
    public static final jj2 e;
    public static final /* synthetic */ jj2[] f;

    static {
        jj2 jj2Var = new jj2("LEFT", 0);
        a = jj2Var;
        jj2 jj2Var2 = new jj2("TOP", 1);
        b = jj2Var2;
        jj2 jj2Var3 = new jj2("RIGHT", 2);
        c = jj2Var3;
        jj2 jj2Var4 = new jj2("BOTTOM", 3);
        d = jj2Var4;
        jj2 jj2Var5 = new jj2("CENTER", 4);
        e = jj2Var5;
        f = new jj2[]{jj2Var, jj2Var2, jj2Var3, jj2Var4, jj2Var5};
    }

    public static jj2 valueOf(String str) {
        return (jj2) Enum.valueOf(jj2.class, str);
    }

    public static jj2[] values() {
        return (jj2[]) f.clone();
    }
}
