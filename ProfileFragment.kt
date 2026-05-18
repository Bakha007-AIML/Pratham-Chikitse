package com.prathamchikitse.ui.profile

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Switch
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.prathamchikitse.R
import com.prathamchikitse.ui.auth.LoginActivity
import com.prathamchikitse.util.snack
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProfileFragment : Fragment() {
    private val vm: ProfileViewModel by viewModels()
    override fun onCreateView(inflater: android.view.LayoutInflater, container: android.view.ViewGroup?, state: Bundle?): android.view.View {
        val c = requireContext()
        val root = LinearLayout(c).apply { orientation = LinearLayout.VERTICAL; setPadding(16, 16, 16, 16) }
        val header = TextView(c).apply { textSize = 24f; setTypeface(typeface, android.graphics.Typeface.BOLD) }
        val name = EditText(c).apply { hint = "Name" }
        val phone = EditText(c).apply { hint = "Phone" }
        val district = AutoCompleteTextView(c).apply { hint = "District"; setAdapter(ArrayAdapter(c, android.R.layout.simple_dropdown_item_1line, resources.getStringArray(R.array.karnataka_districts))) }
        val lang = RadioGroup(c).apply {
            orientation = RadioGroup.HORIZONTAL
            addView(RadioButton(c).apply { id = 1; text = "ಕನ್ನಡ" })
            addView(RadioButton(c).apply { id = 2; text = "English" })
        }
        val save = Button(c).apply { text = "Save Profile" }
        val textSize = TextView(c).apply { text = "Text Size: Normal / Large / Extra Large" }
        val audio = TextView(c).apply { text = "Audio Speed: Normal / Slow" }
        val notifications = Switch(c).apply { text = "Notification tips"; isChecked = true }
        val dark = Switch(c).apply { text = "Dark Mode" }
        val signOut = Button(c).apply { text = "Sign Out"; setBackgroundColor(0xFFD32F2F.toInt()); setTextColor(0xFFFFFFFF.toInt()) }
        val delete = Button(c).apply { text = "Delete Account" }
        listOf(header, name, phone, district, lang, save, textSize, audio, notifications, dark, signOut, delete).forEach(root::addView)
        save.setOnClickListener { vm.save(name.text.toString(), phone.text.toString(), district.text.toString(), if (lang.checkedRadioButtonId == 2) "en" else "kn") }
        signOut.setOnClickListener { vm.signOut(); startActivity(Intent(c, LoginActivity::class.java)); requireActivity().finish() }
        delete.setOnClickListener { vm.deleteAccount(); startActivity(Intent(c, LoginActivity::class.java)); requireActivity().finish() }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.profile.collect { u ->
                if (u != null) {
                    header.text = "${u.name.ifBlank { "Profile" }}\n${u.email}\nEmergencies Viewed: ${u.totalEmergenciesViewed}"
                    name.setText(u.name); phone.setText(u.phone); district.setText(u.district, false)
                    lang.check(if (u.preferredLanguage == "en") 2 else 1)
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch { vm.message.collect { it?.let(root::snack) } }
        vm.load()
        return root
    }
}
