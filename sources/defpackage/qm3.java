package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qm3 {
    public static final qm3 a;
    public static final qm3 b;
    public static final qm3 c;
    public static final qm3 d;
    public static final /* synthetic */ qm3[] e;

    static {
        qm3 qm3Var = new qm3("NONE", 0);
        a = qm3Var;
        qm3 qm3Var2 = new qm3("WAVE", 1);
        b = qm3Var2;
        qm3 qm3Var3 = new qm3("FIRE", 2);
        c = qm3Var3;
        qm3 qm3Var4 = new qm3("ANDROID_17", 3);
        d = qm3Var4;
        e = new qm3[]{qm3Var, qm3Var2, qm3Var3, qm3Var4};
    }

    public static qm3 valueOf(String str) {
        return (qm3) Enum.valueOf(qm3.class, str);
    }

    public static qm3[] values() {
        return (qm3[]) e.clone();
    }
}
