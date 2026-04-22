package ads_mobile_sdk;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.ei4;
import defpackage.ki4;
import defpackage.p14;
import defpackage.pk4;
import defpackage.qj4;
import defpackage.xw;
import defpackage.z14;
import defpackage.zx4;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class go implements Iterable, Serializable {
    public static final eo b = new eo(o41.a);
    public static final qj4 c;
    public int a = 0;

    static {
        c = jc.b() ? new z14(5) : new p14(9);
    }

    public static go a(FileInputStream fileInputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i = 0;
            while (i < iMin) {
                int i2 = fileInputStream.read(bArr, i, iMin - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            eo eoVarA = i == 0 ? null : a(bArr, 0, i);
            if (eoVarA == null) {
                break;
            }
            arrayList.add(eoVarA);
            iMin = Math.min(iMin * 2, UserMetadata.MAX_INTERNAL_KEY_SIZE);
        }
        int size = arrayList.size();
        return size == 0 ? b : a(arrayList.iterator(), size);
    }

    public static eo b(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return b;
        }
        a(i, i + i2, bArr.length);
        return new eo(c.a(bArr, i, i2));
    }

    public abstract int a();

    public abstract go a(int i, int i2);

    public abstract void a(int i, int i2, int i3, byte[] bArr);

    public abstract void a(zx4 zx4Var);

    public abstract byte b(int i);

    public abstract int b(int i, int i2, int i3);

    public abstract go b(int i, int i2);

    public abstract boolean b();

    public abstract boolean b(go goVar);

    public final byte[] c() {
        int size = size();
        if (size == 0) {
            return o41.a;
        }
        byte[] bArr = new byte[size];
        a(0, 0, size, bArr);
        return bArr;
    }

    public final String d() {
        return size() <= 50 ? ei4.b(c()) : ei4.b(b(0, 47).c()).concat("...");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof go)) {
            return false;
        }
        go goVar = (go) obj;
        int size = size();
        if (size != goVar.size()) {
            return false;
        }
        if (size == 0) {
            return true;
        }
        int i = this.a;
        int i2 = goVar.a;
        if (i == 0 || i2 == 0 || i == i2) {
            return b(goVar);
        }
        return false;
    }

    public final int hashCode() {
        int iB = this.a;
        if (iB == 0) {
            int size = size();
            iB = b(size, 0, size);
            if (iB == 0) {
                iB = 1;
            }
            this.a = iB;
        }
        return iB;
    }

    public abstract int size();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        String strD = d();
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return pk4.p(sb, strD, "\">");
    }

    public static go a(Iterator it, int i) {
        if (i < 1) {
            Locale locale = Locale.ROOT;
            xw.l(pk4.l(i, "length (", ") must be >= 1"));
            return null;
        }
        if (i == 1) {
            return (go) it.next();
        }
        int i2 = i >>> 1;
        return a(it, i2).a(a(it, i - i2));
    }

    public static int a(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            ki4.o(pk4.l(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            ki4.o(pk4.j(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        ki4.o(pk4.j(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public final go a(go goVar) {
        if (Integer.MAX_VALUE - size() >= goVar.size()) {
            return pk2.a(this, goVar);
        }
        xw.l(pk4.j(size(), goVar.size(), "ByteString would be too long: ", "+"));
        return null;
    }

    public static eo a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static eo a(byte[] bArr, int i, int i2) {
        try {
            return b(bArr, i, i2);
        } catch (sa1 e) {
            ki4.h("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
            return null;
        }
    }

    public static eo a(String str) {
        return str.isEmpty() ? b : new eo(str.getBytes(StandardCharsets.UTF_8));
    }

    public static boolean a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        a(i, i4, bArr.length);
        a(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }
}
