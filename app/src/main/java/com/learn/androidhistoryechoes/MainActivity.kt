package com.learn.androidhistoryechoes

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.datepicker.MaterialDatePicker
import com.learn.androidhistoryechoes.databinding.ActivityMainBinding
import com.learn.androidhistoryechoes.view.activity.HistoryEchosDetailMainActivity
import com.learn.androidhistoryechoes.view.adapter.HistoryEchosAdapter
import com.learn.androidhistoryechoes.viewmodel.ManViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val mainViewModel:ManViewModel by viewModels()
    private val adapter = HistoryEchosAdapter()
    private var selectedDateTime = System.currentTimeMillis()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val simpleDateFormat = SimpleDateFormat("MM月dd日", Locale.getDefault())
        val currentDate = simpleDateFormat.format(Date())
        binding.tvDate.text = currentDate
        adapter.setOnItemHistoryEchosClickListener{
            view , model ->
            HistoryEchosDetailMainActivity.start(this, model.id)
        }
        binding.rvHistoryEchoes.adapter = adapter
        mainViewModel.getHistoryEchosList(binding.tvDate.text.toString())
        mainViewModel.historyEchosListLiveData.observe(this){
            Log.i("TAG","it:${it}")
            adapter.mData = it
        }
        binding.tvDate.setOnClickListener{
            showDatePickerDialog()
        }
    }
    private fun showDatePickerDialog() {
        val picker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("选择日期")
            .setSelection(selectedDateTime)
            .build()
        picker.addOnPositiveButtonClickListener {
            val simpleDateFormat = SimpleDateFormat("MM月dd日", Locale.getDefault())
            val selectDate = simpleDateFormat.format(Date(it))
            mainViewModel.getHistoryEchosList(selectDate)
            binding.tvDate.text = selectDate
            selectedDateTime = it
        }
        picker.show(supportFragmentManager,"DATE_PICKER")
    }
}