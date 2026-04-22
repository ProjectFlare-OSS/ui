package defpackage;

import ads_mobile_sdk.sa1;
import ads_mobile_sdk.zo0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ki4 implements lm4, ad4 {
    public static /* synthetic */ void a() {
        throw new x70();
    }

    public static /* synthetic */ void b(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    public static /* synthetic */ void c(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void d(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + ((Object) obj.toString()));
    }

    public static /* synthetic */ void e(Object obj, int i, int i2, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(i);
        sb.append((Object) " parameters found ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void g(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void h(String str, Throwable th) {
        throw new AssertionError(str, th);
    }

    public static /* synthetic */ void i() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void j(int i, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append((Object) "serialized size must be non-negative, was ");
        sb.append(i2);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void k(Object obj, String str) throws Exception {
        throw new Exception(str + obj);
    }

    public static /* synthetic */ void l(String str) throws sa1 {
        throw new sa1(str);
    }

    public static /* synthetic */ void m(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void n() throws du4 {
        throw new du4();
    }

    public static /* synthetic */ void o(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void p() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void q(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void r() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void s(String str) throws GeneralSecurityException {
        throw new GeneralSecurityException(str);
    }

    public static /* synthetic */ void t(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void u(String str) throws be5 {
        throw new be5(str);
    }

    public static /* synthetic */ void v(String str) throws dq5 {
        throw new dq5(str);
    }

    @Override // defpackage.ad4
    public void onSuccess(ld4 ld4Var) {
        zo0.a(ld4Var);
    }
}
