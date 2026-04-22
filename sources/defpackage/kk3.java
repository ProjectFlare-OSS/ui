package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kk3 {
    public static final kk3 a;
    public static final kk3 b;
    public static final kk3 c;
    public static final /* synthetic */ kk3[] d;

    static {
        kk3 kk3Var = new kk3("START", 0);
        a = kk3Var;
        kk3 kk3Var2 = new kk3("STOP", 1);
        b = kk3Var2;
        kk3 kk3Var3 = new kk3("STOP_AND_RESET_REPLAY_CACHE", 2);
        c = kk3Var3;
        d = new kk3[]{kk3Var, kk3Var2, kk3Var3};
    }

    public static kk3 valueOf(String str) {
        return (kk3) Enum.valueOf(kk3.class, str);
    }

    public static kk3[] values() {
        return (kk3[]) d.clone();
    }
}
