package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class st3 {
    public static final st3 a;
    public static final st3 b;
    public static final st3 c;
    public static final st3 d;
    public static final /* synthetic */ st3[] e;

    static {
        st3 st3Var = new st3("TOP_BOT", 0);
        a = st3Var;
        st3 st3Var2 = new st3("LEFT_RIGHT", 1);
        b = st3Var2;
        st3 st3Var3 = new st3("LEFT_RIGHT_TOP_BOT", 2);
        c = st3Var3;
        st3 st3Var4 = new st3("OTHER", 3);
        d = st3Var4;
        e = new st3[]{st3Var, st3Var2, st3Var3, st3Var4};
    }

    public static st3 valueOf(String str) {
        return (st3) Enum.valueOf(st3.class, str);
    }

    public static st3[] values() {
        return (st3[]) e.clone();
    }
}
