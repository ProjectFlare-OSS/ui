package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.dropdowntipslist.DropDownList;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.extensions.SwitcherXLayout;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.views.ThumbPreview;
import com.tombayley.volumepanel.app.ui.views.ColorPickerView;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ui.multiwave.MultiWaveHeader;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o14 implements dp, tz, wy0 {
    public static o14 f;
    public static o14 g;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public o14(dz1 dz1Var, MyAccessibilityService myAccessibilityService) {
        this.a = 19;
        this.b = dz1Var;
        Context applicationContext = myAccessibilityService.getApplicationContext();
        applicationContext.getClass();
        o14 o14Var = new o14(applicationContext, this);
        this.c = o14Var;
        dz1Var.getClass();
        l35 l35Var = new l35();
        l35Var.a = dz1Var;
        l35Var.b = o14Var;
        IntentFilter intentFilter = new IntentFilter();
        l35Var.c = intentFilter;
        int i = 1;
        ni niVar = new ni(i, l35Var);
        l35Var.d = niVar;
        l35Var.e = new ArrayList();
        l35Var.h = new ni(i, l35Var);
        l35Var.i = new IntentFilter();
        l35Var.g = new HashMap();
        l35Var.f = applicationContext;
        l35Var.a("android.bluetooth.adapter.action.STATE_CHANGED", new lu(l35Var, 2));
        l35Var.a("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED", new lu(l35Var, 7));
        l35Var.a("android.bluetooth.adapter.action.DISCOVERY_STARTED", new ou(l35Var, true));
        int i2 = 0;
        l35Var.a("android.bluetooth.adapter.action.DISCOVERY_FINISHED", new ou(l35Var, false));
        l35Var.a("android.bluetooth.device.action.FOUND", new mu(l35Var));
        int i3 = 8;
        l35Var.a("android.bluetooth.device.action.NAME_CHANGED", new lu(l35Var, i3));
        l35Var.a("android.bluetooth.device.action.ALIAS_CHANGED", new lu(l35Var, i3));
        l35Var.a("android.bluetooth.device.action.BOND_STATE_CHANGED", new lu(l35Var, 5));
        l35Var.a("android.bluetooth.device.action.CLASS_CHANGED", new lu(l35Var, 6));
        l35Var.a("android.bluetooth.device.action.UUID", new lu(l35Var, 9));
        l35Var.a("android.bluetooth.device.action.BATTERY_LEVEL_CHANGED", new lu(l35Var, 4));
        l35Var.a("android.bluetooth.a2dp.profile.action.ACTIVE_DEVICE_CHANGED", new lu(l35Var, i));
        l35Var.a("android.bluetooth.headset.profile.action.ACTIVE_DEVICE_CHANGED", new lu(l35Var, i));
        l35Var.a("android.bluetooth.hearingaid.profile.action.ACTIVE_DEVICE_CHANGED", new lu(l35Var, i));
        int i4 = 3;
        l35Var.a("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED", new lu(l35Var, i4));
        l35Var.a("android.intent.action.PHONE_STATE", new lu(l35Var, i4));
        l35Var.a("android.bluetooth.device.action.ACL_CONNECTED", new lu(l35Var, i2));
        l35Var.a("android.bluetooth.device.action.ACL_DISCONNECTED", new lu(l35Var, i2));
        l35Var.p(niVar, intentFilter);
        this.d = l35Var;
        iz1 iz1Var = new iz1(applicationContext, dz1Var, o14Var, l35Var);
        this.e = iz1Var;
        iz1Var.d();
        l35Var.o();
    }

    public static o14 A() {
        if (g == null) {
            g = new o14(27);
        }
        return g;
    }

    public static synchronized o14 B(Context context, x24 x24Var) {
        try {
            if (f == null) {
                o14 o14Var = new o14(0, false);
                Context applicationContext = context.getApplicationContext();
                o14Var.b = new us(applicationContext, x24Var);
                o14Var.c = new vs(applicationContext, x24Var);
                o14Var.d = new ef2(applicationContext, x24Var);
                o14Var.e = new sr3(applicationContext, x24Var);
                f = o14Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    public static o14 g(View view) {
        int i = R.id.premium_btn;
        MaterialButton materialButton = (MaterialButton) jg0.l(view, R.id.premium_btn);
        if (materialButton != null) {
            i = R.id.title;
            AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(view, R.id.title);
            if (appCompatTextView != null) {
                i = R.id.video_ad_btn;
                MaterialButton materialButton2 = (MaterialButton) jg0.l(view, R.id.video_ad_btn);
                if (materialButton2 != null) {
                    return new o14((LinearLayout) view, materialButton, appCompatTextView, materialButton2, 28);
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public boolean C(hs hsVar) {
        xn3 xn3Var = (xn3) this.d;
        return (xn3Var == null || hsVar == null || xn3Var.a.get() != hsVar) ? false : true;
    }

    public void D(w71 w71Var) {
        w61 w61Var = w71Var.c;
        String str = w61Var.e;
        HashMap map = (HashMap) this.c;
        if (map.get(str) != null) {
            return;
        }
        map.put(w61Var.e, w71Var);
        if (m71.H(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + w61Var);
        }
    }

    public void E(w71 w71Var) {
        w61 w61Var = w71Var.c;
        if (w61Var.A) {
            ((q71) this.e).e(w61Var);
        }
        if (((w71) ((HashMap) this.c).put(w61Var.e, null)) != null && m71.H(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + w61Var);
        }
    }

    public boolean F(c5 c5Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(w(c5Var), new f82((Context) this.c, (tu3) menuItem));
    }

    public boolean G(c5 c5Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        ou3 ou3VarW = w(c5Var);
        ul3 ul3Var = (ul3) this.e;
        Menu r82Var = (Menu) ul3Var.get(menu);
        if (r82Var == null) {
            r82Var = new r82((Context) this.c, (y72) menu);
            ul3Var.put(menu, r82Var);
        }
        return callback.onCreateActionMode(ou3VarW, r82Var);
    }

    public void H(hs hsVar) {
        synchronized (this.b) {
            try {
                if (C(hsVar)) {
                    xn3 xn3Var = (xn3) this.d;
                    if (!xn3Var.c) {
                        xn3Var.c = true;
                        ((Handler) this.c).removeCallbacksAndMessages(xn3Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void I() {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o14.I():void");
    }

    public void J(hs hsVar) {
        synchronized (this.b) {
            try {
                if (C(hsVar)) {
                    xn3 xn3Var = (xn3) this.d;
                    if (xn3Var.c) {
                        xn3Var.c = false;
                        L(xn3Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object K(defpackage.ge0 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.jb3
            if (r0 == 0) goto L13
            r0 = r9
            jb3 r0 = (defpackage.jb3) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            jb3 r0 = new jb3
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            y44 r4 = defpackage.y44.a
            r5 = 0
            lf0 r6 = defpackage.lf0.a
            if (r1 == 0) goto L43
            if (r1 == r3) goto L39
            if (r1 != r2) goto L33
            yc2 r8 = r0.u
            o14 r0 = r0.t
            defpackage.wx4.L(r9)     // Catch: java.lang.Throwable -> L31
            goto L7f
        L31:
            r9 = move-exception
            goto L8e
        L33:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r8)
            return r5
        L39:
            yc2 r8 = r0.u
            o14 r1 = r0.t
            defpackage.wx4.L(r9)
            r9 = r8
            r8 = r1
            goto L62
        L43:
            defpackage.wx4.L(r9)
            java.lang.Object r9 = r8.c
            q70 r9 = (defpackage.q70) r9
            boolean r9 = r9.K()
            if (r9 == 0) goto L51
            return r4
        L51:
            java.lang.Object r9 = r8.b
            ad2 r9 = (defpackage.ad2) r9
            r0.t = r8
            r0.u = r9
            r0.x = r3
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r6) goto L62
            goto L7c
        L62:
            java.lang.Object r1 = r8.c     // Catch: java.lang.Throwable -> L8a
            q70 r1 = (defpackage.q70) r1     // Catch: java.lang.Throwable -> L8a
            boolean r1 = r1.K()     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto L70
            r9.c(r5)
            return r4
        L70:
            r0.t = r8     // Catch: java.lang.Throwable -> L8a
            r0.u = r9     // Catch: java.lang.Throwable -> L8a
            r0.x = r2     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r0 = r8.r(r0)     // Catch: java.lang.Throwable -> L8a
            if (r0 != r6) goto L7d
        L7c:
            return r6
        L7d:
            r0 = r8
            r8 = r9
        L7f:
            java.lang.Object r9 = r0.c     // Catch: java.lang.Throwable -> L31
            q70 r9 = (defpackage.q70) r9     // Catch: java.lang.Throwable -> L31
            r9.N(r4)     // Catch: java.lang.Throwable -> L31
            r8.c(r5)
            return r4
        L8a:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L8e:
            r8.c(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o14.K(ge0):java.lang.Object");
    }

    public void L(xn3 xn3Var) {
        Handler handler = (Handler) this.c;
        int i = xn3Var.b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        handler.removeCallbacksAndMessages(xn3Var);
        handler.sendMessageDelayed(Message.obtain(handler, 0, xn3Var), i);
    }

    public void M() {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xo0) obj).c = false;
        }
        LinearLayout linearLayout = (LinearLayout) this.c;
        if (linearLayout == null) {
            um1.w("listView");
            throw null;
        }
        p1 p1Var = new p1(3, linearLayout);
        while (p1Var.hasNext()) {
            View view = (View) p1Var.next();
            view.getClass();
            ((mo2) view).setRewardedBadgeVisible(false);
        }
    }

    public void N() {
        this.c = 12;
    }

    public void O(int i) {
        if (i != 12 && i != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i)));
        }
        this.c = Integer.valueOf(i);
    }

    public void P(int i) {
        switch (this.a) {
            case 3:
                if (i != 16 && i != 24 && i != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
                }
                this.b = Integer.valueOf(i);
                return;
            default:
                if (i != 16 && i != 24 && i != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
                }
                this.b = Integer.valueOf(i);
                return;
        }
    }

    public void Q() {
        switch (this.a) {
            case 3:
                this.d = 16;
                break;
            default:
                this.d = 16;
                break;
        }
    }

    public void R() {
        xn3 xn3Var = (xn3) this.e;
        if (xn3Var != null) {
            this.d = xn3Var;
            this.e = null;
            hs hsVar = (hs) xn3Var.a.get();
            if (hsVar == null) {
                this.d = null;
            } else {
                Handler handler = ks.x;
                handler.sendMessage(handler.obtainMessage(0, hsVar.a));
            }
        }
    }

    public void a(ArrayList arrayList) {
        if (arrayList == null) {
            xw.l("filters must not be null");
            return;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IntentFilter intentFilter = (IntentFilter) obj;
            if (intentFilter != null) {
                ArrayList arrayList2 = (ArrayList) this.d;
                if (!arrayList2.contains(intentFilter)) {
                    arrayList2.add(intentFilter);
                }
            }
        }
    }

    public qy b(BluetoothDevice bluetoothDevice) {
        qy qyVar;
        Context context = (Context) this.b;
        iz1 iz1Var = (iz1) ((o14) this.c).e;
        bluetoothDevice.getClass();
        qy qyVar2 = new qy(context, iz1Var, bluetoothDevice);
        xg0 xg0Var = (xg0) this.e;
        xg0Var.getClass();
        BluetoothDevice bluetoothDevice2 = qyVar2.e;
        je1 je1Var = ((iz1) ((o14) xg0Var.b).e).n;
        long jH = je1Var != null ? je1Var.h(bluetoothDevice2) : 0L;
        if (jH != 0) {
            qyVar2.f = jH;
        }
        synchronized (this) {
            xg0 xg0Var2 = (xg0) this.e;
            xg0Var2.getClass();
            long j = qyVar2.f;
            ArrayList arrayList = (ArrayList) xg0Var2.c;
            int size = arrayList.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    qyVar = (qy) arrayList.get(size);
                    if (qyVar.f == j) {
                        break;
                    }
                    if (i < 0) {
                        break;
                    }
                    size = i;
                }
                qyVar = null;
            } else {
                qyVar = null;
            }
            if (!(j != 0) || qyVar == null) {
                ((ArrayList) this.d).add(qyVar2);
                ((l35) ((o14) this.c).d).c(qyVar2);
            } else {
                qyVar.q = qyVar2;
            }
        }
        return qyVar2;
    }

    public void c(w61 w61Var) {
        if (((ArrayList) this.b).contains(w61Var)) {
            zz0.s(w61Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(w61Var);
        }
        w61Var.k = true;
    }

    public void d(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            ArrayList arrayList2 = (ArrayList) this.c;
            if (TextUtils.isEmpty(str)) {
                xw.l("groupMemberId must not be empty");
                return;
            } else if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
        }
    }

    public void e(de2 de2Var) {
        if (((LinkedHashSet) this.e).add(de2Var)) {
            ((ee2) this.c).a(this, de2Var, -1);
        }
    }

    public void f(bi2 bi2Var, int i) {
        if (i != 1 && i != 0) {
            xw.o(pk4.k(i, "Unsupported priority value: "));
        } else if (((LinkedHashSet) this.e).add(bi2Var)) {
            ((ee2) this.c).a(this, bi2Var, i);
        }
    }

    @Override // defpackage.zy2
    public Object get() {
        return new q11((a11) ((u3) this.b).a, (xh3) ((zy2) this.c).get(), (ye0) ((zy2) this.d).get(), (vh3) ((yy2) this.e).get());
    }

    public p8 h() throws GeneralSecurityException {
        gj2 gj2Var;
        my myVarB;
        w8 w8Var = (w8) this.b;
        if (w8Var == null) {
            ki4.s("Cannot build without parameters");
            return null;
        }
        gj2 gj2Var2 = (gj2) this.c;
        if (gj2Var2 == null || (gj2Var = (gj2) this.d) == null) {
            ki4.s("Cannot build without key material");
            return null;
        }
        if (w8Var.a != ((my) gj2Var2.a).a.length) {
            ki4.s("AES key size mismatch");
            return null;
        }
        if (w8Var.b != ((my) gj2Var.a).a.length) {
            ki4.s("HMAC key size mismatch");
            return null;
        }
        if (w8Var.a() && ((Integer) this.e) == null) {
            ki4.s("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((w8) this.b).a() && ((Integer) this.e) != null) {
            ki4.s("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        v8 v8Var = ((w8) this.b).e;
        if (v8Var == v8.e) {
            myVarB = pl2.a;
        } else if (v8Var == v8.d) {
            myVarB = pl2.a(((Integer) this.e).intValue());
        } else {
            if (v8Var != v8.c) {
                m23.q(((w8) this.b).e, "Unknown AesCtrHmacAeadParameters.Variant: ");
                return null;
            }
            myVarB = pl2.b(((Integer) this.e).intValue());
        }
        return new p8((w8) this.b, (gj2) this.c, (gj2) this.d, myVarB, (Integer) this.e);
    }

    public o9 i() {
        Integer num = (Integer) this.b;
        if (num == null) {
            ki4.s("Key size is not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            ki4.s("IV size is not set");
            return null;
        }
        if (((n9) this.e) == null) {
            ki4.s("Variant is not set");
            return null;
        }
        if (((Integer) this.d) != null) {
            return new o9(num.intValue(), ((Integer) this.c).intValue(), ((Integer) this.d).intValue(), (n9) this.e);
        }
        ki4.s("Tag size is not set");
        return null;
    }

    public z9 j() {
        Integer num = (Integer) this.b;
        if (num == null) {
            ki4.s("Key size is not set");
            return null;
        }
        if (((g8) this.e) == null) {
            ki4.s("Variant is not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            ki4.s("IV size is not set");
            return null;
        }
        if (((Integer) this.d) != null) {
            return new z9(num.intValue(), ((Integer) this.c).intValue(), ((Integer) this.d).intValue(), (g8) this.e);
        }
        ki4.s("Tag size is not set");
        return null;
    }

    public us0 k() {
        g8 g8Var = g8.l;
        u8 u8Var = (u8) this.b;
        if (u8Var == null) {
            ki4.s("signature encoding is not set");
            return null;
        }
        ts0 ts0Var = (ts0) this.c;
        if (ts0Var == null) {
            ki4.s("EC curve type is not set");
            return null;
        }
        g8 g8Var2 = (g8) this.d;
        if (g8Var2 == null) {
            ki4.s("hash type is not set");
            return null;
        }
        v8 v8Var = (v8) this.e;
        if (v8Var == null) {
            ki4.s("variant is not set");
            return null;
        }
        if (ts0Var == ts0.c && g8Var2 != g8.j) {
            ki4.s("NIST_P256 requires SHA256");
            return null;
        }
        if (ts0Var == ts0.d && g8Var2 != g8.k && g8Var2 != g8Var) {
            ki4.s("NIST_P384 requires SHA384 or SHA512");
            return null;
        }
        if (ts0Var != ts0.e || g8Var2 == g8Var) {
            return new us0(u8Var, ts0Var, g8Var2, v8Var);
        }
        ki4.s("NIST_P521 requires SHA512");
        return null;
    }

    public qf1 l() {
        Integer num = (Integer) this.b;
        if (num == null) {
            ki4.s("key size is not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            ki4.s("tag size is not set");
            return null;
        }
        if (((of1) this.d) == null) {
            ki4.s("hash type is not set");
            return null;
        }
        if (((pf1) this.e) == null) {
            ki4.s("variant is not set");
            return null;
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.b));
        }
        Integer num2 = (Integer) this.c;
        int iIntValue = num2.intValue();
        of1 of1Var = (of1) this.d;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (of1Var == of1.b) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (of1Var == of1.c) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (of1Var == of1.d) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (of1Var == of1.e) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (of1Var != of1.f) {
                ki4.s("unknown hash type; must be SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new qf1(((Integer) this.b).intValue(), ((Integer) this.c).intValue(), (pf1) this.e, (of1) this.d);
    }

    public l62 m() {
        Bundle bundle = (Bundle) this.b;
        bundle.putParcelableArrayList("controlFilters", new ArrayList<>((ArrayList) this.d));
        bundle.putStringArrayList("groupMemberIds", new ArrayList<>((ArrayList) this.c));
        bundle.putStringArrayList("allowedPackages", new ArrayList<>((HashSet) this.e));
        return new l62(bundle);
    }

    public String n() {
        String str;
        String strA;
        StringBuilder sb = new StringBuilder(500);
        sb.append("<!DOCTYPE html><html><head><style type=\"text/css\">");
        sb.append((String) this.e);
        sb.append("</style></head><body>");
        jg2 jg2Var = (jg2) this.d;
        if (jg2Var == null) {
            xw.p("no notice(s) set");
            return null;
        }
        ArrayList arrayList = jg2Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ig2 ig2Var = (ig2) obj;
            sb.append("<ul><li>");
            sb.append(ig2Var.a);
            String str2 = ig2Var.b;
            if (str2 != null && str2.length() > 0) {
                pk4.u(sb, " (<a href=\"", str2, "\" target=\"_blank\">", str2);
                sb.append("</a>)");
            }
            sb.append("</li></ul><pre>");
            String str3 = ig2Var.c;
            if (str3 != null) {
                sb.append(str3);
                sb.append("<br/><br/>");
            }
            dh dhVar = ig2Var.d;
            HashMap map = (HashMap) this.c;
            if (dhVar != null) {
                if (!map.containsKey(dhVar)) {
                    Context context = (Context) this.b;
                    if (dhVar.a == null) {
                        switch (dhVar.b) {
                            case 0:
                                strA = dh.a(context, R.raw.asl_20_summary);
                                break;
                            default:
                                strA = dh.a(context, R.raw.mit_summary);
                                break;
                        }
                        dhVar.a = strA;
                    }
                    map.put(dhVar, dhVar.a);
                }
                str = (String) map.get(dhVar);
            } else {
                str = "";
            }
            sb.append(str);
            sb.append("</pre>");
        }
        sb.append("</body></html>");
        return sb.toString();
    }

    public boolean o(xn3 xn3Var, int i) {
        hs hsVar = (hs) xn3Var.a.get();
        if (hsVar == null) {
            return false;
        }
        ((Handler) this.c).removeCallbacksAndMessages(xn3Var);
        Handler handler = ks.x;
        handler.sendMessage(handler.obtainMessage(1, i, 0, hsVar.a));
        return true;
    }

    @Override // defpackage.tz
    public void onCancel() {
        View view = (View) this.b;
        view.clearAnimation();
        ((ViewGroup) this.c).endViewTransition(view);
        ((rm0) this.d).d();
        if (m71.H(2)) {
            Log.v("FragmentManager", "Animation from operation " + ((kp3) this.e) + " has been cancelled.");
        }
    }

    public void p(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            ki4.g("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((ul3) this.c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                p(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public void q(de2 de2Var, ae2 ae2Var) {
        ee2 ee2Var = (ee2) this.c;
        ee2Var.getClass();
        if (ee2Var.g != 0) {
            return;
        }
        di2 di2VarC = ee2Var.c(-1);
        ee2Var.f = di2VarC;
        ee2Var.g = -1;
        ee2Var.h = de2Var;
        if (ae2Var != null) {
            if (di2VarC != null) {
                di2VarC.f.handleOnBackStarted(new qp(ae2Var));
            }
            zq3 zq3Var = ee2Var.a;
            ge2 ge2Var = new ge2(ae2Var);
            zq3Var.getClass();
            zq3Var.j(null, ge2Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object r(defpackage.ge0 r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r0 = r6.e
            gl0 r0 = (defpackage.gl0) r0
            boolean r1 = r7 instanceof defpackage.lk0
            if (r1 == 0) goto L17
            r1 = r7
            lk0 r1 = (defpackage.lk0) r1
            int r2 = r1.w
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.w = r2
            goto L1c
        L17:
            lk0 r1 = new lk0
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.u
            int r2 = r1.w
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            o14 r6 = r1.t
            defpackage.wx4.L(r7)
            goto L61
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r3
        L35:
            o14 r6 = r1.t
            defpackage.wx4.L(r7)
            goto L70
        L3b:
            defpackage.wx4.L(r7)
            java.lang.Object r7 = r6.d
            java.util.List r7 = (java.util.List) r7
            lf0 r2 = defpackage.lf0.a
            if (r7 == 0) goto L64
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L4d
            goto L64
        L4d:
            fm1 r7 = r0.g()
            ok0 r5 = new ok0
            r5.<init>(r0, r6, r3)
            r1.t = r6
            r1.w = r4
            java.lang.Object r7 = r7.c(r5, r1)
            if (r7 != r2) goto L61
            goto L6f
        L61:
            bk0 r7 = (defpackage.bk0) r7
            goto L72
        L64:
            r1.t = r6
            r1.w = r5
            r7 = 0
            java.lang.Object r7 = defpackage.gl0.f(r0, r7, r1)
            if (r7 != r2) goto L70
        L6f:
            return r2
        L70:
            bk0 r7 = (defpackage.bk0) r7
        L72:
            java.lang.Object r6 = r6.e
            gl0 r6 = (defpackage.gl0) r6
            hl0 r6 = r6.h
            r6.b(r7)
            y44 r6 = defpackage.y44.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o14.r(ge0):java.lang.Object");
    }

    public w61 s(String str) {
        w71 w71Var = (w71) ((HashMap) this.c).get(str);
        if (w71Var != null) {
            return w71Var.c;
        }
        return null;
    }

    public synchronized qy t(BluetoothDevice bluetoothDevice) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qy qyVar = (qy) obj;
            if (um1.d(qyVar.e, bluetoothDevice)) {
                return qyVar;
            }
            qy qyVar2 = qyVar.q;
            if (qyVar2 != null && um1.d(qyVar2.e, bluetoothDevice)) {
                return qyVar2;
            }
        }
        return null;
    }

    public w61 u(String str) {
        for (w71 w71Var : ((HashMap) this.c).values()) {
            if (w71Var != null) {
                w61 w61VarU = w71Var.c;
                if (!str.equals(w61VarU.e)) {
                    w61VarU = w61VarU.t.c.u(str);
                }
                if (w61VarU != null) {
                    return w61VarU;
                }
            }
        }
        return null;
    }

    public void v(n13 n13Var) {
        n13Var.b.decrementAndGet();
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        synchronized (this) {
            if (!arrayDeque.remove(n13Var)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        I();
    }

    public ou3 w(c5 c5Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ou3 ou3Var = (ou3) arrayList.get(i);
            if (ou3Var != null && ou3Var.b == c5Var) {
                return ou3Var;
            }
        }
        ou3 ou3Var2 = new ou3((Context) this.c, c5Var);
        arrayList.add(ou3Var2);
        return ou3Var2;
    }

    public ArrayList x() {
        ArrayList arrayList = new ArrayList();
        for (w71 w71Var : ((HashMap) this.c).values()) {
            if (w71Var != null) {
                arrayList.add(w71Var);
            }
        }
        return arrayList;
    }

    public ArrayList y() {
        ArrayList arrayList = new ArrayList();
        for (w71 w71Var : ((HashMap) this.c).values()) {
            if (w71Var != null) {
                arrayList.add(w71Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List z() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public /* synthetic */ o14(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ o14(int i, boolean z) {
        this.a = i;
    }

    public o14(Context context, o14 o14Var) {
        this.a = 6;
        this.b = context;
        this.c = o14Var;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = new xg0(21, o14Var, arrayList);
    }

    public o14(StyleCreatorActivity styleCreatorActivity) {
        this.a = 10;
        this.b = styleCreatorActivity;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = new Handler();
        boolean zH = styleCreatorActivity.A().h();
        arrayList.add(new xo0("slide_fade", new be3(1), false));
        boolean z = !zH;
        arrayList.add(new xo0("slide_bounce", new be3(0), z));
        arrayList.add(new xo0("slide_scale", new be3(2), z));
        arrayList.add(new xo0("slide_scale_bounce", new be3(3), z));
    }

    public o14(kf0 kf0Var, eb ebVar, i5 i5Var) {
        this.a = 26;
        this.b = kf0Var;
        this.c = i5Var;
        int i = 6;
        this.d = nl1.a(Integer.MAX_VALUE, 6, null);
        this.e = new ye2(6);
        ep1 ep1Var = (ep1) kf0Var.j().get(tx.y);
        if (ep1Var != null) {
            ep1Var.M(new xd(i, ebVar, this));
        }
    }

    public o14(int i) {
        this.a = i;
        switch (i) {
            case 14:
                this.c = new ArrayDeque();
                this.d = new ArrayDeque();
                this.e = new ArrayDeque();
                break;
            case 17:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                break;
            case 25:
                this.b = new HashMap();
                this.c = new HashMap();
                this.d = new HashMap();
                this.e = new HashMap();
                break;
            case 27:
                this.b = new Object();
                this.c = new Handler(Looper.getMainLooper(), new em(1, this));
                break;
            default:
                this.b = new ju2(10);
                this.c = new ul3(0);
                this.d = new ArrayList();
                this.e = new HashSet();
                break;
        }
    }

    public o14(ed edVar, ip ipVar) {
        this.a = 5;
        this.b = edVar;
        this.c = ipVar;
        AutofillManager autofillManagerF = k3.f(edVar.getContext().getSystemService(k3.i()));
        if (autofillManagerF != null) {
            this.d = autofillManagerF;
            edVar.setImportantForAutofill(1);
            t3 t3VarW = qg0.w(edVar);
            AutofillId autofillIdF = t3VarW != null ? ep.f(t3VarW.a) : null;
            if (autofillIdF != null) {
                this.e = autofillIdF;
                return;
            }
            throw nm4.g("Required value was null.");
        }
        xw.p("Autofill service could not be located.");
        throw null;
    }

    public o14(Context context) {
        this.a = 23;
        this.c = new HashMap();
        this.b = context;
        this.e = context.getResources().getString(R.string.notices_default_style);
    }

    public o14(LinearLayout linearLayout, AdvancedSeekBarLayout advancedSeekBarLayout, AdvancedSeekBarLayout advancedSeekBarLayout2, AdvancedSeekBarLayout advancedSeekBarLayout3, ColorPickerView colorPickerView, ThumbPreview thumbPreview) {
        this.a = 11;
        this.b = advancedSeekBarLayout;
        this.c = advancedSeekBarLayout2;
        this.d = advancedSeekBarLayout3;
        this.e = colorPickerView;
    }

    public o14(CoordinatorLayout coordinatorLayout, LinearLayout linearLayout, DropDownList dropDownList, ProgressBar progressBar, RecyclerView recyclerView) {
        this.a = 1;
        this.b = linearLayout;
        this.c = dropDownList;
        this.d = progressBar;
        this.e = recyclerView;
    }

    public o14(LinearLayout linearLayout, AdvancedSeekBarLayout advancedSeekBarLayout, AdvancedSeekBarLayout advancedSeekBarLayout2, AdvancedSeekBarLayout advancedSeekBarLayout3, SwitcherXLayout switcherXLayout, CardView cardView, MultiWaveHeader multiWaveHeader) {
        this.a = 12;
        this.b = advancedSeekBarLayout;
        this.c = advancedSeekBarLayout2;
        this.d = advancedSeekBarLayout3;
        this.e = switcherXLayout;
    }

    public o14(vg3 vg3Var) {
        this.a = 25;
        this.b = new HashMap(vg3Var.a);
        this.c = new HashMap(vg3Var.b);
        this.d = new HashMap(vg3Var.c);
        this.e = new HashMap(vg3Var.d);
    }

    public o14(g7 g7Var) {
        this.a = 22;
        this.b = g7Var;
        this.c = new ee2();
        new LinkedHashSet();
        this.d = new LinkedHashSet();
        this.e = new LinkedHashSet();
    }

    public o14(Typeface typeface, n92 n92Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = 21;
        this.e = typeface;
        this.b = n92Var;
        this.d = new o92(UserMetadata.MAX_ATTRIBUTE_SIZE);
        int iA = n92Var.a(6);
        if (iA != 0) {
            int i5 = iA + n92Var.a;
            i = ((ByteBuffer) n92Var.d).getInt(((ByteBuffer) n92Var.d).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i * 2];
        int iA2 = n92Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + n92Var.a;
            i2 = ((ByteBuffer) n92Var.d).getInt(((ByteBuffer) n92Var.d).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            k44 k44Var = new k44(this, i7);
            m92 m92VarB = k44Var.b();
            int iA3 = m92VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) m92VarB.d).getInt(iA3 + m92VarB.a) : 0, (char[]) this.c, i7 * 2);
            m92 m92VarB2 = k44Var.b();
            int iA4 = m92VarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + m92VarB2.a;
                i3 = ((ByteBuffer) m92VarB2.d).getInt(((ByteBuffer) m92VarB2.d).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                o92 o92Var = (o92) this.d;
                m92 m92VarB3 = k44Var.b();
                int iA5 = m92VarB3.a(16);
                if (iA5 != 0) {
                    int i9 = iA5 + m92VarB3.a;
                    i4 = ((ByteBuffer) m92VarB3.d).getInt(((ByteBuffer) m92VarB3.d).getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                o92Var.a(k44Var, 0, i4 - 1);
            } else {
                xw.l("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o14(ExecutorService executorService) {
        this(14);
        this.a = 14;
        executorService.getClass();
        this.b = executorService;
    }

    public o14(Context context, ActionMode.Callback callback) {
        this.a = 29;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new ul3(0);
    }

    public o14(String str, String str2) {
        this.a = 20;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new HashSet();
        Bundle bundle = new Bundle();
        this.b = bundle;
        if (str != null) {
            bundle.putString("id", str);
            if (str2 != null) {
                bundle.putString("name", str2);
                return;
            } else {
                ki4.q("name must not be null");
                throw null;
            }
        }
        ki4.q("id must not be null");
        throw null;
    }

    public o14(l62 l62Var) {
        this.a = 20;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new HashSet();
        this.b = new Bundle(l62Var.a);
        this.c = l62Var.c();
        this.d = l62Var.b();
        this.e = l62Var.a();
    }

    public o14(gl0 gl0Var, List list) {
        this.a = 8;
        this.e = gl0Var;
        this.b = ll0.a();
        this.c = new q70();
        this.d = l50.e0(list);
    }
}
