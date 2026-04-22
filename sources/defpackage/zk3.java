package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zk3 implements Serializable {

    @wg3("shortcut_key")
    private final String a;

    @wg3("position")
    private int b;

    @wg3("type")
    private int c;

    @wg3("intent_uri")
    private String d;

    @wg3("package_name")
    private String e;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public zk3(java.lang.String r7, int r8, int r9, java.lang.String r10, java.lang.String r11, int r12) {
        /*
            r6 = this;
            r0 = r12 & 1
            if (r0 == 0) goto Lf
            java.util.UUID r7 = java.util.UUID.randomUUID()
            java.lang.String r7 = r7.toString()
            r7.getClass()
        Lf:
            r3 = r7
            r7 = r12 & 8
            java.lang.String r0 = ""
            if (r7 == 0) goto L18
            r4 = r0
            goto L19
        L18:
            r4 = r10
        L19:
            r7 = r12 & 16
            if (r7 == 0) goto L22
            r5 = r0
            r1 = r8
            r2 = r9
            r0 = r6
            goto L26
        L22:
            r5 = r11
            r0 = r6
            r1 = r8
            r2 = r9
        L26:
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk3.<init>(java.lang.String, int, int, java.lang.String, java.lang.String, int):void");
    }

    public final oh0 a() {
        return new oh0(this.a, this.c, this.d, this.e);
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.e;
    }

    public final int d() {
        return this.b;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zk3)) {
            return false;
        }
        zk3 zk3Var = (zk3) obj;
        return um1.d(this.a, zk3Var.a) && this.b == zk3Var.b && this.c == zk3Var.c && um1.d(this.d, zk3Var.d) && um1.d(this.e, zk3Var.e);
    }

    public final int f() {
        return this.c;
    }

    public final void g(int i) {
        this.b = i;
    }

    public final int hashCode() {
        return this.e.hashCode() + s82.k(pk4.e(this.c, pk4.e(this.b, this.a.hashCode() * 31, 31), 31), this.d, 31);
    }

    public final String toString() {
        String str = this.a;
        int i = this.b;
        int i2 = this.c;
        String str2 = this.d;
        String str3 = this.e;
        StringBuilder sb = new StringBuilder("ShortcutItemEntity(shortcutKey=");
        sb.append(str);
        sb.append(", position=");
        sb.append(i);
        sb.append(", shortcutType=");
        sb.append(i2);
        sb.append(", intentUri=");
        sb.append(str2);
        sb.append(", packageName=");
        return pk4.p(sb, str3, ")");
    }

    public zk3(int i, int i2, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = str3;
    }
}
