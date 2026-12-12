package alamer.com.ui.placeholder

import android.os.Bundle
import android.view.View
import alamer.com.R
import alamer.com.common.BaseFragment
import alamer.com.databinding.FragmentPlaceholderBinding
import alamer.com.navigation.ScreenKey

/**
 * شاشة مؤقتة صريحة لمسار لم تُعتمد مواصفاته.
 *
 * ليست تصميماً — لا تُعرض في أي مادة تسويقية ولا تُعد شاشة.
 * تُزيل الغموض: كل ضغطة على مجال غير معتمد تنتهي هنا بنص واضح
 * بدلاً من شاشة فارغة أو تصميم مُخترع.
 */
class PlaceholderFragment : BaseFragment<FragmentPlaceholderBinding>(
    layoutId = R.layout.fragment_placeholder,
    create = { inflater, parent, attach ->
        FragmentPlaceholderBinding.inflate(inflater, parent, attach)
    }
) {

    private val key: ScreenKey
        get() = arguments
            ?.getString(ARG_SCREEN_KEY)
            ?.let { name -> runCatching { ScreenKey.valueOf(name) }.getOrNull() }
            ?: ScreenKey.DASHBOARD

    override fun onViewReady(binding: FragmentPlaceholderBinding) {

        val current = key

        binding.placeholderAppBar.tvAppBarTitle.setText(current.titleRes)
        binding.placeholderAppBar.tvAppBarSubtitle.setText(R.string.placeholder_title)
        binding.placeholderAppBar.tvAppBarSubtitle.visibility = View.VISIBLE
        binding.placeholderAppBar.btnAppBarAction.visibility = View.GONE
        binding.placeholderAppBar.btnAppBarBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.placeholderEmpty.tvStateEmptyTitle.setText(R.string.placeholder_title)
        binding.placeholderEmpty.tvStateEmptyMessage.setText(R.string.placeholder_message)
        binding.placeholderEmpty.btnStateEmptyAction.visibility = View.GONE

        binding.tvPlaceholderScreenId.text =
            getString(R.string.placeholder_screen_id) + ": " + current.screenId
    }

    companion object {
        private const val ARG_SCREEN_KEY = "screen_key"

        fun newInstance(key: ScreenKey): PlaceholderFragment =
            PlaceholderFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_SCREEN_KEY, key.name)
                }
            }
    }
}
