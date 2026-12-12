package alamer.com

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.OnBackPressedCallback
import alamer.com.databinding.ActivityMainBinding
import alamer.com.navigation.Navigator

/**
 * النشاط الوحيد في التطبيق (Single-Activity Architecture).
 *
 * كل الشاشات تُعرض كـ Fragments داخل [ActivityMainBinding.fragmentContainer].
 * لا يحتوي هذا النشاط على أي منطق أعمال — التزاماً بالضابط C-05.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    /** شاشات تريد اعتراض زر الرجوع (مثل نموذج بتعديلات غير محفوظة). */
    interface BackPressHandler {
        /** @return true إذا استُهلك الحدث داخل الشاشة. */
        fun handleBack(): Boolean
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            Navigator.showShell(supportFragmentManager, binding.fragmentContainer.id)
        }

        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    val current = supportFragmentManager
                        .findFragmentById(binding.fragmentContainer.id)
                    if (current is BackPressHandler && current.handleBack()) return

                    if (supportFragmentManager.backStackEntryCount > 0) {
                        supportFragmentManager.popBackStack()
                    } else {
                        isEnabled = false
                        onBackPressedDispatcher.onBackPressed()
                    }
                }
            }
        )
    }
}