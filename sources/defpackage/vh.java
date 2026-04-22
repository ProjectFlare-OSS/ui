package defpackage;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vh extends z61 implements xh {
    public qi z;

    public vh() {
        ((oc3) this.d.c).c("androidx:appcompat", new th(this));
        f(new uh(this));
    }

    @Override // defpackage.n80, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        qi qiVar = (qi) o();
        qiVar.v();
        ((ViewGroup) qiVar.z.findViewById(R.id.content)).addView(view, layoutParams);
        qiVar.m.a(qiVar.l.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void attachBaseContext(android.content.Context r10) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh.attachBaseContext(android.content.Context):void");
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        p();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // defpackage.m80, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        p();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        qi qiVar = (qi) o();
        qiVar.v();
        return qiVar.l.findViewById(i);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        qi qiVar = (qi) o();
        if (qiVar.o == null) {
            qiVar.z();
            ud4 ud4Var = qiVar.n;
            qiVar.o = new su3(ud4Var != null ? ud4Var.b() : qiVar.k);
        }
        return qiVar.o;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i = l84.a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        qi qiVar = (qi) o();
        if (qiVar.n != null) {
            qiVar.z();
            qiVar.n.getClass();
            qiVar.A(0);
        }
    }

    public final ei o() {
        if (this.z == null) {
            di diVar = ei.a;
            this.z = new qi(this, null, this, this);
        }
        return this.z;
    }

    @Override // defpackage.n80, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        qi qiVar = (qi) o();
        if (qiVar.E && qiVar.y) {
            qiVar.z();
            ud4 ud4Var = qiVar.n;
            if (ud4Var != null) {
                ud4Var.e(ud4Var.a.getResources().getBoolean(com.tombayley.volumepanel.R.bool.abc_action_bar_embed_tabs));
            }
        }
        ui uiVarA = ui.a();
        Context context = qiVar.k;
        synchronized (uiVarA) {
            t63 t63Var = uiVarA.a;
            synchronized (t63Var) {
                p02 p02Var = (p02) t63Var.b.get(context);
                if (p02Var != null) {
                    p02Var.a();
                }
            }
        }
        qiVar.Q = new Configuration(qiVar.k.getResources().getConfiguration());
        qiVar.l(false, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // defpackage.z61, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o().e();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.z61, defpackage.n80, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        ud4 ud4VarP = p();
        if (menuItem.getItemId() != 16908332 || ud4VarP == null || (((z04) ud4VarP.e).b & 4) == 0) {
            return false;
        }
        return q();
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((qi) o()).v();
    }

    @Override // defpackage.z61, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        qi qiVar = (qi) o();
        qiVar.z();
        ud4 ud4Var = qiVar.n;
        if (ud4Var != null) {
            ud4Var.t = true;
        }
    }

    @Override // defpackage.z61, android.app.Activity
    public final void onStart() {
        super.onStart();
        ((qi) o()).l(true, false);
    }

    @Override // defpackage.z61, android.app.Activity
    public final void onStop() {
        super.onStop();
        qi qiVar = (qi) o();
        qiVar.z();
        ud4 ud4Var = qiVar.n;
        if (ud4Var != null) {
            ud4Var.t = false;
            nb4 nb4Var = ud4Var.s;
            if (nb4Var != null) {
                nb4Var.a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        o().k(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        p();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    public final ud4 p() {
        qi qiVar = (qi) o();
        qiVar.z();
        return qiVar.n;
    }

    public boolean q() {
        Intent intentY = z34.y(this);
        if (intentY == null) {
            return false;
        }
        if (!shouldUpRecreateTask(intentY)) {
            navigateUpTo(intentY);
            return true;
        }
        ArrayList arrayList = new ArrayList();
        Intent intentY2 = z34.y(this);
        if (intentY2 == null) {
            intentY2 = z34.y(this);
        }
        if (intentY2 != null) {
            ComponentName component = intentY2.getComponent();
            if (component == null) {
                component = intentY2.resolveActivity(getPackageManager());
            }
            int size = arrayList.size();
            try {
                Intent intentZ = z34.z(this, component);
                while (intentZ != null) {
                    arrayList.add(size, intentZ);
                    intentZ = z34.z(this, intentZ.getComponent());
                }
                arrayList.add(intentY2);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e);
            }
        }
        if (arrayList.isEmpty()) {
            xw.p("No intents added to TaskStackBuilder; cannot startActivities");
            return false;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        startActivities(intentArr, null);
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // defpackage.n80, android.app.Activity
    public final void setContentView(int i) {
        k();
        o().h(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((qi) o()).S = i;
    }

    @Override // defpackage.n80, android.app.Activity
    public void setContentView(View view) {
        k();
        o().i(view);
    }

    @Override // defpackage.n80, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        o().j(view, layoutParams);
    }
}
