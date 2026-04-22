package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xa extends Handler {
    public final /* synthetic */ int a = 0;
    public WeakReference b;

    public xa(g43 g43Var) {
        this.b = new WeakReference(g43Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        n62 n62Var;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.b.get(), message.what);
                    break;
                } else if (i == 1) {
                    ((DialogInterface) message.obj).dismiss();
                    break;
                }
                break;
            default:
                g43 g43Var = (g43) this.b.get();
                if (g43Var != null) {
                    SparseArray sparseArray = g43Var.h;
                    m43 m43Var = g43Var.i;
                    ArrayList arrayList = m43Var.k;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle bundlePeekData = message.peekData();
                    int i5 = 0;
                    h43 h43Var = null;
                    h43 h43Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == g43Var.g) {
                                g43Var.g = 0;
                                if (m43Var.n == g43Var) {
                                    m43Var.k();
                                }
                            }
                            if (((j43) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                j43.a(null, null);
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (g43Var.f == 0 && i3 == g43Var.g && i4 >= 1) {
                                    g43Var.g = 0;
                                    g43Var.f = i4;
                                    gv gvVarB = gv.b(bundle);
                                    if (m43Var.n == g43Var) {
                                        m43Var.f(gvVarB);
                                    }
                                    if (m43Var.n == g43Var) {
                                        m43Var.o = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((h43) arrayList.get(i5)).b(m43Var.n);
                                            i5++;
                                        }
                                        m62 m62Var = m43Var.e;
                                        if (m62Var != null) {
                                            g43 g43Var2 = m43Var.n;
                                            int i6 = g43Var2.d;
                                            g43Var2.d = i6 + 1;
                                            g43Var2.b(10, i6, 0, m62Var.a, null);
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                j43 j43Var = (j43) sparseArray.get(i3);
                                if (j43Var != null) {
                                    sparseArray.remove(i3);
                                    j43Var.b(bundle2);
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = bundlePeekData != null ? bundlePeekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((j43) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    j43.a(string, bundle3);
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (g43Var.f != 0) {
                                    gv gvVarB2 = gv.b(bundle4);
                                    if (m43Var.n == g43Var) {
                                        m43Var.f(gvVarB2);
                                    }
                                }
                            }
                            break;
                        case 6:
                            if (!(obj instanceof Bundle)) {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                            } else {
                                Bundle bundle5 = (Bundle) obj;
                                j43 j43Var2 = (j43) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    j43Var2.getClass();
                                    j43.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                } else {
                                    sparseArray.remove(i3);
                                    j43Var2.b(bundle5);
                                }
                            }
                            break;
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (g43Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    l62 l62Var = bundle7 != null ? new l62(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            n62Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            l62 l62Var2 = bundle9 != null ? new l62(bundle9) : null;
                                            int i8 = bundle8.getInt("selectionState", 1);
                                            bundle8.getBoolean("isUnselectable", false);
                                            bundle8.getBoolean("isGroupable", false);
                                            bundle8.getBoolean("isTransferable", false);
                                            n62Var = new n62(l62Var2, i8);
                                        }
                                        arrayList2.add(n62Var);
                                    }
                                    if (m43Var.n == g43Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                h43 h43Var3 = (h43) obj3;
                                                if (h43Var3.a() == i4) {
                                                    h43Var2 = h43Var3;
                                                }
                                            }
                                        }
                                        if (h43Var2 instanceof k43) {
                                            ((k43) h43Var2).j(l62Var, arrayList2);
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (m43Var.n == g43Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        h43 h43Var4 = (h43) obj4;
                                        if (h43Var4.a() == i4) {
                                            h43Var = h43Var4;
                                        }
                                    }
                                }
                                g7 g7Var = m43Var.p;
                                if (g7Var != null && (h43Var instanceof p62)) {
                                    p62 p62Var = (p62) h43Var;
                                    za1 za1Var = (za1) ((m00) g7Var.b).c;
                                    if (za1Var.d == p62Var) {
                                        za1Var.g(za1Var.c(), 2, true);
                                    }
                                }
                                if (h43Var != null) {
                                    arrayList.remove(h43Var);
                                    h43Var.c();
                                    m43Var.l();
                                }
                            }
                            break;
                    }
                    int i9 = m43.q;
                }
                break;
        }
    }

    public /* synthetic */ xa() {
    }
}
