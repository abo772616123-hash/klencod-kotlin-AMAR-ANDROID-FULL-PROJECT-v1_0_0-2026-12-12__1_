package alamer.com.common

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding

/**
 * أساس كل الشاشات.
 *
 * يتولّى عمر الـ Binding ويضمن:
 *  - عدم تسرّب الذاكرة (يُصفَّر في onDestroyView)
 *  - عدم الوصول إلى binding بعد التدمير (checkNotNull)
 *
 * القاعدة الإلزامية لكل شاشة: لا منطق أعمال في الـ Fragment،
 * بل في ViewModel (MVVM المبسّط — 🟪 P-002، بانتظار الاعتماد).
 */
abstract class BaseFragment<VB : ViewBinding>(
    @LayoutRes private val layoutId: Int,
    private val create: (LayoutInflater, ViewGroup?, Boolean) -> VB
) : Fragment() {

    private var _binding: VB? = null

    protected val binding: VB
        get() = checkNotNull(_binding) { "Binding accessed outside the view lifecycle" }

    final override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = create(inflater, container, false).also { _binding = it }.root

    final override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        onViewReady(binding)
    }

    final override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    /** تُستدعى مرة واحدة عند جاهزية العرض. */
    protected abstract fun onViewReady(binding: VB)

    /** معرّف التخطيط — مفيد للتحقق الساكن وأدوات الاختبار. */
    val layoutResourceId: Int get() = layoutId
}
