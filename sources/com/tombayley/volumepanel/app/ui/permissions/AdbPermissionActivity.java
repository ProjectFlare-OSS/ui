package com.tombayley.volumepanel.app.ui.permissions;

import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.views.CopyTextButton;
import com.tombayley.volumepanel.app.ui.views.PermissionStatusTextToggle;
import defpackage.ei4;
import defpackage.f62;
import defpackage.g70;
import defpackage.jg0;
import defpackage.jr2;
import defpackage.ki4;
import defpackage.l35;
import defpackage.m51;
import defpackage.q74;
import defpackage.qf2;
import defpackage.rk3;
import defpackage.t83;
import defpackage.te2;
import defpackage.tq;
import defpackage.um1;
import defpackage.w22;
import defpackage.wn3;
import defpackage.ye2;
import defpackage.z51;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AdbPermissionActivity extends tq implements View.OnClickListener {
    public l35 C;

    @Override // defpackage.tq, android.app.Activity
    public final void finish() {
        if (t83.t(this)) {
            setResult(-1);
        }
        super.finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        Boolean bool;
        view.getClass();
        int id = view.getId();
        if (id == R.id.refresh_status_btn) {
            u();
            return;
        }
        if (id != R.id.grant_with_root_btn) {
            if (id == R.id.adb_tutorial_btn) {
                q74.J(this, "https://www.xda-developers.com/install-adb-windows-macos-linux/");
                return;
            }
            return;
        }
        ExecutorService executorService = rk3.j;
        synchronized (q74.class) {
            int i2 = q74.b;
            i = 0;
            bool = null;
            if (i2 < 0) {
                if (Process.myUid() != 0) {
                    String[] strArrSplit = System.getenv("PATH").split(":");
                    int length = strArrSplit.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            q74.b = 0;
                            bool = Boolean.FALSE;
                            break;
                        } else {
                            if (new File(strArrSplit[i3], "su").canExecute()) {
                                q74.b = 1;
                                break;
                            }
                            i3++;
                        }
                    }
                } else {
                    q74.b = 2;
                    bool = Boolean.TRUE;
                }
            } else if (i2 == 0) {
                bool = Boolean.FALSE;
            } else if (i2 == 2) {
                bool = Boolean.TRUE;
            }
        }
        if (!um1.d(bool, Boolean.FALSE)) {
            jr2 jr2Var = new jr2();
            jr2Var.a.add(new g70(new String[]{"pm grant com.tombayley.volumepanel android.permission.WRITE_SECURE_SETTINGS"}));
            jr2Var.e = new f62(19, jr2Var);
            jr2Var.d = new m51(23);
            try {
                try {
                    w22.o().c(jr2Var);
                } catch (IOException unused) {
                }
            } catch (qf2 unused2) {
                ArrayList arrayList = jr2Var.a;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((g70) obj).getClass();
                }
            }
        }
        u();
    }

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        z51.z(this);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_adb_permissions, (ViewGroup) null, false);
        int i = R.id.adb_permission_command;
        View viewL = jg0.l(viewInflate, R.id.adb_permission_command);
        if (viewL != null) {
            int i2 = R.id.copy_btn;
            if (((AppCompatImageView) jg0.l(viewL, R.id.copy_btn)) != null) {
                i2 = R.id.copy_textview;
                if (((TextView) jg0.l(viewL, R.id.copy_textview)) != null) {
                    ye2 ye2Var = new ye2(15, (CopyTextButton) viewL);
                    i = R.id.adb_tutorial_btn;
                    MaterialButton materialButton = (MaterialButton) jg0.l(viewInflate, R.id.adb_tutorial_btn);
                    if (materialButton != null) {
                        i = R.id.grant_with_root_btn;
                        MaterialButton materialButton2 = (MaterialButton) jg0.l(viewInflate, R.id.grant_with_root_btn);
                        if (materialButton2 != null) {
                            i = R.id.permission_specific_info;
                            TextView textView = (TextView) jg0.l(viewInflate, R.id.permission_specific_info);
                            if (textView != null) {
                                i = R.id.permission_status;
                                PermissionStatusTextToggle permissionStatusTextToggle = (PermissionStatusTextToggle) jg0.l(viewInflate, R.id.permission_status);
                                if (permissionStatusTextToggle != null) {
                                    i = R.id.refresh_status_btn;
                                    MaterialButton materialButton3 = (MaterialButton) jg0.l(viewInflate, R.id.refresh_status_btn);
                                    if (materialButton3 != null) {
                                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                                        i = R.id.start_text;
                                        TextView textView2 = (TextView) jg0.l(viewInflate, R.id.start_text);
                                        if (textView2 != null) {
                                            this.C = new l35(coordinatorLayout, ye2Var, materialButton, materialButton2, textView, permissionStatusTextToggle, materialButton3, coordinatorLayout, textView2);
                                            setContentView(coordinatorLayout);
                                            l35 l35Var = this.C;
                                            if (l35Var == null) {
                                                um1.w("binding");
                                                throw null;
                                            }
                                            CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) l35Var.a;
                                            coordinatorLayout2.getClass();
                                            l35 l35Var2 = this.C;
                                            if (l35Var2 == null) {
                                                um1.w("binding");
                                                throw null;
                                            }
                                            List listR = ei4.r((TextView) l35Var2.i);
                                            l35 l35Var3 = this.C;
                                            if (l35Var3 == null) {
                                                um1.w("binding");
                                                throw null;
                                            }
                                            z51.D(this, coordinatorLayout2, listR, ei4.r((MaterialButton) l35Var3.g), null, 112);
                                            l35 l35Var4 = this.C;
                                            if (l35Var4 == null) {
                                                um1.w("binding");
                                                throw null;
                                            }
                                            CopyTextButton copyTextButton = (CopyTextButton) ((ye2) l35Var4.b).b;
                                            copyTextButton.setText("adb shell pm grant com.tombayley.volumepanel android.permission.WRITE_SECURE_SETTINGS");
                                            copyTextButton.setOnCopyListener(new te2(4, this));
                                            String stringExtra = getIntent().getStringExtra("extra_permission_specific_info");
                                            l35 l35Var5 = this.C;
                                            if (stringExtra == null) {
                                                if (l35Var5 == null) {
                                                    um1.w("binding");
                                                    throw null;
                                                }
                                                ((TextView) l35Var5.e).setText(stringExtra);
                                            } else {
                                                if (l35Var5 == null) {
                                                    um1.w("binding");
                                                    throw null;
                                                }
                                                ((TextView) l35Var5.e).setVisibility(0);
                                                l35 l35Var6 = this.C;
                                                if (l35Var6 == null) {
                                                    um1.w("binding");
                                                    throw null;
                                                }
                                                ((TextView) l35Var6.e).setText(stringExtra);
                                            }
                                            l35 l35Var7 = this.C;
                                            if (l35Var7 == null) {
                                                um1.w("binding");
                                                throw null;
                                            }
                                            ((MaterialButton) l35Var7.d).setOnClickListener(this);
                                            l35 l35Var8 = this.C;
                                            if (l35Var8 == null) {
                                                um1.w("binding");
                                                throw null;
                                            }
                                            ((MaterialButton) l35Var8.c).setOnClickListener(this);
                                            l35 l35Var9 = this.C;
                                            if (l35Var9 == null) {
                                                um1.w("binding");
                                                throw null;
                                            }
                                            ((MaterialButton) l35Var9.g).setOnClickListener(this);
                                            l35 l35Var10 = this.C;
                                            if (l35Var10 == null) {
                                                um1.w("binding");
                                                throw null;
                                            }
                                            ((PermissionStatusTextToggle) l35Var10.f).setGranted(false);
                                            u();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ki4.q("Missing required view with ID: ".concat(viewL.getResources().getResourceName(i2)));
            return;
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.vh
    public final boolean q() {
        j().c();
        return true;
    }

    public final void u() {
        boolean zT = t83.t(this);
        l35 l35Var = this.C;
        if (l35Var == null) {
            um1.w("binding");
            throw null;
        }
        ((PermissionStatusTextToggle) l35Var.f).setGranted(zT);
        l35 l35Var2 = this.C;
        if (l35Var2 == null) {
            um1.w("binding");
            throw null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) l35Var2.h;
        int i = zT ? R.string.permission_granted : R.string.permission_not_granted;
        int[] iArr = wn3.C;
        wn3.f(coordinatorLayout, coordinatorLayout.getResources().getText(i), 0).g();
    }
}
