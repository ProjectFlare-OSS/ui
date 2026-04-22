package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q42 {
    public static final q42 a;
    public static final q42 b;
    public static final q42 c;
    public static final q42 d;
    public static final /* synthetic */ q42[] e;

    static {
        q42 q42Var = new q42("NONE", 0);
        a = q42Var;
        q42 q42Var2 = new q42("START", 1);
        b = q42Var2;
        q42 q42Var3 = new q42("END", 2);
        c = q42Var3;
        q42 q42Var4 = new q42("BOTH", 3);
        d = q42Var4;
        e = new q42[]{q42Var, q42Var2, q42Var3, q42Var4};
    }

    public static q42 valueOf(String str) {
        return (q42) Enum.valueOf(q42.class, str);
    }

    public static q42[] values() {
        return (q42[]) e.clone();
    }
}
