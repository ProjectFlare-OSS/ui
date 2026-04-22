package defpackage;

import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k74 {
    public static final byte[] a;
    public static final ge1 b = sg0.N(new String[0]);
    public static final w13 c;
    public static final gl2 d;
    public static final TimeZone e;
    public static final e43 f;
    public static final String g;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        ex exVar = new ex();
        exVar.write(bArr, 0, 0);
        c = new w13(null, 0L, exVar, 1);
        b(0L, 0L, 0L);
        ly lyVar = ly.d;
        d = rx.E(xm5.m("efbbbf"), xm5.m("feff"), xm5.m("fffe"), xm5.m("0000ffff"), xm5.m("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        e = timeZone;
        f = new e43("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        String strA0 = bs3.a0(sh2.class.getName(), "okhttp3.");
        if (is3.F(strA0, "Client", false)) {
            strA0 = strA0.substring(0, strA0.length() - 6);
        }
        g = strA0;
    }

    public static final boolean a(ih1 ih1Var, ih1 ih1Var2) {
        ih1Var.getClass();
        ih1Var2.getClass();
        return um1.d(ih1Var.d, ih1Var2.d) && ih1Var.e == ih1Var2.e && um1.d(ih1Var.a, ih1Var2.a);
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void c(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void d(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!um1.d(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int e(int i, int i2, String str, String str2) {
        str.getClass();
        while (i < i2) {
            if (bs3.O(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int f(String str, char c2, int i, int i2) {
        str.getClass();
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final String g(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0036, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean h(java.lang.String[] r7, java.lang.String[] r8, java.util.Comparator r9) {
        /*
            r7.getClass()
            int r0 = r7.length
            r1 = 0
            if (r0 != 0) goto L8
            goto L39
        L8:
            if (r8 == 0) goto L39
            int r0 = r8.length
            if (r0 != 0) goto Le
            goto L39
        Le:
            int r0 = r7.length
            r2 = r1
        L10:
            if (r2 >= r0) goto L39
            r3 = r7[r2]
            r4 = r1
        L15:
            int r5 = r8.length
            r6 = 1
            if (r4 >= r5) goto L1b
            r5 = r6
            goto L1c
        L1b:
            r5 = r1
        L1c:
            if (r5 == 0) goto L36
            int r5 = r4 + 1
            r4 = r8[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L2b
            int r4 = r9.compare(r3, r4)
            if (r4 != 0) goto L29
            return r6
        L29:
            r4 = r5
            goto L15
        L2b:
            r7 = move-exception
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            java.lang.String r7 = r7.getMessage()
            r8.<init>(r7)
            throw r8
        L36:
            int r2 = r2 + 1
            goto L10
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k74.h(java.lang.String[], java.lang.String[], java.util.Comparator):boolean");
    }

    public static final long i(a73 a73Var) {
        String strA = a73Var.f.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List j(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(ei4.s(Arrays.copyOf(objArr2, objArr2.length)));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int k(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (um1.g(cCharAt, 31) <= 0 || um1.g(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int l(int i, String str, int i2) {
        str.getClass();
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int m(int i, String str, int i2) {
        str.getClass();
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final String[] n(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean o(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int p(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset q(px pxVar, Charset charset) {
        pxVar.getClass();
        charset.getClass();
        int iL = pxVar.L(d);
        if (iL == -1) {
            return charset;
        }
        if (iL == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (iL == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (iL == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (iL == 3) {
            Charset charset5 = e20.a;
            Charset charset6 = e20.c;
            if (charset6 != null) {
                return charset6;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            charsetForName.getClass();
            e20.c = charsetForName;
            return charsetForName;
        }
        if (iL != 4) {
            throw new AssertionError();
        }
        Charset charset7 = e20.a;
        Charset charset8 = e20.b;
        if (charset8 != null) {
            return charset8;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        charsetForName2.getClass();
        e20.b = charsetForName2;
        return charsetForName2;
    }

    public static final int r(px pxVar) {
        pxVar.getClass();
        return (pxVar.readByte() & 255) | ((pxVar.readByte() & 255) << 16) | ((pxVar.readByte() & 255) << 8);
    }

    public static final boolean s(ap3 ap3Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = ap3Var.j().e() ? ap3Var.j().c() - jNanoTime : Long.MAX_VALUE;
        ap3Var.j().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            ex exVar = new ex();
            while (ap3Var.J(exVar, 8192L) != -1) {
                exVar.c();
            }
            if (jC == Long.MAX_VALUE) {
                ap3Var.j().a();
                return true;
            }
            ap3Var.j().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                ap3Var.j().a();
                return false;
            }
            ap3Var.j().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                ap3Var.j().a();
            } else {
                ap3Var.j().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final ge1 t(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            be1 be1Var = (be1) it.next();
            ly lyVar = be1Var.a;
            ly lyVar2 = be1Var.b;
            String strH = lyVar.h();
            String strH2 = lyVar2.h();
            arrayList.add(strH);
            arrayList.add(bs3.i0(strH2).toString());
        }
        return new ge1((String[]) arrayList.toArray(new String[0]));
    }

    public static final String u(ih1 ih1Var, boolean z) {
        ih1Var.getClass();
        int i = ih1Var.e;
        String strO = ih1Var.d;
        if (bs3.N(strO, ":", false)) {
            strO = s82.o(']', "[", strO);
        }
        if (!z) {
            String str = ih1Var.a;
            str.getClass();
            if (i == (str.equals("http") ? 80 : str.equals("https") ? 443 : -1)) {
                return strO;
            }
        }
        return strO + ':' + i;
    }

    public static final List v(List list) {
        list.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int w(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
