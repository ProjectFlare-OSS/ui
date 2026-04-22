package defpackage;

import android.database.Cursor;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bv3 extends cv3 {
    public int[] d;
    public long[] e;
    public double[] f;
    public String[] g;
    public byte[][] h;
    public Cursor i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv3(e81 e81Var, String str) {
        super(e81Var, str);
        e81Var.getClass();
        str.getClass();
        this.d = new int[0];
        this.e = new long[0];
        this.f = new double[0];
        this.g = new String[0];
        this.h = new byte[0][];
    }

    public static void e(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            sg0.e0(25, "column index out of range");
            throw null;
        }
    }

    @Override // defpackage.rb3
    public final String C(int i) {
        b();
        Cursor cursor = this.i;
        if (cursor == null) {
            sg0.e0(21, "no row");
            throw null;
        }
        e(cursor, i);
        String string = cursor.getString(i);
        string.getClass();
        return string;
    }

    @Override // defpackage.rb3
    public final boolean N() {
        b();
        d();
        Cursor cursor = this.i;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        xw.p("Required value was null.");
        return false;
    }

    @Override // defpackage.rb3
    public final void a(int i, long j) {
        b();
        c(1, i);
        this.d[i] = 1;
        this.e[i] = j;
    }

    public final void c(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.d;
        if (iArr.length < i3) {
            this.d = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.e;
            if (jArr.length < i3) {
                this.e = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.f;
            if (dArr.length < i3) {
                this.f = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.g;
            if (strArr.length < i3) {
                this.g = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        byte[][] bArr = this.h;
        if (bArr.length < i3) {
            this.h = (byte[][]) Arrays.copyOf(bArr, i3);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.c) {
            k();
            reset();
        }
        this.c = true;
    }

    public final void d() {
        if (this.i == null) {
            this.i = this.a.p(new vm2(18, this));
        }
    }

    @Override // defpackage.rb3
    public final int getColumnCount() {
        b();
        d();
        Cursor cursor = this.i;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.rb3
    public final String getColumnName(int i) {
        b();
        d();
        Cursor cursor = this.i;
        if (cursor == null) {
            xw.p("Required value was null.");
            return null;
        }
        e(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // defpackage.rb3
    public final long getLong(int i) {
        b();
        Cursor cursor = this.i;
        if (cursor != null) {
            e(cursor, i);
            return cursor.getLong(i);
        }
        sg0.e0(21, "no row");
        throw null;
    }

    @Override // defpackage.rb3
    public final boolean isNull(int i) {
        b();
        Cursor cursor = this.i;
        if (cursor != null) {
            e(cursor, i);
            return cursor.isNull(i);
        }
        sg0.e0(21, "no row");
        throw null;
    }

    @Override // defpackage.cv3, defpackage.rb3
    public final void k() {
        b();
        this.d = new int[0];
        this.e = new long[0];
        this.f = new double[0];
        this.g = new String[0];
        this.h = new byte[0][];
    }

    @Override // defpackage.rb3
    public final void r(int i, String str) {
        str.getClass();
        b();
        c(3, i);
        this.d[i] = 3;
        this.g[i] = str;
    }

    @Override // defpackage.cv3, defpackage.rb3
    public final void reset() {
        b();
        Cursor cursor = this.i;
        if (cursor != null) {
            cursor.close();
        }
        this.i = null;
    }
}
