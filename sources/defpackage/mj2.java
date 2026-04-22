package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.tombayley.outputchooser.OpOutputChooserLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mj2 implements oj2 {
    public static s42 J;
    public FrameLayout A;
    public CardView B;
    public OpOutputChooserLayout C;
    public WindowManager.LayoutParams D;
    public final ni E;
    public final c F;
    public final lj2 G;
    public final cj2 H;
    public ju I;
    public final MyAccessibilityService a;
    public final WindowManager b;
    public final o14 c;
    public final ku d;
    public final WifiManager e;
    public final AudioManager f;
    public BluetoothAdapter g;
    public ej2 h;
    public iz1 i;
    public final s62 j;
    public final s42 k;
    public final gj2 l;
    public final ArrayList m;
    public qy n;
    public qy o;
    public qy p;
    public BluetoothHeadset q;
    public long r;
    public long s;
    public fj2 t;
    public final String u;
    public final String v;
    public int w;
    public int x;
    public int y;
    public int z;

    public mj2(MyAccessibilityService myAccessibilityService, s42 s42Var) {
        dz1 dz1Var;
        y62 y62Var;
        this.a = myAccessibilityService;
        Object systemService = myAccessibilityService.getSystemService("window");
        systemService.getClass();
        this.b = (WindowManager) systemService;
        synchronized (dz1.d) {
            synchronized (dz1.class) {
                try {
                    BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                    if (dz1.e == null && defaultAdapter != null) {
                        dz1.e = new dz1(defaultAdapter);
                    }
                    dz1Var = dz1.e;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        o14 o14Var = dz1Var == null ? null : new o14(dz1Var, myAccessibilityService);
        this.c = o14Var;
        HandlerThread handlerThread = new HandlerThread("MediaOutputBg", 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        looper.getClass();
        this.d = new ku(looper, o14Var);
        Object systemService2 = myAccessibilityService.getApplicationContext().getSystemService("wifi");
        systemService2.getClass();
        this.e = (WifiManager) systemService2;
        Object systemService3 = myAccessibilityService.getSystemService("audio");
        systemService3.getClass();
        this.f = (AudioManager) systemService3;
        ArrayList<String> arrayList = new ArrayList<>();
        if (!arrayList.contains("android.media.intent.category.REMOTE_PLAYBACK")) {
            arrayList.add("android.media.intent.category.REMOTE_PLAYBACK");
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", arrayList);
        this.j = new s62(bundle, arrayList);
        y62.a();
        if (y62.c == null) {
            y62.c = new za1(myAccessibilityService.getApplicationContext());
        }
        ArrayList arrayList2 = y62.c.g;
        int size = arrayList2.size();
        while (true) {
            size--;
            if (size < 0) {
                y62Var = new y62(myAccessibilityService);
                arrayList2.add(new WeakReference(y62Var));
                break;
            } else {
                y62Var = (y62) ((WeakReference) arrayList2.get(size)).get();
                if (y62Var == null) {
                    arrayList2.remove(size);
                } else if (y62Var.a == myAccessibilityService) {
                    break;
                }
            }
        }
        int i = 1;
        this.k = new s42(i, y62Var);
        this.l = new gj2(this);
        this.m = new ArrayList();
        this.u = this.a.getString(R.string.quick_settings_footer_audio_speaker);
        this.v = this.a.getString(R.string.quick_settings_footer_audio_headset);
        ni niVar = new ni(5, this);
        this.E = niVar;
        this.F = new c(3, this);
        this.G = new lj2(this);
        this.H = new cj2(this, i);
        this.I = new ju();
        J = s42Var;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.media.STREAM_DEVICES_CHANGED_ACTION");
        int i2 = Build.VERSION.SDK_INT;
        MyAccessibilityService myAccessibilityService2 = this.a;
        if (i2 >= 33) {
            myAccessibilityService2.registerReceiver(niVar, intentFilter, 2);
        } else {
            myAccessibilityService2.registerReceiver(niVar, intentFilter);
        }
        ju juVar = this.I;
        juVar.getClass();
        juVar.b = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(final boolean r12) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.a(boolean):void");
    }

    public final void b() {
        l35 l35Var;
        o14 o14Var = this.c;
        ku kuVar = this.d;
        J = null;
        FrameLayout frameLayout = this.A;
        if (frameLayout == null) {
            um1.w("outputChooserFrame");
            throw null;
        }
        if (frameLayout.getParent() != null) {
            WindowManager windowManager = this.b;
            FrameLayout frameLayout2 = this.A;
            if (frameLayout2 == null) {
                um1.w("outputChooserFrame");
                throw null;
            }
            windowManager.removeView(frameLayout2);
        }
        ju juVar = this.I;
        if (juVar != null) {
            juVar.b = null;
        }
        if (juVar != null) {
            juVar.removeCallbacksAndMessages(null);
        }
        this.I = null;
        try {
            this.a.unregisterReceiver(this.E);
        } catch (IllegalArgumentException unused) {
        }
        lj2 lj2Var = this.G;
        kuVar.getClass();
        lj2Var.getClass();
        kuVar.c.obtainMessage(4, lj2Var).sendToTarget();
        kuVar.b.removeCallbacksAndMessages(null);
        kuVar.c.removeCallbacksAndMessages(null);
        kuVar.d.clear();
        kuVar.e.clear();
        if (o14Var != null && (l35Var = (l35) o14Var.d) != null) {
            ej2 ej2Var = this.h;
            synchronized (((ArrayList) l35Var.e)) {
                ((ArrayList) l35Var.e).remove(ej2Var);
            }
        }
        if (o14Var != null) {
            o14 o14Var2 = (o14) o14Var.c;
            ((ArrayList) ((xg0) o14Var2.e).c).clear();
            ((ArrayList) o14Var2.d).clear();
            l35 l35Var2 = (l35) o14Var.d;
            Context context = (Context) l35Var2.f;
            try {
                context.unregisterReceiver((ni) l35Var2.d);
            } catch (IllegalArgumentException unused2) {
            }
            try {
                context.unregisterReceiver((ni) l35Var2.h);
            } catch (IllegalArgumentException unused3) {
            }
            ((ArrayList) l35Var2.e).clear();
            ((HashMap) l35Var2.g).clear();
            ((dz1) o14Var.b).getClass();
            iz1 iz1Var = (iz1) o14Var.e;
            iz1Var.p.clear();
            iz1Var.q.clear();
        }
        this.k.r(this.l);
        this.m.clear();
    }

    public final String c(boolean z, boolean z2) {
        MyAccessibilityService myAccessibilityService = this.a;
        String string = myAccessibilityService.getString(R.string.output_none_found_service_off, Arrays.copyOf(new Object[]{(z && z2) ? myAccessibilityService.getString(R.string.output_service_bt_wifi) : z ? myAccessibilityService.getString(R.string.output_service_wifi) : myAccessibilityService.getString(R.string.output_service_bt)}, 1));
        string.getClass();
        return string;
    }

    public final boolean d(int i, int i2) {
        return (this.f.getDevicesForStream(i) & i2) != 0;
    }

    public final void e(pj2 pj2Var) {
        if ((pj2Var != null ? pj2Var.h : null) == null) {
            Log.i("OpOutputChooserDialog", "onDetailItemClick / item == null || item.tag == null");
            return;
        }
        if (SystemClock.uptimeMillis() - this.r < 500) {
            ju juVar = this.I;
            juVar.getClass();
            juVar.removeMessages(3);
            ju juVar2 = this.I;
            juVar2.getClass();
            ju juVar3 = this.I;
            juVar3.getClass();
            juVar2.sendMessageAtTime(juVar3.obtainMessage(3, 0, 0, pj2Var), this.r + 500);
            return;
        }
        this.r = SystemClock.uptimeMillis();
        Log.i("OpOutputChooserDialog", "onDetailItemClick:" + pj2Var.b + " tag:" + pj2Var.h);
        this.p = null;
        int i = pj2Var.b;
        if (i == 3) {
            Comparable comparable = pj2Var.h;
            comparable.getClass();
            qy qyVar = (qy) comparable;
            if (qyVar.i() == 0) {
                this.p = qyVar;
                if (qyVar.d()) {
                    qyVar.m = SystemClock.elapsedRealtime();
                    qyVar.b();
                }
            } else {
                this.n = qyVar;
                f(qyVar);
            }
        } else if (i == 4) {
            Object obj = pj2Var.h;
            obj.getClass();
            x62 x62Var = (x62) obj;
            if (x62Var.g) {
                y62.a();
                y62.b().g(x62Var, 3, true);
            }
        } else if (i == 1 || i == 2) {
            f(null);
            this.n = null;
        }
        Log.d("OpOutputChooserDialog", "onDetailItemClick mPreSelectDevice:" + this.n + " mPaddingActiveDevice:" + this.p);
    }

    public final void f(qy qyVar) {
        boolean zI;
        boolean zH;
        boolean zH2;
        if (this.i == null || this.o == qyVar) {
            return;
        }
        this.o = qyVar;
        Log.i("OpOutputChooserDialog", "setActiveBluetoothDevice:" + qyVar);
        if (qyVar != null) {
            s42 s42Var = J;
            iz1 iz1Var = qyVar.b;
            d dVar = iz1Var.f;
            if (dVar != null && qyVar.k(dVar) == 2) {
                try {
                    zH2 = dVar.h(qyVar.e);
                } catch (NoSuchMethodError e) {
                    if (s42Var != null) {
                        s42.d(e);
                    }
                    zH2 = false;
                }
                if (zH2) {
                    Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: A2DP active device=" + qyVar);
                }
            }
            he1 he1Var = iz1Var.h;
            if (he1Var != null) {
                if (qyVar.k(he1Var) == 2) {
                    try {
                        zH = he1Var.h(qyVar.e);
                    } catch (NoSuchMethodError e2) {
                        if (s42Var != null) {
                            s42.d(e2);
                        }
                        zH = false;
                    } catch (SecurityException e3) {
                        if (s42Var != null) {
                            s42.d(e3);
                        }
                        zH = false;
                    }
                    if (zH) {
                        Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: Headset active device=" + qyVar);
                    }
                }
            }
            je1 je1Var = iz1Var.n;
            if (je1Var != null) {
                if (qyVar.k(je1Var) == 2) {
                    try {
                        zI = je1Var.i(qyVar.e);
                    } catch (NoSuchMethodError e4) {
                        if (s42Var != null) {
                            s42.d(e4);
                        }
                        zI = false;
                    }
                    if (zI) {
                        Log.i("CachedBluetoothDevice", "OnPreferenceClickListener: Hearing Aid active device=" + qyVar);
                    }
                }
            }
        } else {
            try {
                iz1 iz1Var2 = this.i;
                iz1Var2.getClass();
                d dVar2 = iz1Var2.f;
                if (dVar2 != null) {
                    dVar2.h(null);
                }
            } catch (NoSuchMethodError e5) {
                if (J != null) {
                    s42.d(e5);
                }
            } catch (SecurityException e6) {
                if (J != null) {
                    s42.d(e6);
                }
            }
            try {
                iz1 iz1Var3 = this.i;
                iz1Var3.getClass();
                he1 he1Var2 = iz1Var3.h;
                if (he1Var2 != null) {
                    he1Var2.h(null);
                }
            } catch (NoSuchMethodError e7) {
                if (J != null) {
                    s42.d(e7);
                }
            } catch (SecurityException e8) {
                if (J != null) {
                    s42.d(e8);
                }
            }
            try {
                iz1 iz1Var4 = this.i;
                iz1Var4.getClass();
                je1 je1Var2 = iz1Var4.n;
                if (je1Var2 != null) {
                    je1Var2.i(null);
                }
            } catch (NoSuchMethodError e9) {
                if (J != null) {
                    s42.d(e9);
                }
            }
        }
        BluetoothHeadset bluetoothHeadset = this.q;
        if (bluetoothHeadset != null) {
            if ((qyVar != null ? qyVar.e : null) != null && bluetoothHeadset.isAudioConnected(qyVar.e)) {
                return;
            }
            try {
                BluetoothHeadset bluetoothHeadset2 = this.q;
                bluetoothHeadset2.getClass();
                bluetoothHeadset2.connect(qyVar != null ? qyVar.e : null);
            } catch (SecurityException e10) {
                if (J != null) {
                    s42.d(e10);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02ac A[PHI: r1 r7 r9
      0x02ac: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v0 java.lang.String), (r1v35 java.lang.String) binds: [B:10:0x0048, B:23:0x0067, B:198:0x02ac] A[DONT_GENERATE, DONT_INLINE]
      0x02ac: PHI (r7v5 boolean) = (r7v4 boolean), (r7v4 boolean), (r7v27 boolean) binds: [B:10:0x0048, B:23:0x0067, B:198:0x02ac] A[DONT_GENERATE, DONT_INLINE]
      0x02ac: PHI (r9v2 boolean) = (r9v1 boolean), (r9v1 boolean), (r9v8 boolean) binds: [B:10:0x0048, B:23:0x0067, B:198:0x02ac] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(boolean r26) {
        /*
            Method dump skipped, instruction units count: 1147
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj2.g(boolean):void");
    }
}
