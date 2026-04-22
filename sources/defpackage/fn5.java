package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fn5 {
    protected int zza;

    public static void c(Iterable iterable, List list) {
        Charset charset = bq5.a;
        iterable.getClass();
        if (iterable instanceof hq5) {
            List listF = ((hq5) iterable).f();
            hq5 hq5Var = (hq5) list;
            int size = list.size();
            for (Object obj : listF) {
                if (obj == null) {
                    int size2 = hq5Var.size() - size;
                    StringBuilder sb = new StringBuilder(String.valueOf(size2).length() + 26);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String string = sb.toString();
                    int size3 = hq5Var.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            ki4.q(string);
                            return;
                        }
                        hq5Var.remove(size3);
                    }
                } else if (obj instanceof bo5) {
                    hq5Var.g();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    bo5.e(bArr, 0, bArr.length);
                    hq5Var.g();
                } else {
                    hq5Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof jr5) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof nr5) {
                nr5 nr5Var = (nr5) list;
                int i = nr5Var.c + size4;
                int length = nr5Var.b.length;
                if (i > length) {
                    if (length != 0) {
                        while (length < i) {
                            length = pk4.g(length, 3, 2, 1, 10);
                        }
                        nr5Var.b = Arrays.copyOf(nr5Var.b, length);
                    } else {
                        nr5Var.b = new Object[Math.max(i, 10)];
                    }
                }
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    gp5.a(size5, list);
                    throw null;
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i2 = 0; i2 < size6; i2++) {
            Object obj3 = list2.get(i2);
            if (obj3 == null) {
                gp5.a(size5, list);
                throw null;
            }
            list.add(obj3);
        }
    }

    public final byte[] a() {
        try {
            mp5 mp5Var = (mp5) this;
            int iJ = mp5Var.j();
            byte[] bArr = new byte[iJ];
            fo5 fo5Var = new fo5(bArr, iJ);
            mp5Var.d(fo5Var);
            if (iJ - fo5Var.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            String name = getClass().getName();
            ki4.m(pk4.q(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public abstract int b(pr5 pr5Var);
}
