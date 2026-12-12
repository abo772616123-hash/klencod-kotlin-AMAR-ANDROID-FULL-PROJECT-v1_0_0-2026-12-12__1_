package alamer.com.ui.shell

import android.view.View
import android.view.ViewGroup
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import alamer.com.R
import alamer.com.common.BaseFragment
import alamer.com.databinding.FragmentShellBinding
import alamer.com.databinding.ViewDomainCardBinding
import alamer.com.navigation.Navigator
import alamer.com.navigation.ScreenKey

/**
 * ===========================================================================
 *  هيكل تقني مؤقت — ليس شاشة معتمدة
 * ===========================================================================
 * الغرض الوحيد: التحقق داخل Klencod من أن
 *   (1) الهوية البصرية تُعرض صحيحة
 *   (2) المكوّنات المشتركة تعمل (CMP-01 · CMP-16 · CMP-22)
 *   (3) التنقل الأساسي يعمل
 *   (4) الاتجاه RTL منعكس
 *
 * لا بيانات · لا حساب · لا قاعدة بيانات · لا منطق أعمال.
 * يُستبدل بعد اعتماد جرد الشاشات (Q-017).
 */
class ShellFragment : BaseFragment<FragmentShellBinding>(
    layoutId = R.layout.fragment_shell,
    create = { inflater, parent, attach ->
        FragmentShellBinding.inflate(inflater, parent, attach)
    }
) {

    private data class BuildItem(
        @StringRes val titleRes: Int,
        @DrawableRes val iconRes: Int
    )

    private val buildItems: List<BuildItem> = listOf(
        BuildItem(R.string.shell_build_gradle, R.drawable.ic_check),
        BuildItem(R.string.shell_build_theme, R.drawable.ic_check),
        BuildItem(R.string.shell_build_components, R.drawable.ic_check),
        BuildItem(R.string.shell_build_rtl, R.drawable.ic_check),
        BuildItem(R.string.shell_build_nav, R.drawable.ic_check)
    )

    override fun onViewReady(binding: FragmentShellBinding) {

        // ---- شريط العنوان (CMP-01) ----
        binding.shellAppBar.tvAppBarTitle.setText(R.string.app_name)
        binding.shellAppBar.tvAppBarSubtitle.setText(R.string.shell_title)
        binding.shellAppBar.tvAppBarSubtitle.visibility = View.VISIBLE
        binding.shellAppBar.btnAppBarBack.visibility = View.GONE
        binding.shellAppBar.btnAppBarAction.visibility = View.GONE

        // ---- إصدار ----
        binding.tvShellVersion.text =
            getString(R.string.app_version_label) + " " + VERSION_ID

        // ---- البنية التقنية ----
        buildItems.forEach { item ->
            val card = ViewDomainCardBinding.inflate(
                layoutInflater, binding.llShellBuild, false
            )
            bindCard(
                card = card,
                titleRes = item.titleRes,
                iconRes = item.iconRes,
                subtitle = getString(R.string.shell_status_ready),
                badgeText = null,
                ready = true
            )
            card.domainCardRoot.isClickable = false
            binding.llShellBuild.addView(card.root)
        }

        // ---- المجالات الـ13 ----
        ScreenKey.DOMAINS.forEach { key ->
            val card = ViewDomainCardBinding.inflate(
                layoutInflater, binding.llShellDomains, false
            )
            bindCard(
                card = card,
                titleRes = key.titleRes,
                iconRes = R.drawable.ic_store,
                subtitle = getString(R.string.shell_status_pending),
                badgeText = pendingBadge(),
                ready = false
            )
            card.domainCardRoot.setOnClickListener {
                Navigator.showPlaceholder(
                    parentFragmentManager,
                    Navigator.containerId,
                    key
                )
            }
            binding.llShellDomains.addView(card.root)
        }
    }

    private fun pendingBadge(): String = getString(R.string.shell_status_pending)

    private fun bindCard(
        card: ViewDomainCardBinding,
        @StringRes titleRes: Int,
        @DrawableRes iconRes: Int,
        subtitle: String,
        badgeText: String?,
        ready: Boolean
    ) {
        card.tvDomainTitle.setText(titleRes)
        card.ivDomainIcon.setImageResource(iconRes)
        card.tvDomainSubtitle.text = subtitle

        if (badgeText.isNullOrEmpty()) {
            card.tvDomainBadge.visibility = View.GONE
        } else {
            card.tvDomainBadge.visibility = View.VISIBLE
            card.tvDomainBadge.text = badgeText
            card.tvDomainBadge.setBackgroundResource(
                if (ready) R.drawable.bg_badge_ready else R.drawable.bg_badge
            )
        }

        (card.root.layoutParams as? ViewGroup.MarginLayoutParams)?.bottomMargin =
            resources.getDimensionPixelSize(R.dimen.space_2)
    }

    companion object {
        const val VERSION_ID = "0.1.0-shell"
    }
}
