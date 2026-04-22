package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yo2 {
    public static final yo2 a;
    public static final yo2 b;
    public static final /* synthetic */ yo2[] c;

    static {
        yo2 yo2Var = new yo2("COLLAPSED", 0);
        a = yo2Var;
        yo2 yo2Var2 = new yo2("EXPANDED", 1);
        b = yo2Var2;
        c = new yo2[]{yo2Var, yo2Var2};
    }

    public static yo2 valueOf(String str) {
        return (yo2) Enum.valueOf(yo2.class, str);
    }

    public static yo2[] values() {
        return (yo2[]) c.clone();
    }
}
