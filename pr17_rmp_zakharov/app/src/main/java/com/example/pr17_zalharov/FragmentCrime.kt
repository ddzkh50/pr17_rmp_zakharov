package com.example.pr17_zalharov

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.fragment.app.Fragment

class FragmentCrime : Fragment() {
    private lateinit var crime: Crime
    private lateinit var title: EditText
    private lateinit var date: Button
    private lateinit var check1: CheckBox


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        crime = Crime()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.activity_fragment_crime,container,false)
        title = view.findViewById(R.id.Crm_title) as EditText
        date = view.findViewById(R.id.Crm_but) as Button
        check1 = view.findViewById(R.id.Crm_solved) as CheckBox
        date.apply {
            text=crime.date.toString()
            isEnabled=false
        }
        return view
    }


    override fun onStart() {
        super.onStart()
        title.addTextChangedListener(object: android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })
        check1.setOnCheckedChangeListener {_, isChecked -> crime.isSolved=isChecked}
    }
}