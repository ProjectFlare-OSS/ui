package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qi extends ei implements w72, LayoutInflater.Factory2 {
    public static final ul3 g0 = new ul3(0);
    public static final int[] h0 = {R.attr.windowBackground};
    public static final boolean i0 = !"robolectric".equals(Build.FINGERPRINT);
    public TextView A;
    public View B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public pi[] K;
    public pi L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public Configuration Q;
    public final int R;
    public int S;
    public int T;
    public boolean U;
    public mi V;
    public mi W;
    public boolean X;
    public int Y;
    public boolean a0;
    public Rect b0;
    public Rect c0;
    public gk d0;
    public OnBackInvokedDispatcher e0;
    public OnBackInvokedCallback f0;
    public final Object j;
    public final Context k;
    public Window l;
    public li m;
    public ud4 n;
    public su3 o;
    public CharSequence p;
    public ActionBarOverlayLayout q;
    public wa1 r;
    public te2 s;
    public c5 t;
    public ActionBarContextView u;
    public PopupWindow v;
    public fi w;
    public boolean y;
    public ViewGroup z;
    public mb4 x = null;
    public final fi Z = new fi(this, 0);

    public qi(Context context, Window window, xh xhVar, Object obj) {
        vh vhVar = null;
        this.R = -100;
        this.k = context;
        this.j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof vh)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        vhVar = (vh) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (vhVar != null) {
                this.R = ((qi) vhVar.o()).R;
            }
        }
        if (this.R == -100) {
            String name = this.j.getClass().getName();
            ul3 ul3Var = g0;
            Integer num = (Integer) ul3Var.get(name);
            if (num != null) {
                this.R = num.intValue();
                ul3Var.remove(this.j.getClass().getName());
            }
        }
        if (window != null) {
            m(window);
        }
        ui.d();
    }

    public static qz1 o(Context context) {
        qz1 qz1Var;
        qz1 qz1Var2;
        if (Build.VERSION.SDK_INT >= 33 || (qz1Var = ei.c) == null) {
            return null;
        }
        rz1 rz1Var = qz1Var.a;
        qz1 qz1VarB = ii.b(context.getApplicationContext().getResources().getConfiguration());
        if (rz1Var.a.isEmpty()) {
            qz1Var2 = qz1.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < qz1VarB.a.a.size() + rz1Var.a.size()) {
                Locale locale = i < rz1Var.a.size() ? rz1Var.a.get(i) : qz1VarB.a.a.get(i - rz1Var.a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            qz1Var2 = new qz1(new rz1(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return qz1Var2.a.a.isEmpty() ? qz1VarB : qz1Var2;
    }

    public static Configuration s(Context context, int i, qz1 qz1Var, Configuration configuration, boolean z) {
        int i2 = i != 1 ? i != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (qz1Var != null) {
            ii.d(configuration2, qz1Var);
        }
        return configuration2;
    }

    public final void A(int i) {
        this.Y = (1 << i) | this.Y;
        if (this.X) {
            return;
        }
        View decorView = this.l.getDecorView();
        WeakHashMap weakHashMap = s94.a;
        decorView.postOnAnimation(this.Z);
        this.X = true;
    }

    public final int B(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            xw.p("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.W == null) {
                            this.W = new mi(this, context);
                        }
                        return this.W.g();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return x(context).g();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean C() {
        ml0 ml0Var;
        u04 u04Var;
        boolean z = this.M;
        this.M = false;
        pi piVarY = y(0);
        if (!piVarY.m) {
            c5 c5Var = this.t;
            if (c5Var != null) {
                c5Var.a();
                return true;
            }
            z();
            ud4 ud4Var = this.n;
            if (ud4Var == null || (ml0Var = ud4Var.e) == null || (u04Var = ((z04) ml0Var).a.L) == null || u04Var.b == null) {
                return false;
            }
            u04 u04Var2 = ((z04) ml0Var).a.L;
            b82 b82Var = u04Var2 == null ? null : u04Var2.b;
            if (b82Var != null) {
                b82Var.collapseActionView();
            }
        } else if (!z) {
            r(piVarY, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0176, code lost:
    
        if (r2.f.getCount() > 0) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(defpackage.pi r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi.D(pi, android.view.KeyEvent):void");
    }

    public final boolean E(pi piVar, int i, KeyEvent keyEvent) {
        y72 y72Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((piVar.k || F(piVar, keyEvent)) && (y72Var = piVar.h) != null) {
            return y72Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean F(defpackage.pi r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi.F(pi, android.view.KeyEvent):boolean");
    }

    public final void G() {
        if (this.y) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void H() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.e0 != null && (y(0).m || this.t != null)) {
                z = true;
            }
            if (z && this.f0 == null) {
                this.f0 = ki.b(this.e0, this);
            } else {
                if (z || (onBackInvokedCallback = this.f0) == null) {
                    return;
                }
                ki.c(this.e0, onBackInvokedCallback);
                this.f0 = null;
            }
        }
    }

    @Override // defpackage.ei
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof qi) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // defpackage.w72
    public final boolean b(y72 y72Var, MenuItem menuItem) {
        pi piVar;
        Window.Callback callback = this.l.getCallback();
        if (callback != null && !this.P) {
            y72 y72VarK = y72Var.k();
            pi[] piVarArr = this.K;
            int length = piVarArr != null ? piVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    piVar = piVarArr[i];
                    if (piVar != null && piVar.h == y72VarK) {
                        break;
                    }
                    i++;
                } else {
                    piVar = null;
                    break;
                }
            }
            if (piVar != null) {
                return callback.onMenuItemSelected(piVar.a, menuItem);
            }
        }
        return false;
    }

    @Override // defpackage.ei
    public final void d() {
        String strA;
        this.N = true;
        l(false, true);
        w();
        Object obj = this.j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strA = z34.A(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strA = null;
            }
            if (strA != null) {
                ud4 ud4Var = this.n;
                if (ud4Var == null) {
                    this.a0 = true;
                } else {
                    ud4Var.d(true);
                }
            }
            synchronized (ei.h) {
                ei.f(this);
                ei.g.add(new WeakReference(this));
            }
        }
        this.Q = new Configuration(this.k.getResources().getConfiguration());
        this.O = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // defpackage.ei
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = defpackage.ei.h
            monitor-enter(r0)
            defpackage.ei.f(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
        L11:
            boolean r0 = r3.X
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.l
            android.view.View r0 = r0.getDecorView()
            fi r1 = r3.Z
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.P = r0
            int r0 = r3.R
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            ul3 r0 = defpackage.qi.g0
            java.lang.Object r1 = r3.j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.R
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            ul3 r0 = defpackage.qi.g0
            java.lang.Object r1 = r3.j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            mi r0 = r3.V
            if (r0 == 0) goto L63
            r0.c()
        L63:
            mi r3 = r3.W
            if (r3 == 0) goto L6a
            r3.c()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi.e():void");
    }

    @Override // defpackage.ei
    public final boolean g(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.I && i == 108) {
            return false;
        }
        if (this.E && i == 1) {
            this.E = false;
        }
        if (i == 1) {
            G();
            this.I = true;
            return true;
        }
        if (i == 2) {
            G();
            this.C = true;
            return true;
        }
        if (i == 5) {
            G();
            this.D = true;
            return true;
        }
        if (i == 10) {
            G();
            this.G = true;
            return true;
        }
        if (i == 108) {
            G();
            this.E = true;
            return true;
        }
        if (i != 109) {
            return this.l.requestFeature(i);
        }
        G();
        this.F = true;
        return true;
    }

    @Override // defpackage.ei
    public final void h(int i) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.z.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.k).inflate(i, viewGroup);
        this.m.a(this.l.getCallback());
    }

    @Override // defpackage.ei
    public final void i(View view) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.z.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.m.a(this.l.getCallback());
    }

    @Override // defpackage.ei
    public final void j(View view, ViewGroup.LayoutParams layoutParams) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.z.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.m.a(this.l.getCallback());
    }

    @Override // defpackage.ei
    public final void k(CharSequence charSequence) {
        this.p = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.q;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        ud4 ud4Var = this.n;
        if (ud4Var == null) {
            TextView textView = this.A;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        z04 z04Var = (z04) ud4Var.e;
        if (z04Var.g) {
            return;
        }
        Toolbar toolbar = z04Var.a;
        z04Var.h = charSequence;
        if ((z04Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (z04Var.g) {
                s94.o(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l(boolean r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi.l(boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(android.view.Window r8) {
        /*
            r7 = this;
            java.lang.String r0 = "AppCompat has already installed itself into the Window"
            android.view.Window r1 = r7.l
            if (r1 != 0) goto L7e
            android.view.Window$Callback r1 = r8.getCallback()
            boolean r2 = r1 instanceof defpackage.li
            if (r2 != 0) goto L7a
            li r0 = new li
            r0.<init>(r7, r1)
            r7.m = r0
            r8.setCallback(r0)
            android.content.Context r0 = r7.k
            int[] r1 = defpackage.qi.h0
            r2 = 0
            android.content.res.TypedArray r1 = r0.obtainStyledAttributes(r2, r1)
            r3 = 0
            boolean r4 = r1.hasValue(r3)
            if (r4 == 0) goto L3f
            int r3 = r1.getResourceId(r3, r3)
            if (r3 == 0) goto L3f
            ui r4 = defpackage.ui.a()
            monitor-enter(r4)
            t63 r5 = r4.a     // Catch: java.lang.Throwable -> L3c
            r6 = 1
            android.graphics.drawable.Drawable r0 = r5.e(r0, r3, r6)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)
            goto L40
        L3c:
            r7 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r7
        L3f:
            r0 = r2
        L40:
            if (r0 == 0) goto L45
            r8.setBackgroundDrawable(r0)
        L45:
            r1.recycle()
            r7.l = r8
            int r8 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r8 < r0) goto L79
            android.window.OnBackInvokedDispatcher r8 = r7.e0
            if (r8 != 0) goto L79
            java.lang.Object r0 = r7.j
            if (r8 == 0) goto L61
            android.window.OnBackInvokedCallback r1 = r7.f0
            if (r1 == 0) goto L61
            defpackage.ki.c(r8, r1)
            r7.f0 = r2
        L61:
            boolean r8 = r0 instanceof android.app.Activity
            if (r8 == 0) goto L74
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r8 = r0.getWindow()
            if (r8 == 0) goto L74
            android.window.OnBackInvokedDispatcher r8 = defpackage.ki.a(r0)
            r7.e0 = r8
            goto L76
        L74:
            r7.e0 = r2
        L76:
            r7.H()
        L79:
            return
        L7a:
            defpackage.xw.p(r0)
            return
        L7e:
            defpackage.xw.p(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi.m(android.view.Window):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.j() != false) goto L20;
     */
    @Override // defpackage.w72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(defpackage.y72 r6) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi.n(y72):void");
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        gk gkVar;
        Context de0Var;
        View appCompatRatingBar;
        View view2 = null;
        if (this.d0 == null) {
            int[] iArr = w03.j;
            Context context2 = this.k;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.d0 = new gk();
            } else {
                try {
                    this.d0 = (gk) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.d0 = new gk();
                }
            }
        }
        gkVar = this.d0;
        int i = l84.a;
        gkVar.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, w03.z, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        de0Var = (resourceId == 0 || ((context instanceof de0) && ((de0) context).a == resourceId)) ? context : new de0(context, resourceId);
        str.getClass();
        switch (str) {
            case "RatingBar":
                appCompatRatingBar = new AppCompatRatingBar(de0Var, attributeSet);
                break;
            case "CheckedTextView":
                appCompatRatingBar = new yh(de0Var, attributeSet);
                break;
            case "MultiAutoCompleteTextView":
                appCompatRatingBar = new zi(de0Var, attributeSet);
                break;
            case "TextView":
                appCompatRatingBar = gkVar.e(de0Var, attributeSet);
                break;
            case "ImageButton":
                appCompatRatingBar = new yi(de0Var, attributeSet, com.tombayley.volumepanel.R.attr.imageButtonStyle);
                break;
            case "SeekBar":
                appCompatRatingBar = new dj(de0Var, attributeSet);
                break;
            case "Spinner":
                appCompatRatingBar = new AppCompatSpinner(de0Var, attributeSet);
                break;
            case "RadioButton":
                appCompatRatingBar = gkVar.d(de0Var, attributeSet);
                break;
            case "ToggleButton":
                appCompatRatingBar = new ek(de0Var, attributeSet);
                break;
            case "ImageView":
                appCompatRatingBar = new AppCompatImageView(de0Var, attributeSet);
                break;
            case "AutoCompleteTextView":
                appCompatRatingBar = gkVar.a(de0Var, attributeSet);
                break;
            case "CheckBox":
                appCompatRatingBar = gkVar.c(de0Var, attributeSet);
                break;
            case "EditText":
                appCompatRatingBar = new wi(de0Var, attributeSet, com.tombayley.volumepanel.R.attr.editTextStyle);
                break;
            case "Button":
                appCompatRatingBar = gkVar.b(de0Var, attributeSet);
                break;
            default:
                appCompatRatingBar = null;
                break;
        }
        if (appCompatRatingBar == null && context != de0Var) {
            Object[] objArr = gkVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = de0Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = gk.g;
                        if (i2 < 3) {
                            View viewF = gkVar.f(de0Var, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = gkVar.f(de0Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            appCompatRatingBar = view2;
        }
        if (appCompatRatingBar != null) {
            Context context3 = appCompatRatingBar.getContext();
            if ((context3 instanceof ContextWrapper) && appCompatRatingBar.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, gk.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    appCompatRatingBar.setOnClickListener(new fk(appCompatRatingBar, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = de0Var.obtainStyledAttributes(attributeSet, gk.d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = s94.a;
                    new f94(com.tombayley.volumepanel.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).g(appCompatRatingBar, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = de0Var.obtainStyledAttributes(attributeSet, gk.e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    s94.o(appCompatRatingBar, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = de0Var.obtainStyledAttributes(attributeSet, gk.f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = s94.a;
                    new f94(com.tombayley.volumepanel.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).g(appCompatRatingBar, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return appCompatRatingBar;
    }

    public final void p(int i, pi piVar, y72 y72Var) {
        if (y72Var == null) {
            if (piVar == null && i >= 0) {
                pi[] piVarArr = this.K;
                if (i < piVarArr.length) {
                    piVar = piVarArr[i];
                }
            }
            if (piVar != null) {
                y72Var = piVar.h;
            }
        }
        if ((piVar == null || piVar.m) && !this.P) {
            li liVar = this.m;
            Window.Callback callback = this.l.getCallback();
            liVar.getClass();
            try {
                liVar.d = true;
                callback.onPanelClosed(i, y72Var);
            } finally {
                liVar.d = false;
            }
        }
    }

    public final void q(y72 y72Var) {
        y4 y4Var;
        if (this.J) {
            return;
        }
        this.J = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.q;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((z04) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (y4Var = actionMenuView.t) != null) {
            y4Var.f();
            v4 v4Var = y4Var.t;
            if (v4Var != null && v4Var.b()) {
                v4Var.j.dismiss();
            }
        }
        Window.Callback callback = this.l.getCallback();
        if (callback != null && !this.P) {
            callback.onPanelClosed(108, y72Var);
        }
        this.J = false;
    }

    public final void r(pi piVar, boolean z) {
        oi oiVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        y4 y4Var;
        if (z && piVar.a == 0 && (actionBarOverlayLayout = this.q) != null) {
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((z04) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (y4Var = actionMenuView.t) != null && y4Var.j()) {
                q(piVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager != null && piVar.m && (oiVar = piVar.e) != null) {
            windowManager.removeView(oiVar);
            if (z) {
                p(piVar.a, piVar, null);
            }
        }
        piVar.k = false;
        piVar.l = false;
        piVar.m = false;
        piVar.f = null;
        piVar.n = true;
        if (this.L == piVar) {
            this.L = null;
        }
        if (piVar.a == 0) {
            H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi.t(android.view.KeyEvent):boolean");
    }

    public final void u(int i) {
        pi piVarY = y(i);
        if (piVarY.h != null) {
            Bundle bundle = new Bundle();
            piVarY.h.t(bundle);
            if (bundle.size() > 0) {
                piVarY.p = bundle;
            }
            piVarY.h.w();
            piVarY.h.clear();
        }
        piVarY.o = true;
        piVarY.n = true;
        if ((i == 108 || i == 0) && this.q != null) {
            pi piVarY2 = y(0);
            piVarY2.k = false;
            F(piVarY2, null);
        }
    }

    public final void v() {
        ViewGroup viewGroup;
        if (this.y) {
            return;
        }
        Context context = this.k;
        int[] iArr = w03.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            xw.p("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            g(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            g(10);
        }
        this.H = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        w();
        this.l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.I) {
            viewGroup = this.G ? (ViewGroup) layoutInflaterFrom.inflate(com.tombayley.volumepanel.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.tombayley.volumepanel.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.H) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.tombayley.volumepanel.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.F = false;
            this.E = false;
        } else if (this.E) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.tombayley.volumepanel.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new de0(context, typedValue.resourceId) : context).inflate(com.tombayley.volumepanel.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(com.tombayley.volumepanel.R.id.decor_content_parent);
            this.q = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.l.getCallback());
            if (this.F) {
                this.q.j(109);
            }
            if (this.C) {
                this.q.j(2);
            }
            if (this.D) {
                this.q.j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.E);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.F);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.H);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.G);
            sb.append(", windowNoTitle: ");
            xw.l(s82.u(sb, this.I, " }"));
            return;
        }
        ye2 ye2Var = new ye2(4, this);
        WeakHashMap weakHashMap = s94.a;
        j94.l(viewGroup, ye2Var);
        if (this.q == null) {
            this.A = (TextView) viewGroup.findViewById(com.tombayley.volumepanel.R.id.title);
        }
        boolean z = tb4.a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.tombayley.volumepanel.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new b93(7, this));
        this.z = viewGroup;
        Object obj = this.j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.p;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.q;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                ud4 ud4Var = this.n;
                if (ud4Var != null) {
                    z04 z04Var = (z04) ud4Var.e;
                    if (!z04Var.g) {
                        Toolbar toolbar = z04Var.a;
                        z04Var.h = title;
                        if ((z04Var.b & 8) != 0) {
                            toolbar.setTitle(title);
                            if (z04Var.g) {
                                s94.o(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.A;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.z.findViewById(R.id.content);
        View decorView = this.l.getDecorView();
        contentFrameLayout2.g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.y = true;
        pi piVarY = y(0);
        if (this.P || piVarY.h != null) {
            return;
        }
        A(108);
    }

    public final void w() {
        if (this.l == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                m(((Activity) obj).getWindow());
            }
        }
        if (this.l != null) {
            return;
        }
        xw.p("We have not been given a Window");
    }

    public final f3 x(Context context) {
        if (this.V == null) {
            if (x24.e == null) {
                Context applicationContext = context.getApplicationContext();
                x24.e = new x24(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.V = new mi(this, x24.e);
        }
        return this.V;
    }

    public final pi y(int i) {
        pi[] piVarArr = this.K;
        if (piVarArr == null || piVarArr.length <= i) {
            pi[] piVarArr2 = new pi[i + 1];
            if (piVarArr != null) {
                System.arraycopy(piVarArr, 0, piVarArr2, 0, piVarArr.length);
            }
            this.K = piVarArr2;
            piVarArr = piVarArr2;
        }
        pi piVar = piVarArr[i];
        if (piVar != null) {
            return piVar;
        }
        pi piVar2 = new pi();
        piVar2.a = i;
        piVar2.n = false;
        piVarArr[i] = piVar2;
        return piVar2;
    }

    public final void z() {
        v();
        if (this.E && this.n == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                this.n = new ud4((Activity) obj, this.F);
            } else if (obj instanceof Dialog) {
                this.n = new ud4((Dialog) obj);
            }
            ud4 ud4Var = this.n;
            if (ud4Var != null) {
                ud4Var.d(this.a0);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
