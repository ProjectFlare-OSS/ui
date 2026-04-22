package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eh0 {
    public static final eh0 a;
    public static final eh0 b;
    public static final eh0 c;
    public static final /* synthetic */ eh0[] d;

    static {
        eh0 eh0Var = new eh0("None", 0);
        a = eh0Var;
        eh0 eh0Var2 = new eh0("Cancelled", 1);
        b = eh0Var2;
        eh0 eh0Var3 = new eh0("Redirected", 2);
        c = eh0Var3;
        d = new eh0[]{eh0Var, eh0Var2, eh0Var3, new eh0("RedirectCancelled", 3)};
    }

    public static eh0 valueOf(String str) {
        return (eh0) Enum.valueOf(eh0.class, str);
    }

    public static eh0[] values() {
        return (eh0[]) d.clone();
    }
}
