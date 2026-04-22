package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sd0 implements rd0, td0 {
    public final /* synthetic */ int a;
    public Object b;
    public int c;
    public int d;
    public Object e;
    public Cloneable f;

    public sd0(sd0 sd0Var) {
        this.a = 1;
        ClipData clipData = (ClipData) sd0Var.b;
        clipData.getClass();
        this.b = clipData;
        int i = sd0Var.c;
        if (i < 0) {
            Locale locale = Locale.US;
            xw.l("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (i > 5) {
            Locale locale2 = Locale.US;
            xw.l("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = i;
        int i2 = sd0Var.d;
        if ((i2 & 1) == i2) {
            this.d = i2;
            this.e = (Uri) sd0Var.e;
            this.f = (Bundle) sd0Var.f;
            return;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
    }

    @Override // defpackage.td0
    public ClipData a() {
        return (ClipData) this.b;
    }

    @Override // defpackage.rd0
    public void b(Uri uri) {
        this.e = uri;
    }

    @Override // defpackage.rd0
    public ud0 build() {
        return new ud0(new sd0(this));
    }

    @Override // defpackage.td0
    public int c() {
        return this.d;
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [int[], java.lang.Cloneable] */
    public int d(long j) {
        int i = this.c + 1;
        long[] jArr = (long[]) this.b;
        int length = jArr.length;
        if (i > length) {
            int i2 = length * 2;
            long[] jArr2 = new long[i2];
            int[] iArr = new int[i2];
            bm.Z(jArr, jArr2, 0, 0, jArr.length);
            bm.a0(0, 0, 14, (int[]) this.e, iArr);
            this.b = jArr2;
            this.e = iArr;
        }
        int i3 = this.c;
        this.c = i3 + 1;
        int length2 = ((int[]) this.f).length;
        if (this.d >= length2) {
            int i4 = length2 * 2;
            ?? r2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                r2[i5] = i6;
                i5 = i6;
            }
            bm.a0(0, 0, 14, (int[]) this.f, r2);
            this.f = r2;
        }
        int i7 = this.d;
        int[] iArr2 = (int[]) this.f;
        this.d = iArr2[i7];
        long[] jArr3 = (long[]) this.b;
        jArr3[i3] = j;
        ((int[]) this.e)[i3] = i7;
        iArr2[i7] = i3;
        while (i3 > 0) {
            int i8 = ((i3 + 1) >> 1) - 1;
            if (um1.h(jArr3[i8], j) <= 0) {
                break;
            }
            e(i8, i3);
            i3 = i8;
        }
        return i7;
    }

    public void e(int i, int i2) {
        long[] jArr = (long[]) this.b;
        int[] iArr = (int[]) this.e;
        int[] iArr2 = (int[]) this.f;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }

    @Override // defpackage.td0
    public ContentInfo f() {
        return null;
    }

    @Override // defpackage.rd0
    public void g(int i) {
        this.d = i;
    }

    @Override // defpackage.td0
    public int k() {
        return this.c;
    }

    @Override // defpackage.rd0
    public void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                Uri uri = (Uri) this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.b).getDescription());
                sb.append(", source=");
                int i = this.c;
                sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i2 = this.d;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return pk4.p(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ sd0(int i) {
        this.a = i;
    }
}
