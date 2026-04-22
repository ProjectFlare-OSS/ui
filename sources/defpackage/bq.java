package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tombayley.bottomnav.BottomNav;
import com.tombayley.bottomnav.BottomNavTab;
import com.tombayley.dropdowntipslist.DropDownList;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import java.io.File;
import java.util.Arrays;
import soup.neumorphism.NeumorphCardView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bq implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bq(z2 z2Var, zb1 zb1Var, ab abVar) {
        this.a = 4;
        this.c = z2Var;
        this.d = zb1Var;
        this.b = abVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i = this.a;
        ViewGroup viewGroup = null;
        int i2 = 1;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                ly2 ly2Var = (ly2) obj3;
                MainActivity mainActivity = (MainActivity) obj2;
                ((ab) obj).dismiss();
                Activity activity = (Activity) ly2Var.b;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
                View viewInflate = layoutInflaterFrom.inflate(R.layout.dialog_restore_backup, (ViewGroup) null, false);
                int i3 = R.id.list;
                LinearLayout linearLayout = (LinearLayout) jg0.l(viewInflate, R.id.list);
                String str2 = "Missing required view with ID: ";
                if (linearLayout != null) {
                    i3 = R.id.old_backup_location;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate, R.id.old_backup_location);
                    if (appCompatTextView != null) {
                        LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                        wa1 wa1Var = new wa1(linearLayout2, linearLayout, appCompatTextView);
                        SharedPreferences sharedPreferences = mainActivity.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                        sharedPreferences.getClass();
                        if (sharedPreferences.getBoolean("user_used_old_backup_location_136", false)) {
                            appCompatTextView.setVisibility(0);
                            String string = activity.getString(R.string.old_backups_instructions);
                            string.getClass();
                            appCompatTextView.setText(String.format(string, Arrays.copyOf(new Object[]{"\"Volume Styles\"", s82.q("\"", activity.getString(R.string.browse), "\"")}, 2)));
                        }
                        File[] fileArrListFiles = new File(activity.getFilesDir().getPath(), "backups").listFiles();
                        d42 d42Var = new d42(activity);
                        wa waVar = (wa) d42Var.c;
                        waVar.d = activity.getString(R.string.restore);
                        waVar.t = linearLayout2;
                        waVar.m = true;
                        d42Var.t(android.R.string.cancel, null);
                        d42Var.u(R.string.browse, new n(i2, ly2Var));
                        ab abVarD = d42Var.d();
                        if (fileArrListFiles != null && fileArrListFiles.length > 1) {
                            w41 w41Var = new w41(9);
                            if (fileArrListFiles.length > 1) {
                                Arrays.sort(fileArrListFiles, w41Var);
                            }
                        }
                        if (fileArrListFiles != null) {
                            int length = fileArrListFiles.length;
                            int i4 = 0;
                            while (i4 < length) {
                                File file = fileArrListFiles[i4];
                                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.dialog_restore_backup_item, viewGroup, false);
                                int i5 = R.id.backup_file_details;
                                LinearLayout linearLayout3 = (LinearLayout) jg0.l(viewInflate2, R.id.backup_file_details);
                                if (linearLayout3 != null) {
                                    i5 = R.id.iv_delete;
                                    AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(viewInflate2, R.id.iv_delete);
                                    if (appCompatImageView != null) {
                                        i5 = R.id.iv_share;
                                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) jg0.l(viewInflate2, R.id.iv_share);
                                        if (appCompatImageView2 != null) {
                                            i5 = R.id.tv_backup_name;
                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(viewInflate2, R.id.tv_backup_name);
                                            if (appCompatTextView2 != null) {
                                                i5 = R.id.tv_time_relative;
                                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) jg0.l(viewInflate2, R.id.tv_time_relative);
                                                if (appCompatTextView3 != null) {
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate2;
                                                    te2 te2Var = new te2(constraintLayout, linearLayout3, appCompatImageView, appCompatImageView2, appCompatTextView2, appCompatTextView3);
                                                    LayoutInflater layoutInflater = layoutInflaterFrom;
                                                    int i6 = length;
                                                    file.getClass();
                                                    int i7 = i4;
                                                    String name = file.getName();
                                                    name.getClass();
                                                    File[] fileArr = fileArrListFiles;
                                                    String str3 = str2;
                                                    int iW = bs3.W(6, name, ".");
                                                    if (iW != -1) {
                                                        name = name.substring(0, iW);
                                                    }
                                                    appCompatTextView2.setText(name);
                                                    appCompatTextView3.setText(DateUtils.getRelativeTimeSpanString(file.lastModified(), System.currentTimeMillis(), 1000L, 262144).toString());
                                                    linearLayout3.setOnClickListener(new cq(abVarD, mainActivity, ly2Var, file));
                                                    appCompatImageView2.setOnClickListener(new o4(4, ly2Var, file));
                                                    appCompatImageView.setOnClickListener(new cq(file, wa1Var, te2Var, ly2Var));
                                                    linearLayout.addView(constraintLayout);
                                                    i4 = i7 + 1;
                                                    length = i6;
                                                    layoutInflaterFrom = layoutInflater;
                                                    fileArrListFiles = fileArr;
                                                    str2 = str3;
                                                    viewGroup = null;
                                                }
                                            }
                                        }
                                    }
                                }
                                ki4.q(str2.concat(viewInflate2.getResources().getResourceName(i5)));
                                return;
                            }
                        }
                        File[] fileArr2 = fileArrListFiles;
                        if (fileArr2 == null || fileArr2.length == 0) {
                            linearLayout.addView(ly2Var.j());
                        }
                        abVarD.show();
                        return;
                    }
                }
                ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
                return;
            case 1:
                BottomNav bottomNav = (BottomNav) obj;
                BottomNavTab bottomNavTab = (BottomNavTab) obj3;
                bottomNav.post(new bv(0, bottomNav, bottomNavTab, (dv) obj2, um1.d(bottomNav.a, bottomNavTab)));
                return;
            case 2:
                cw cwVar = (cw) obj;
                io2 io2Var = (io2) obj3;
                String str4 = (String) obj2;
                x43 x43Var = cwVar.q0;
                if (x43Var == null) {
                    um1.w("binding");
                    throw null;
                }
                ((NeumorphCardView) x43Var.d).removeView((ConstraintLayout) io2Var.b);
                cwVar.i0(str4);
                return;
            case 3:
                la laVar = (la) obj3;
                nr0 nr0Var = (nr0) obj2;
                if (!((DropDownList) obj).l) {
                    laVar.run();
                }
                nr0Var.d.run();
                return;
            default:
                zb1 zb1Var = (zb1) obj2;
                ab abVar = (ab) obj;
                int iOrdinal = ((z2) obj3).ordinal();
                if (iOrdinal == 0) {
                    str = "none";
                } else if (iOrdinal == 1) {
                    str = "reflect";
                } else {
                    if (iOrdinal != 2) {
                        ki4.a();
                        return;
                    }
                    str = "pulse";
                }
                zb1Var.f(str);
                abVar.dismiss();
                return;
        }
    }

    public /* synthetic */ bq(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
