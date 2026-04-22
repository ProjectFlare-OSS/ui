package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hl0 {
    public final zq3 a;

    public hl0() {
        this.a = rd.b(r44.b);
    }

    public vq3 a() {
        return (vq3) this.a.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(defpackage.vq3 r6) {
        /*
            r5 = this;
            r6.getClass()
        L3:
            zq3 r0 = r5.a
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            vq3 r2 = (defpackage.vq3) r2
            boolean r3 = r2 instanceof defpackage.g13
            if (r3 == 0) goto L12
            r3 = 1
            goto L18
        L12:
            r44 r3 = defpackage.r44.b
            boolean r3 = defpackage.um1.d(r2, r3)
        L18:
            if (r3 == 0) goto L1b
            goto L25
        L1b:
            boolean r3 = r2 instanceof defpackage.bk0
            if (r3 == 0) goto L27
            int r3 = r6.a
            int r4 = r2.a
            if (r3 <= r4) goto L2b
        L25:
            r2 = r6
            goto L2b
        L27:
            boolean r3 = r2 instanceof defpackage.j01
            if (r3 == 0) goto L3a
        L2b:
            n9 r3 = defpackage.yi1.b
            if (r1 != 0) goto L30
            r1 = r3
        L30:
            if (r2 != 0) goto L33
            r2 = r3
        L33:
            boolean r0 = r0.j(r1, r2)
            if (r0 == 0) goto L3
            return
        L3a:
            defpackage.ki4.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl0.b(vq3):void");
    }

    public hl0(int i) {
        this.a = rd.b(new int[i]);
    }
}
