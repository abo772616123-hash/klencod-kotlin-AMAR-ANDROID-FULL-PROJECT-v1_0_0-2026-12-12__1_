package alamer.com.navigation

/**
 * مفاتيح الشاشات الجذرية.
 *
 * هذه ليست شاشات معتمدة — بل ثوابت تقنية تقابل المجالات الـ13
 * الواردة في AMAR-SCREEN-MASTER-LIST v1.0.0.
 * كل مفتاح هنا غير SHELL يقود حالياً إلى شاشة مؤقتة صريحة
 * (PlaceholderFragment) إلى أن يُعتمد الجرد (Q-017).
 */
enum class ScreenKey(val screenId: String, val titleRes: Int) {

    SHELL("SCR-SHELL", alamer.com.R.string.shell_title),
    DASHBOARD("SCR-DASH-01", alamer.com.R.string.domain_dashboard),
    POS("SCR-POS-01", alamer.com.R.string.domain_pos),
    ITEMS("SCR-ITM-01", alamer.com.R.string.domain_items),
    BARCODE("SCR-BCD-01", alamer.com.R.string.domain_barcode),
    PRODUCTION("SCR-PRD-01", alamer.com.R.string.domain_production),
    WAREHOUSE("SCR-WHS-01", alamer.com.R.string.domain_warehouse),
    CUSTOMERS("SCR-CUS-01", alamer.com.R.string.domain_customers),
    INVOICES("SCR-INV-01", alamer.com.R.string.domain_invoices),
    PAYMENTS("SCR-PAY-01", alamer.com.R.string.domain_payments),
    RETURNS("SCR-RET-01", alamer.com.R.string.domain_returns),
    BRANCHES("SCR-BRN-01", alamer.com.R.string.domain_branches),
    REPORTS("SCR-RPT-01", alamer.com.R.string.domain_reports),
    SETTINGS("SCR-SET-01", alamer.com.R.string.domain_settings);

    companion object {
        /** المجالات القابلة للفتح من الهيكل التقني (13 مجالاً). */
        val DOMAINS: List<ScreenKey> = listOf(
            DASHBOARD, POS, ITEMS, BARCODE, PRODUCTION, WAREHOUSE, CUSTOMERS,
            INVOICES, PAYMENTS, RETURNS, BRANCHES, REPORTS, SETTINGS
        )
    }
}
