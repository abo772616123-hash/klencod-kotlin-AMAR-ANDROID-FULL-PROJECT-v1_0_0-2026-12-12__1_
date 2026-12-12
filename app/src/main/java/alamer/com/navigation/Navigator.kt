package alamer.com.navigation

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import alamer.com.R
import alamer.com.ui.placeholder.PlaceholderFragment
import alamer.com.ui.shell.ShellFragment

/**
 * تنقّل يدوي مبني على FragmentManager.
 *
 * سبب اختياره بدلاً من Navigation Component:
 *  - لا يضيف اعتمادية ولا ProcessArgs
 *  - لا Safe Args ولا مولّد كود إضافي
 *  - الشاشات 122 شاشة تُدار بجدول واحد واضح
 * القرار موثّق في DEPENDENCIES.md (بند D-02).
 */
object Navigator {

    const val TAG_SHELL = "shell"
    const val TAG_PLACEHOLDER = "placeholder"

    fun showShell(manager: FragmentManager, containerId: Int) {
        replace(manager, containerId, ShellFragment(), TAG_SHELL, root = true)
    }

    fun showPlaceholder(manager: FragmentManager, containerId: Int, key: ScreenKey) {
        replace(manager, containerId, PlaceholderFragment.newInstance(key), TAG_PLACEHOLDER)
    }

    private fun replace(
        manager: FragmentManager,
        containerId: Int,
        fragment: Fragment,
        tag: String,
        root: Boolean = false
    ) {
        manager.beginTransaction().apply {
            setCustomAnimations(
                if (root) 0 else android.R.anim.fade_in,
                android.R.anim.fade_out
            )
            replace(containerId, fragment, tag)
            if (!root) addToBackStack(tag)
            commit()
        }
    }

    /** معرّف الحاوية — يُقرأ من النشاط الوحيد. */
    val containerId: Int = R.id.fragmentContainer
}
