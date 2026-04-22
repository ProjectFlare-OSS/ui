package defpackage;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xa1 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ za1 c;

    public xa1(za1 za1Var) {
        this.c = za1Var;
    }

    public static void a(t62 t62Var, int i, Object obj) {
        x62 x62Var;
        x62 x62Var2;
        y62 y62Var = t62Var.a;
        gj2 gj2Var = t62Var.b;
        int i2 = 65280 & i;
        if (i2 != 256) {
            if (i2 != 512) {
                if (i2 == 768 && i == 769) {
                    if (obj == null) {
                        gj2Var.getClass();
                        return;
                    } else {
                        ki4.p();
                        return;
                    }
                }
                return;
            }
            switch (i) {
                case 513:
                    gj2Var.getClass();
                    return;
                case 514:
                    gj2Var.getClass();
                    return;
                case 515:
                    gj2Var.getClass();
                    return;
                default:
                    return;
            }
        }
        if (i == 264 || i == 262) {
            ya1 ya1Var = (ya1) obj;
            x62 x62Var3 = ya1Var.b;
            x62Var = ya1Var.a;
            x62Var2 = x62Var3;
        } else {
            if (i == 265 || i == 266) {
                throw s82.n(obj);
            }
            x62Var2 = (x62) obj;
            x62Var = null;
        }
        if (x62Var2 != null) {
            s62 s62Var = t62Var.c;
            if (s62Var == null) {
                xw.l("selector must not be null");
                return;
            }
            y62.a();
            ArrayList arrayList = x62Var2.k;
            if (arrayList != null) {
                s62Var.a();
                if (!s62Var.b.isEmpty()) {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        IntentFilter intentFilter = (IntentFilter) obj2;
                        if (intentFilter != null) {
                            Iterator it = s62Var.b.iterator();
                            while (it.hasNext()) {
                                if (intentFilter.hasCategory((String) it.next())) {
                                    switch (i) {
                                        case 257:
                                            gj2Var.getClass();
                                            ((mj2) gj2Var.a).g(false);
                                            return;
                                        case 258:
                                            gj2Var.getClass();
                                            ((mj2) gj2Var.a).g(false);
                                            return;
                                        case 259:
                                            gj2Var.getClass();
                                            ((mj2) gj2Var.a).g(false);
                                            return;
                                        case 260:
                                            gj2Var.getClass();
                                            return;
                                        case 261:
                                            gj2Var.getClass();
                                            return;
                                        case 262:
                                            gj2Var.getClass();
                                            ((mj2) gj2Var.a).g(false);
                                            return;
                                        case 263:
                                            gj2Var.getClass();
                                            return;
                                        case 264:
                                            gj2Var.getClass();
                                            x62Var.getClass();
                                            ((mj2) gj2Var.a).g(false);
                                            return;
                                        case 265:
                                            gj2Var.getClass();
                                            return;
                                        case 266:
                                            gj2Var.getClass();
                                            return;
                                        default:
                                            return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            y62.b().getClass();
        }
    }

    public final void b(int i, Object obj) {
        obtainMessage(i, obj).sendToTarget();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int iK;
        ArrayList arrayList = this.a;
        za1 za1Var = this.c;
        ArrayList arrayList2 = za1Var.g;
        zs2 zs2Var = za1Var.q;
        int i = message.what;
        Object obj = message.obj;
        if (i == 259) {
            x62 x62Var = za1Var.c;
            if (x62Var == null) {
                xw.p("There is no currently selected route.  The media router has not yet been fully initialized.");
                return;
            } else if (x62Var.c.equals(((x62) obj).c)) {
                za1Var.m(true);
            }
        }
        int i2 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            ya1 ya1Var = (ya1) obj;
            x62 x62Var2 = ya1Var.b;
            if (ya1Var.c) {
                zs2Var.p(x62Var2);
            }
            if (za1Var.s != null) {
                x62Var2.getClass();
                y62.a();
                x62 x62Var3 = y62.b().s;
                if (x62Var3 == null) {
                    xw.p("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                if (x62Var3 == x62Var2 || x62Var2.n == 3 || (TextUtils.equals(((ComponentName) x62Var2.a().b.b).getPackageName(), "android") && x62Var2.d("android.media.intent.category.LIVE_AUDIO") && !x62Var2.d("android.media.intent.category.LIVE_VIDEO"))) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList3.get(i3);
                        i3++;
                        zs2Var.o((x62) obj2);
                    }
                    arrayList3.clear();
                }
            }
        } else if (i != 264) {
            switch (i) {
                case 257:
                    zs2Var.n((x62) obj);
                    break;
                case 258:
                    zs2Var.o((x62) obj);
                    break;
                case 259:
                    x62 x62Var4 = (x62) obj;
                    zs2Var.getClass();
                    if (x62Var4.a() != zs2Var && (iK = zs2Var.k(x62Var4)) >= 0) {
                        zs2.t((ct2) zs2Var.r.get(iK));
                    }
                    break;
            }
        } else {
            ya1 ya1Var2 = (ya1) obj;
            x62 x62Var5 = ya1Var2.b;
            arrayList3.add(x62Var5);
            zs2Var.n(x62Var5);
            if (ya1Var2.c) {
                zs2Var.p(x62Var5);
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    int size3 = arrayList.size();
                    while (i2 < size3) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        a((t62) obj3, i, obj);
                    }
                    arrayList.clear();
                    return;
                }
                y62 y62Var = (y62) ((WeakReference) arrayList2.get(size2)).get();
                if (y62Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(y62Var.b);
                }
            }
        } catch (Throwable th) {
            arrayList.clear();
            throw th;
        }
    }
}
