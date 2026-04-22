package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class uk5 implements xq5, n82, nt2, fy, ey, xe0, ww0 {
    public static final uk5 b = new uk5(0);
    public static final uk5 c = new uk5(1);
    public static final uk5 d = new uk5(2);
    public static final uk5 e = new uk5(3);
    public static final uk5 f = new uk5(4);
    public static final uk5 g = new uk5(5);
    public static final uk5 h = new uk5(6);
    public static final uk5 i = new uk5(7);
    public static final uk5 j = new uk5(8);
    public static final uk5 k = new uk5(9);
    public final /* synthetic */ int a;

    public uk5() {
        this.a = 14;
        new h22(16);
        long[] jArr = fd3.a;
        new lc2();
    }

    public static final a73 f(a73 a73Var) {
        if ((a73Var != null ? a73Var.g : null) == null) {
            return a73Var;
        }
        y63 y63VarD = a73Var.d();
        y63VarD.g = null;
        return y63VarD.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006c A[EDGE_INSN: B:92:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085], EDGE_INSN: B:93:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085, LOOP_LABEL: LOOP:2: B:47:0x006e->B:58:0x0085]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a2 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean h(defpackage.jv0 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk5.h(jv0, android.text.Editable, int, int, boolean):boolean");
    }

    public static boolean i(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static rw1 j(List list, float f2, float f3) {
        return new rw1(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
    }

    @Override // defpackage.fy, defpackage.ey
    public byte[] a(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 17:
                return Arrays.copyOfRange(bArr, i2, i3 + i2);
            default:
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i2, bArr2, 0, i3);
                return bArr2;
        }
    }

    @Override // defpackage.xq5
    /* JADX INFO: renamed from: b */
    public boolean mo0b(Class cls) {
        return mp5.class.isAssignableFrom(cls);
    }

    @Override // defpackage.xq5
    public or5 c(Class cls) {
        if (!mp5.class.isAssignableFrom(cls)) {
            xw.l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (or5) mp5.k(cls.asSubclass(mp5.class)).n(3);
        } catch (Exception e2) {
            ki4.m("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // defpackage.n82
    public void d(y72 y72Var, boolean z) {
    }

    @Override // defpackage.ww0
    public Object e(String str, Provider provider) {
        switch (this.a) {
            case 26:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            default:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    public Signature[] g(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // defpackage.n82
    public boolean l(y72 y72Var) {
        return false;
    }

    public String toString() {
        switch (this.a) {
            case 20:
                return "Empty";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ uk5(int i2) {
        this.a = i2;
    }

    public uk5(ed edVar) {
        this.a = 11;
        mt2.a.getClass();
    }
}
