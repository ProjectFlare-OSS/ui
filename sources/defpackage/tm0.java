package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tm0 {
    public final ViewGroup a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d = false;
    public boolean e = false;

    public tm0(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static tm0 f(ViewGroup viewGroup, u11 u11Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof tm0) {
            return (tm0) tag;
        }
        u11Var.getClass();
        tm0 tm0Var = new tm0(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, tm0Var);
        return tm0Var;
    }

    public final void a(int i, int i2, w71 w71Var) {
        synchronized (this.b) {
            try {
                uz uzVar = new uz();
                kp3 kp3VarD = d(w71Var.c);
                if (kp3VarD != null) {
                    kp3VarD.c(i, i2);
                    return;
                }
                kp3 kp3Var = new kp3(i, i2, w71Var, uzVar);
                this.b.add(kp3Var);
                boolean z = false;
                kp3Var.d.add(new t91(10, this, kp3Var, z));
                kp3Var.d.add(new q85(12, this, kp3Var, z));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ArrayList arrayList, boolean z) {
        boolean z2;
        int i;
        ViewGroup viewGroup;
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size();
        kp3 kp3Var = null;
        kp3 kp3Var2 = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            kp3 kp3Var3 = (kp3) obj;
            int iD = s82.d(kp3Var3.c.E);
            int iQ = nm4.q(kp3Var3.a);
            if (iQ != 0) {
                if (iQ != 1) {
                    if (iQ == 2 || iQ == 3) {
                    }
                } else if (iD != 2) {
                    kp3Var2 = kp3Var3;
                }
            }
            if (iD == 2 && kp3Var == null) {
                kp3Var = kp3Var3;
            }
        }
        if (m71.H(2)) {
            Log.v("FragmentManager", "Executing operations from " + kp3Var + " to " + kp3Var2);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList(arrayList2);
        w61 w61Var = ((kp3) arrayList2.get(arrayList2.size() - 1)).c;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            u61 u61Var = ((kp3) obj2).c.H;
            u61 u61Var2 = w61Var.H;
            u61Var.b = u61Var2.b;
            u61Var.c = u61Var2.c;
            u61Var.d = u61Var2.d;
            u61Var.e = u61Var2.e;
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            kp3 kp3Var4 = (kp3) obj3;
            uz uzVar = new uz();
            kp3Var4.d();
            HashSet hashSet = kp3Var4.e;
            hashSet.add(uzVar);
            rm0 rm0Var = new rm0(kp3Var4, uzVar);
            rm0Var.d = false;
            rm0Var.c = z;
            arrayList3.add(rm0Var);
            uz uzVar2 = new uz();
            kp3Var4.d();
            hashSet.add(uzVar2);
            boolean z3 = !z ? kp3Var4 != kp3Var2 : kp3Var4 != kp3Var;
            sm0 sm0Var = new sm0(kp3Var4, uzVar2);
            int i5 = kp3Var4.a;
            w61 w61Var2 = kp3Var4.c;
            if (i5 == 2) {
                if (z) {
                    u61 u61Var3 = w61Var2.H;
                } else {
                    w61Var2.getClass();
                }
                if (z) {
                    u61 u61Var4 = w61Var2.H;
                } else {
                    u61 u61Var5 = w61Var2.H;
                }
            } else if (z) {
                u61 u61Var6 = w61Var2.H;
            } else {
                w61Var2.getClass();
            }
            if (z3) {
                if (z) {
                    u61 u61Var7 = w61Var2.H;
                } else {
                    w61Var2.getClass();
                }
            }
            arrayList4.add(sm0Var);
            kp3Var4.d.add(new q85(this, arrayList5, kp3Var4));
            arrayList2 = arrayList;
        }
        HashMap map = new HashMap();
        int size4 = arrayList4.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList4.get(i6);
            i6++;
            kp3 kp3Var5 = (kp3) ((sm0) obj4).a;
            if (s82.d(kp3Var5.c.E) != kp3Var5.a) {
            }
        }
        int size5 = arrayList4.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj5 = arrayList4.get(i7);
            i7++;
            sm0 sm0Var2 = (sm0) obj5;
            map.put((kp3) sm0Var2.a, Boolean.FALSE);
            sm0Var2.d();
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        ViewGroup viewGroup2 = this.a;
        Context context = viewGroup2.getContext();
        ArrayList arrayList6 = new ArrayList();
        int size6 = arrayList3.size();
        boolean z4 = false;
        int i8 = 0;
        while (i8 < size6) {
            Object obj6 = arrayList3.get(i8);
            int i9 = i8 + 1;
            rm0 rm0Var2 = (rm0) obj6;
            boolean z5 = zContainsValue;
            kp3 kp3Var6 = (kp3) rm0Var2.a;
            ArrayList arrayList7 = arrayList3;
            int iD2 = s82.d(kp3Var6.c.E);
            int i10 = kp3Var6.a;
            int i11 = size6;
            if (iD2 == i10 || !(iD2 == 2 || i10 == 2)) {
                z2 = z4;
                i = i9;
                viewGroup = viewGroup2;
                rm0Var2.d();
                size6 = i11;
                zContainsValue = z5;
                viewGroup2 = viewGroup;
                arrayList3 = arrayList7;
                i8 = i;
                z4 = z2;
            } else {
                xg0 xg0VarN = rm0Var2.n(context);
                if (xg0VarN == null) {
                    rm0Var2.d();
                } else {
                    Animator animator = (Animator) xg0VarN.c;
                    if (animator == null) {
                        arrayList6.add(rm0Var2);
                    } else {
                        kp3 kp3Var7 = (kp3) rm0Var2.a;
                        w61 w61Var3 = kp3Var7.c;
                        z2 = z4;
                        i = i9;
                        if (Boolean.TRUE.equals(map.get(kp3Var7))) {
                            if (m71.H(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + w61Var3 + " as this Fragment was involved in a Transition.");
                            }
                            rm0Var2.d();
                            viewGroup = viewGroup2;
                            size6 = i11;
                            zContainsValue = z5;
                            viewGroup2 = viewGroup;
                            arrayList3 = arrayList7;
                            i8 = i;
                            z4 = z2;
                        } else {
                            boolean z6 = kp3Var7.a == 3;
                            if (z6) {
                                arrayList5.remove(kp3Var7);
                            }
                            View view = w61Var3.E;
                            viewGroup2.startViewTransition(view);
                            ViewGroup viewGroup3 = viewGroup2;
                            animator.addListener(new pm0(viewGroup3, view, z6, kp3Var7, rm0Var2));
                            animator.setTarget(view);
                            animator.start();
                            if (m71.H(2)) {
                                Log.v("FragmentManager", "Animator from operation " + kp3Var7 + " has started.");
                            }
                            ((uz) rm0Var2.b).a(new xg0(4, animator, kp3Var7));
                            size6 = i11;
                            zContainsValue = z5;
                            viewGroup2 = viewGroup3;
                            arrayList3 = arrayList7;
                            i8 = i;
                            z4 = true;
                        }
                    }
                }
                z2 = z4;
                i = i9;
                viewGroup = viewGroup2;
                size6 = i11;
                zContainsValue = z5;
                viewGroup2 = viewGroup;
                arrayList3 = arrayList7;
                i8 = i;
                z4 = z2;
            }
        }
        boolean z7 = zContainsValue;
        boolean z8 = z4;
        ViewGroup viewGroup4 = viewGroup2;
        int size7 = arrayList6.size();
        int i12 = 0;
        while (i12 < size7) {
            Object obj7 = arrayList6.get(i12);
            i12++;
            rm0 rm0Var3 = (rm0) obj7;
            kp3 kp3Var8 = (kp3) rm0Var3.a;
            w61 w61Var4 = kp3Var8.c;
            if (z7) {
                if (m71.H(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + w61Var4 + " as Animations cannot run alongside Transitions.");
                }
                rm0Var3.d();
            } else if (z8) {
                if (m71.H(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + w61Var4 + " as Animations cannot run alongside Animators.");
                }
                rm0Var3.d();
            } else {
                View view2 = w61Var4.E;
                xg0 xg0VarN2 = rm0Var3.n(context);
                xg0VarN2.getClass();
                Animation animation = (Animation) xg0VarN2.b;
                animation.getClass();
                int i13 = size7;
                if (kp3Var8.a != 1) {
                    view2.startAnimation(animation);
                    rm0Var3.d();
                } else {
                    viewGroup4.startViewTransition(view2);
                    a71 a71Var = new a71(animation, viewGroup4, view2);
                    a71Var.setAnimationListener(new qm0(kp3Var8, viewGroup4, view2, rm0Var3));
                    view2.startAnimation(a71Var);
                    if (m71.H(2)) {
                        Log.v("FragmentManager", "Animation from operation " + kp3Var8 + " has started.");
                    }
                }
                ViewGroup viewGroup5 = viewGroup4;
                ((uz) rm0Var3.b).a(new o14(view2, viewGroup5, rm0Var3, kp3Var8, 9));
                size7 = i13;
                viewGroup4 = viewGroup5;
            }
        }
        int size8 = arrayList5.size();
        int i14 = 0;
        while (i14 < size8) {
            Object obj8 = arrayList5.get(i14);
            i14++;
            kp3 kp3Var9 = (kp3) obj8;
            s82.a(kp3Var9.c.E, kp3Var9.a);
        }
        arrayList5.clear();
        if (m71.H(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + kp3Var + " to " + kp3Var2);
        }
    }

    public final void c() {
        if (this.e) {
            return;
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = s94.a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.c);
                    this.c.clear();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        kp3 kp3Var = (kp3) obj;
                        if (m71.H(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + kp3Var);
                        }
                        kp3Var.a();
                        if (!kp3Var.g) {
                            this.c.add(kp3Var);
                        }
                    }
                    g();
                    ArrayList arrayList2 = new ArrayList(this.b);
                    this.b.clear();
                    this.c.addAll(arrayList2);
                    if (m71.H(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ((kp3) obj2).d();
                    }
                    b(arrayList2, this.d);
                    this.d = false;
                    if (m71.H(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final kp3 d(w61 w61Var) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kp3 kp3Var = (kp3) obj;
            w61 w61Var2 = kp3Var.c;
            w61Var2.getClass();
            if (w61Var2 == w61Var && !kp3Var.f) {
                return kp3Var;
            }
        }
        return null;
    }

    public final void e() {
        String str;
        String str2;
        if (m71.H(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = s94.a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.b) {
            try {
                g();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((kp3) obj).d();
                }
                ArrayList arrayList2 = new ArrayList(this.c);
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    kp3 kp3Var = (kp3) obj2;
                    if (m71.H(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (zIsAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(kp3Var);
                        Log.v("FragmentManager", sb.toString());
                    }
                    kp3Var.a();
                }
                ArrayList arrayList3 = new ArrayList(this.b);
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    kp3 kp3Var2 = (kp3) obj3;
                    if (m71.H(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (zIsAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(kp3Var2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    kp3Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kp3 kp3Var = (kp3) obj;
            if (kp3Var.b == 2) {
                kp3Var.c(s82.c(kp3Var.c.Y().getVisibility()), 1);
            }
        }
    }
}
