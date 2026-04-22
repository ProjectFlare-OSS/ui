package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sn2 {
    public static final sn2 a;
    public static final sn2 b;
    public static final sn2 c;
    public static final sn2 d;
    public static final sn2 e;
    public static final /* synthetic */ sn2[] f;

    static {
        sn2 sn2Var = new sn2("LEFT", 0);
        a = sn2Var;
        sn2 sn2Var2 = new sn2("RIGHT", 1);
        b = sn2Var2;
        sn2 sn2Var3 = new sn2("TOP", 2);
        c = sn2Var3;
        sn2 sn2Var4 = new sn2("BOTTOM", 3);
        d = sn2Var4;
        sn2 sn2Var5 = new sn2("OTHER", 4);
        e = sn2Var5;
        f = new sn2[]{sn2Var, sn2Var2, sn2Var3, sn2Var4, sn2Var5};
    }

    public static sn2 valueOf(String str) {
        return (sn2) Enum.valueOf(sn2.class, str);
    }

    public static sn2[] values() {
        return (sn2[]) f.clone();
    }
}
