package okhttp3.internal.publicsuffix;

import defpackage.as0;
import defpackage.bs3;
import defpackage.cw0;
import defpackage.ei4;
import defpackage.hg3;
import defpackage.jd1;
import defpackage.jg3;
import defpackage.l50;
import defpackage.m13;
import defpackage.pk4;
import defpackage.r50;
import defpackage.u11;
import defpackage.um1;
import defpackage.us2;
import defpackage.vl5;
import defpackage.vr0;
import defpackage.xw;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = ei4.r("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        int i = 0;
        List listE0 = bs3.e0(str, new char[]{'.'});
        if (!um1.d(l50.U(listE0), "")) {
            return listE0;
        }
        List list = listE0;
        int size = listE0.size() - 1;
        if (size < 0) {
            size = 0;
        }
        if (size < 0) {
            xw.o(pk4.l(size, "Requested element count ", " is less than zero."));
            return null;
        }
        if (size == 0) {
            return cw0.a;
        }
        if (list instanceof Collection) {
            if (size >= list.size()) {
                return l50.e0(list);
            }
            if (size == 1) {
                return ei4.r(l50.N(list));
            }
        }
        ArrayList arrayList = new ArrayList(size);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            i++;
            if (i == size) {
                break;
            }
        }
        return ei4.x(arrayList);
    }

    public final String a(String str) {
        String strI;
        String strI2;
        String strI3;
        List listE0;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listC = c(unicode);
        List listE02 = cw0.a;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        us2 us2Var = us2.a;
                        us2.a.getClass();
                        us2.i("Failed to read public suffix list", 5, e2);
                        if (z) {
                        }
                    }
                } finally {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        if (this.c == null) {
            xw.p("Unable to load publicsuffixes.gz resource from the classpath.");
            return null;
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i = 0; i < size3; i++) {
            String str2 = (String) listC.get(i);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strI = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                um1.w("publicSuffixListBytes");
                throw null;
            }
            strI = u11.i(bArr2, bArr, i2);
            if (strI != null) {
                break;
            }
            i2++;
        }
        if (size3 > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i3 = 0; i3 < length; i3++) {
                bArr3[i3] = e;
                byte[] bArr4 = this.c;
                if (bArr4 == null) {
                    um1.w("publicSuffixListBytes");
                    throw null;
                }
                strI2 = u11.i(bArr4, bArr3, i3);
                if (strI2 != null) {
                    break;
                }
            }
            strI2 = null;
        } else {
            strI2 = null;
        }
        if (strI2 != null) {
            int i4 = size3 - 1;
            for (int i5 = 0; i5 < i4; i5++) {
                byte[] bArr5 = this.d;
                if (bArr5 == null) {
                    um1.w("publicSuffixExceptionListBytes");
                    throw null;
                }
                strI3 = u11.i(bArr5, bArr, i5);
                if (strI3 != null) {
                    break;
                }
            }
            strI3 = null;
        } else {
            strI3 = null;
        }
        if (strI3 != null) {
            listE0 = bs3.e0("!".concat(strI3), new char[]{'.'});
        } else if (strI == null && strI2 == null) {
            listE0 = f;
        } else {
            List listE03 = strI != null ? bs3.e0(strI, new char[]{'.'}) : listE02;
            if (strI2 != null) {
                listE02 = bs3.e0(strI2, new char[]{'.'});
            }
            listE0 = listE03.size() > listE02.size() ? listE03 : listE02;
        }
        if (listC.size() == listE0.size() && ((String) listE0.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listE0.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listE0.size();
        } else {
            size = listC.size();
            size2 = listE0.size() + 1;
        }
        int i6 = size - size2;
        hg3 r50Var = new r50(0, c(str));
        if (i6 < 0) {
            xw.o(pk4.l(i6, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i6 != 0) {
            r50Var = r50Var instanceof as0 ? ((as0) r50Var).a(i6) : new vr0(r50Var, i6);
        }
        return jg3.B(r50Var, ".");
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                m13 m13Var = new m13(new jd1(vl5.F(resourceAsStream)));
                try {
                    long j = m13Var.readInt();
                    m13Var.O(j);
                    byte[] bArrE = m13Var.b.E(j);
                    long j2 = m13Var.readInt();
                    m13Var.O(j2);
                    byte[] bArrE2 = m13Var.b.E(j2);
                    m13Var.close();
                    synchronized (this) {
                        this.c = bArrE;
                        this.d = bArrE2;
                    }
                } finally {
                }
            }
        } finally {
            this.b.countDown();
        }
    }
}
