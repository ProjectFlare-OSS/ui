package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class uq1 implements Closeable, Flushable {
    public static final Pattern l = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] m = new String[UserMetadata.MAX_ROLLOUT_ASSIGNMENTS];
    public static final String[] n;
    public final Writer a;
    public int[] b;
    public int c;
    public l61 d;
    public String e;
    public String f;
    public boolean g;
    public int h;
    public boolean i;
    public String j;
    public boolean k;

    static {
        for (int i = 0; i <= 31; i++) {
            m[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        n = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public uq1(Writer writer) {
        int[] iArr = new int[32];
        this.b = iArr;
        this.c = 0;
        if (iArr.length == 0) {
            this.b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.b;
        int i = this.c;
        this.c = i + 1;
        iArr2[i] = 6;
        this.h = 2;
        this.k = true;
        Objects.requireNonNull(writer, "out == null");
        this.a = writer;
        K(l61.d);
    }

    public final int E() {
        int i = this.c;
        if (i != 0) {
            return this.b[i - 1];
        }
        xw.p("JsonWriter is closed.");
        return 0;
    }

    public final void K(l61 l61Var) {
        Objects.requireNonNull(l61Var);
        this.d = l61Var;
        this.f = ",";
        if (l61Var.c) {
            this.e = ": ";
            if (l61Var.a.isEmpty()) {
                this.f = ", ";
            }
        } else {
            this.e = ":";
        }
        this.g = this.d.a.isEmpty() && this.d.b.isEmpty();
    }

    public final void M(int i) {
        if (i == 0) {
            throw null;
        }
        this.h = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r7.i
            if (r0 == 0) goto L7
            java.lang.String[] r0 = defpackage.uq1.n
            goto L9
        L7:
            java.lang.String[] r0 = defpackage.uq1.m
        L9:
            java.io.Writer r7 = r7.a
            r1 = 34
            r7.write(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r2) goto L41
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L3e
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L3e
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L39
            int r6 = r3 - r4
            r7.write(r8, r4, r6)
        L39:
            r7.write(r5)
            int r4 = r3 + 1
        L3e:
            int r3 = r3 + 1
            goto L16
        L41:
            if (r4 >= r2) goto L47
            int r2 = r2 - r4
            r7.write(r8, r4, r2)
        L47:
            r7.write(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq1.U(java.lang.String):void");
    }

    public void V(double d) throws IOException {
        b0();
        if (this.h == 1 || !(Double.isNaN(d) || Double.isInfinite(d))) {
            b();
            this.a.append((CharSequence) Double.toString(d));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
    }

    public void W(long j) throws IOException {
        b0();
        b();
        this.a.write(Long.toString(j));
    }

    public void X(Boolean bool) throws IOException {
        if (bool == null) {
            u();
            return;
        }
        b0();
        b();
        this.a.write(bool.booleanValue() ? "true" : "false");
    }

    public void Y(Number number) throws IOException {
        if (number == null) {
            u();
            return;
        }
        b0();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.h != 1) {
                    xw.l("Numeric values must be finite, but was ".concat(string));
                    return;
                }
            } else if (cls != Float.class && cls != Double.class && !l.matcher(string).matches()) {
                tk3.m("String created by ", cls, " is not a valid JSON number: ", string);
                return;
            }
        }
        b();
        this.a.append((CharSequence) string);
    }

    public void Z(String str) throws IOException {
        if (str == null) {
            u();
            return;
        }
        b0();
        b();
        U(str);
    }

    public void a0(boolean z) throws IOException {
        b0();
        b();
        this.a.write(z ? "true" : "false");
    }

    public final void b() throws IOException {
        int iE = E();
        if (iE == 1) {
            this.b[this.c - 1] = 2;
            q();
            return;
        }
        Writer writer = this.a;
        if (iE == 2) {
            writer.append((CharSequence) this.f);
            q();
            return;
        }
        if (iE == 4) {
            writer.append((CharSequence) this.e);
            this.b[this.c - 1] = 5;
            return;
        }
        if (iE != 6) {
            if (iE != 7) {
                xw.p("Nesting problem.");
                return;
            } else if (this.h != 1) {
                xw.p("JSON must have only one top-level value.");
                return;
            }
        }
        this.b[this.c - 1] = 7;
    }

    public final void b0() throws IOException {
        if (this.j != null) {
            int iE = E();
            if (iE == 5) {
                this.a.write(this.f);
            } else if (iE != 3) {
                xw.p("Nesting problem.");
                return;
            }
            q();
            this.b[this.c - 1] = 4;
            U(this.j);
            this.j = null;
        }
    }

    public void c() throws IOException {
        b0();
        b();
        int i = this.c;
        int[] iArr = this.b;
        if (i == iArr.length) {
            this.b = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.b;
        int i2 = this.c;
        this.c = i2 + 1;
        iArr2[i2] = 1;
        this.a.write(91);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
        int i = this.c;
        if (i > 1 || (i == 1 && this.b[i - 1] != 7)) {
            zz0.j("Incomplete document");
        } else {
            this.c = 0;
        }
    }

    public void d() throws IOException {
        b0();
        b();
        int i = this.c;
        int[] iArr = this.b;
        if (i == iArr.length) {
            this.b = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.b;
        int i2 = this.c;
        this.c = i2 + 1;
        iArr2[i2] = 3;
        this.a.write(123);
    }

    public final void e(int i, int i2, char c) throws IOException {
        int iE = E();
        if (iE != i2 && iE != i) {
            xw.p("Nesting problem.");
            return;
        }
        if (this.j != null) {
            m23.q(this.j, "Dangling name: ");
            return;
        }
        this.c--;
        if (iE == i2) {
            q();
        }
        this.a.write(c);
    }

    public void flush() throws IOException {
        if (this.c != 0) {
            this.a.flush();
        } else {
            xw.p("JsonWriter is closed.");
        }
    }

    public void h() throws IOException {
        e(1, 2, ']');
    }

    public void n() throws IOException {
        e(3, 5, '}');
    }

    public void p(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.j != null) {
            xw.p("Already wrote a name, expecting a value.");
            return;
        }
        int iE = E();
        if (iE == 3 || iE == 5) {
            this.j = str;
        } else {
            xw.p("Please begin an object before writing a name.");
        }
    }

    public final void q() throws IOException {
        if (this.g) {
            return;
        }
        String str = this.d.a;
        Writer writer = this.a;
        writer.write(str);
        int i = this.c;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(this.d.b);
        }
    }

    public uq1 u() throws IOException {
        if (this.j != null) {
            if (!this.k) {
                this.j = null;
                return this;
            }
            b0();
        }
        b();
        this.a.write("null");
        return this;
    }
}
