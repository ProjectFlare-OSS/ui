package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ah implements CharSequence {
    public final List a;
    public final String b;
    public final ArrayList c;

    static {
        l92 l92Var = zc3.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
    
        r8.a(r1.c);
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ah(java.util.List r8, java.lang.String r9) {
        /*
            r7 = this;
            r7.<init>()
            r7.a = r8
            r7.b = r9
            r9 = 0
            if (r8 == 0) goto L3e
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
            r2 = r9
            r3 = r2
        L14:
            if (r1 >= r0) goto L40
            java.lang.Object r4 = r8.get(r1)
            zg r4 = (defpackage.zg) r4
            java.lang.Object r5 = r4.a
            boolean r6 = r5 instanceof defpackage.gp3
            if (r6 == 0) goto L2d
            if (r2 != 0) goto L29
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L29:
            r2.add(r4)
            goto L3b
        L2d:
            boolean r5 = r5 instanceof defpackage.hp2
            if (r5 == 0) goto L3b
            if (r3 != 0) goto L38
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L38:
            r3.add(r4)
        L3b:
            int r1 = r1 + 1
            goto L14
        L3e:
            r2 = r9
            r3 = r2
        L40:
            r7.c = r2
            if (r3 == 0) goto L4f
            w41 r7 = new w41
            r8 = 8
            r7.<init>(r8)
            java.util.List r9 = defpackage.l50.a0(r3, r7)
        L4f:
            r7 = r9
            java.util.Collection r7 = (java.util.Collection) r7
            if (r7 == 0) goto Lbf
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L5b
            goto Lbf
        L5b:
            java.lang.Object r7 = defpackage.l50.O(r9)
            zg r7 = (defpackage.zg) r7
            int r7 = r7.c
            int r8 = defpackage.sl1.a
            rb2 r8 = new rb2
            r0 = 1
            r8.<init>(r0)
            r8.a(r7)
            int r7 = r9.size()
        L72:
            if (r0 >= r7) goto Lbf
            java.lang.Object r1 = r9.get(r0)
            zg r1 = (defpackage.zg) r1
        L7a:
            int r2 = r8.b
            if (r2 == 0) goto Lb7
            if (r2 == 0) goto Laf
            int[] r3 = r8.a
            int r4 = r2 + (-1)
            r3 = r3[r4]
            int r4 = r1.b
            int r5 = r1.c
            if (r4 < r3) goto L92
            int r2 = r2 + (-1)
            r8.c(r2)
            goto L7a
        L92:
            if (r5 > r3) goto L95
            goto Lb7
        L95:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Paragraph overlap not allowed, end "
            r2.<init>(r4)
            r2.append(r5)
            java.lang.String r4 = " should be less than or equal to "
            r2.append(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            defpackage.nk1.a(r2)
            goto Lb7
        Laf:
            java.util.NoSuchElementException r7 = new java.util.NoSuchElementException
            java.lang.String r8 = "IntList is empty."
            r7.<init>(r8)
            throw r7
        Lb7:
            int r1 = r1.c
            r8.a(r1)
            int r0 = r0 + 1
            goto L72
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah.<init>(java.util.List, java.lang.String):void");
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah)) {
            return false;
        }
        ah ahVar = (ah) obj;
        return um1.d(this.b, ahVar.b) && um1.d(this.a, ahVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        List list = this.a;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.b.length();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    @Override // java.lang.CharSequence
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence subSequence(int r10, int r11) {
        /*
            r9 = this;
            r0 = 41
            java.lang.String r1 = "start ("
            if (r10 > r11) goto L7
            goto L21
        L7:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r10)
            java.lang.String r3 = ") should be less or equal to end ("
            r2.append(r3)
            r2.append(r11)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            defpackage.nk1.a(r2)
        L21:
            java.lang.String r2 = r9.b
            if (r10 != 0) goto L2c
            int r3 = r2.length()
            if (r11 != r3) goto L2c
            return r9
        L2c:
            java.lang.String r2 = r2.substring(r10, r11)
            int r3 = defpackage.bh.a
            if (r10 > r11) goto L35
            goto L4f
        L35:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            r3.append(r10)
            java.lang.String r1 = ") should be less than or equal to end ("
            r3.append(r1)
            r3.append(r11)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            defpackage.nk1.a(r0)
        L4f:
            java.util.List r9 = r9.a
            if (r9 != 0) goto L54
            goto L98
        L54:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r9.size()
            r0.<init>(r1)
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r3 = 0
        L65:
            if (r3 >= r1) goto L92
            java.lang.Object r4 = r9.get(r3)
            zg r4 = (defpackage.zg) r4
            int r5 = r4.b
            int r6 = r4.c
            boolean r5 = defpackage.bh.a(r10, r11, r5, r6)
            if (r5 == 0) goto L8f
            zg r5 = new zg
            java.lang.Object r7 = r4.a
            int r8 = r4.b
            int r8 = java.lang.Math.max(r10, r8)
            int r8 = r8 - r10
            int r6 = java.lang.Math.min(r11, r6)
            int r6 = r6 - r10
            java.lang.String r4 = r4.d
            r5.<init>(r7, r8, r6, r4)
            r0.add(r5)
        L8f:
            int r3 = r3 + 1
            goto L65
        L92:
            boolean r9 = r0.isEmpty()
            if (r9 == 0) goto L99
        L98:
            r0 = 0
        L99:
            ah r9 = new ah
            r9.<init>(r0, r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah.subSequence(int, int):java.lang.CharSequence");
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ah(String str) {
        cw0 cw0Var = cw0.a;
        this(cw0Var.isEmpty() ? null : cw0Var, str);
    }
}
