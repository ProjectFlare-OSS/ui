package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ob0 implements kb0 {
    public final zt2 a;
    public final zt2 b;
    public final uk5 c;
    public final ThreadLocal d;
    public volatile boolean e;
    public final long f;
    public final int g;

    public ob0(final ly2 ly2Var, final String str, int i) {
        str.getClass();
        this.c = new uk5(21);
        this.d = new ThreadLocal();
        int i2 = es0.d;
        this.f = as4.G(30, gs0.SECONDS);
        this.g = 2;
        if (i <= 0) {
            xw.l("Maximum number of readers must be greater than 0");
            throw null;
        }
        final int i3 = 0;
        this.a = new zt2(i, new o81() { // from class: lb0
            @Override // defpackage.o81
            public final Object invoke() throws Exception {
                int i4 = i3;
                String str2 = str;
                ly2 ly2Var2 = ly2Var;
                switch (i4) {
                    case 0:
                        lb3 lb3VarH = ly2Var2.h(str2);
                        sg0.v(lb3VarH, "PRAGMA query_only = 1");
                        return lb3VarH;
                    default:
                        return ly2Var2.h(str2);
                }
            }
        });
        final int i4 = 1;
        this.b = new zt2(1, new o81() { // from class: lb0
            @Override // defpackage.o81
            public final Object invoke() throws Exception {
                int i42 = i4;
                String str2 = str;
                ly2 ly2Var2 = ly2Var;
                switch (i42) {
                    case 0:
                        lb3 lb3VarH = ly2Var2.h(str2);
                        sg0.v(lb3VarH, "PRAGMA query_only = 1");
                        return lb3VarH;
                    default:
                        return ly2Var2.h(str2);
                }
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.a.c();
        this.b.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014a A[Catch: all -> 0x01a6, TRY_LEAVE, TryCatch #1 {all -> 0x01a6, blocks: (B:64:0x0123, B:69:0x013f, B:71:0x014a, B:86:0x01aa, B:87:0x01b1), top: B:109:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01aa A[Catch: all -> 0x01a6, TRY_ENTER, TryCatch #1 {all -> 0x01a6, blocks: (B:64:0x0123, B:69:0x013f, B:71:0x014a, B:86:0x01aa, B:87:0x01b1), top: B:109:0x0123 }] */
    /* JADX WARN: Type inference failed for: r11v1, types: [mb0] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [zt2] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [zt2] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, zt2] */
    @Override // defpackage.kb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(boolean r17, defpackage.e91 r18, defpackage.ge0 r19) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob0.o(boolean, e91, ge0):java.lang.Object");
    }

    public ob0(ly2 ly2Var) {
        this.c = new uk5(21);
        this.d = new ThreadLocal();
        int i = es0.d;
        this.f = as4.G(30, gs0.SECONDS);
        this.g = 2;
        zt2 zt2Var = new zt2(1, new b7(2, ly2Var));
        this.a = zt2Var;
        this.b = zt2Var;
    }
}
