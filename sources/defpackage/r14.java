package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r14 {
    public static final r14 a;
    public static final r14 b;
    public static final /* synthetic */ r14[] c;

    static {
        r14 r14Var = new r14("DEFERRED", 0);
        a = r14Var;
        r14 r14Var2 = new r14("IMMEDIATE", 1);
        b = r14Var2;
        c = new r14[]{r14Var, r14Var2, new r14("EXCLUSIVE", 2)};
    }

    public static r14 valueOf(String str) {
        return (r14) Enum.valueOf(r14.class, str);
    }

    public static r14[] values() {
        return (r14[]) c.clone();
    }
}
