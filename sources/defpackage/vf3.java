package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vf3 {
    public final String a;
    public final e91 b;
    public final boolean c;

    public vf3(String str, e91 e91Var) {
        this.a = str;
        this.b = e91Var;
    }

    public final String toString() {
        return "AccessibilityKey: " + this.a;
    }

    public /* synthetic */ vf3(String str) {
        this(str, d70.G);
    }

    public vf3(String str, int i) {
        this(str);
        this.c = true;
    }

    public vf3(String str, boolean z, e91 e91Var) {
        this(str, e91Var);
        this.c = z;
    }
}
