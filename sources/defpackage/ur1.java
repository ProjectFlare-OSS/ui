package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ur1 {
    public static final ur1 c = new ur1("COMPOSITION");
    public final List a;
    public vr1 b;

    public ur1(ur1 ur1Var) {
        this.a = new ArrayList(ur1Var.a);
        this.b = ur1Var.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0088 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(int r7, java.lang.String r8) {
        /*
            r6 = this;
            java.util.List r6 = r6.a
            int r0 = r6.size()
            r1 = 0
            if (r7 < r0) goto Lb
            goto L91
        Lb:
            int r0 = r6.size()
            r2 = 1
            int r0 = r0 - r2
            if (r7 != r0) goto L15
            r0 = r2
            goto L16
        L15:
            r0 = r1
        L16:
            java.lang.Object r3 = r6.get(r7)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "**"
            boolean r5 = r3.equals(r4)
            if (r5 != 0) goto L54
            boolean r8 = r3.equals(r8)
            if (r8 != 0) goto L35
            java.lang.String r8 = "*"
            boolean r8 = r3.equals(r8)
            if (r8 == 0) goto L33
            goto L35
        L33:
            r8 = r1
            goto L36
        L35:
            r8 = r2
        L36:
            if (r0 != 0) goto L51
            int r0 = r6.size()
            int r0 = r0 + (-2)
            if (r7 != r0) goto L91
            int r7 = r6.size()
            int r7 = r7 - r2
            java.lang.Object r6 = r6.get(r7)
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.equals(r4)
            if (r6 == 0) goto L91
        L51:
            if (r8 == 0) goto L91
            goto L88
        L54:
            if (r0 != 0) goto L86
            int r3 = r7 + 1
            java.lang.Object r3 = r6.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L86
            int r8 = r6.size()
            int r8 = r8 + (-2)
            if (r7 == r8) goto L88
            int r8 = r6.size()
            int r8 = r8 + (-3)
            if (r7 != r8) goto L91
            int r7 = r6.size()
            int r7 = r7 - r2
            java.lang.Object r6 = r6.get(r7)
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.equals(r4)
            if (r6 == 0) goto L91
            goto L88
        L86:
            if (r0 == 0) goto L89
        L88:
            return r2
        L89:
            int r7 = r7 + r2
            int r0 = r6.size()
            int r0 = r0 - r2
            if (r7 >= r0) goto L92
        L91:
            return r1
        L92:
            java.lang.Object r6 = r6.get(r7)
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.equals(r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur1.a(int, java.lang.String):boolean");
    }

    public final int b(int i, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.a;
        if (((String) list.get(i)).equals("**")) {
            return (i != list.size() - 1 && ((String) list.get(i + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public final boolean c(int i, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.a;
        if (i >= list.size()) {
            return false;
        }
        return ((String) list.get(i)).equals(str) || ((String) list.get(i)).equals("**") || ((String) list.get(i)).equals("*");
    }

    public final boolean d(int i, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.a;
        return i < list.size() - 1 || ((String) list.get(i)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ur1.class == obj.getClass()) {
            ur1 ur1Var = (ur1) obj;
            if (!this.a.equals(ur1Var.a)) {
                return false;
            }
            vr1 vr1Var = this.b;
            vr1 vr1Var2 = ur1Var.b;
            if (vr1Var != null) {
                return vr1Var.equals(vr1Var2);
            }
            if (vr1Var2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vr1 vr1Var = this.b;
        return iHashCode + (vr1Var != null ? vr1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.a);
        sb.append(",resolved=");
        sb.append(this.b != null);
        sb.append('}');
        return sb.toString();
    }

    public ur1(String... strArr) {
        this.a = Arrays.asList(strArr);
    }
}
