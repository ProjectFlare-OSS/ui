package defpackage;

import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class gv {
    public static gv d;
    public final /* synthetic */ int a;
    public boolean b;
    public Object c;

    public gv(ArrayList arrayList, boolean z) {
        this.a = 2;
        if (arrayList.isEmpty()) {
            this.c = Collections.EMPTY_LIST;
        } else {
            this.c = Collections.unmodifiableList(new ArrayList(arrayList));
        }
        this.b = z;
    }

    public static gv b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("routes");
        if (parcelableArrayList != null) {
            for (int i = 0; i < parcelableArrayList.size(); i++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                arrayList.add(bundle2 != null ? new l62(bundle2) : null);
            }
        }
        return new gv(arrayList, bundle.getBoolean("supportsDynamicGroupRoute", false));
    }

    public static IntentFilter c() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.app.action.INTERRUPTION_FILTER_CHANGED");
        intentFilter.addAction("android.media.RINGER_MODE_CHANGED");
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        return intentFilter;
    }

    public boolean a() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(java.lang.CharSequence r7, int r8) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L45
            if (r8 < 0) goto L45
            int r1 = r7.length()
            int r1 = r1 - r8
            if (r1 < 0) goto L45
            java.lang.Object r1 = r6.c
            ju0 r1 = (defpackage.ju0) r1
            if (r1 != 0) goto L17
            boolean r6 = r6.a()
            return r6
        L17:
            r1 = 2
            r2 = r0
            r3 = r1
        L1a:
            r4 = 1
            if (r2 >= r8) goto L3a
            if (r3 != r1) goto L3a
            char r3 = r7.charAt(r2)
            byte r3 = java.lang.Character.getDirectionality(r3)
            gv r5 = defpackage.yx3.a
            if (r3 == 0) goto L36
            if (r3 == r4) goto L34
            if (r3 == r1) goto L34
            switch(r3) {
                case 14: goto L36;
                case 15: goto L36;
                case 16: goto L34;
                case 17: goto L34;
                default: goto L32;
            }
        L32:
            r3 = r1
            goto L37
        L34:
            r3 = r0
            goto L37
        L36:
            r3 = r4
        L37:
            int r2 = r2 + 1
            goto L1a
        L3a:
            if (r3 == 0) goto L44
            if (r3 == r4) goto L43
            boolean r6 = r6.a()
            return r6
        L43:
            return r0
        L44:
            return r4
        L45:
            defpackage.m23.h()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gv.d(java.lang.CharSequence, int):boolean");
    }

    public void e() {
        this.b = false;
    }

    public void f(char c) {
        y75 y75Var = (y75) this.c;
        y75Var.e(y75Var.b, 1);
        char[] cArr = (char[]) y75Var.c;
        int i = y75Var.b;
        y75Var.b = i + 1;
        cArr[i] = c;
    }

    public void g(String str) {
        byte b;
        str.getClass();
        y75 y75Var = (y75) this.c;
        y75Var.e(y75Var.b, str.length() + 2);
        char[] cArr = (char[]) y75Var.c;
        int i = y75Var.b;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = yr3.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    y75Var.e(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = yr3.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) y75Var.c)[i4] = cCharAt;
                        i4 = i6;
                    } else {
                        if (b == 1) {
                            String str2 = yr3.a[cCharAt];
                            str2.getClass();
                            y75Var.e(i4, str2.length());
                            str2.getChars(0, str2.length(), (char[]) y75Var.c, i4);
                            int length3 = str2.length() + i4;
                            y75Var.b = length3;
                            i4 = length3;
                        } else {
                            char[] cArr2 = (char[]) y75Var.c;
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = (char) b;
                            i4 += 2;
                            y75Var.b = i4;
                        }
                    }
                }
                y75Var.e(i4, 1);
                ((char[]) y75Var.c)[i4] = '\"';
                y75Var.b = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        y75Var.b = i3 + 1;
    }

    public void h() {
    }

    public void i() {
    }

    public void j(pm5 pm5Var) {
        if (this.b) {
            z65.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((v24) this.c).a(new co(pm5Var, dx2.a), new tk3(10));
        } catch (Throwable unused) {
            z65.h("BillingLogger", "logging failed.");
        }
    }

    public hm5 k(long j, String str) {
        Long lValueOf = Long.valueOf(j);
        Object obj = hm5.g;
        return new hm5(this, str, lValueOf, 0);
    }

    public hm5 l(String str, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Object obj = hm5.g;
        return new hm5(this, str, boolValueOf, 1);
    }

    public hm5 m(String str, String str2) {
        Object obj = hm5.g;
        return new hm5(this, str, str2, 3);
    }

    public String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder("MediaRouteProviderDescriptor{ routes=");
                List list = (List) this.c;
                sb.append(Arrays.toString(list.toArray()));
                sb.append(", isValid=");
                int size = list.size();
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= size) {
                        z = true;
                    } else {
                        l62 l62Var = (l62) list.get(i);
                        if (l62Var != null && l62Var.e()) {
                            i++;
                        }
                    }
                }
                return s82.u(sb, z, " }");
            default:
                return super.toString();
        }
    }

    public gv(Uri uri, boolean z, boolean z2) {
        this.a = 6;
        this.c = uri;
        this.b = z;
    }

    public gv(y75 y75Var) {
        this.a = 1;
        this.c = y75Var;
        this.b = true;
    }

    public /* synthetic */ gv(int i) {
        this.a = i;
    }

    public gv(ju0 ju0Var, boolean z) {
        this.a = 4;
        this.a = 4;
        this.c = ju0Var;
        this.b = z;
    }

    public gv(BottomSheetBehavior bottomSheetBehavior, boolean z) {
        this.a = 0;
        this.c = bottomSheetBehavior;
        this.b = z;
    }
}
