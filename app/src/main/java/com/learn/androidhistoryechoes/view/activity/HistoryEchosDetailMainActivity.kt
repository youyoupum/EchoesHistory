package com.learn.androidhistoryechoes.view.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.drake.net.Get
import com.drake.net.utils.scopeNetLife
import com.learn.androidhistoryechoes.R
import com.learn.androidhistoryechoes.databinding.ActivityHistoryEchosDetailMainBinding
import com.learn.androidhistoryechoes.model.HistoryEchoesDetailModel
import com.learn.androidhistoryechoes.network.Api

class HistoryEchosDetailMainActivity : AppCompatActivity() {
    private lateinit var binding:ActivityHistoryEchosDetailMainBinding
    private lateinit var id: String
    companion object {
    fun start(context: Context, id: String) {
        val intent = Intent(context,HistoryEchosDetailMainActivity::class.java)
        intent.putExtra("id",id)
        context.startActivity(intent)
    }
}
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryEchosDetailMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        id = intent.getStringExtra("id")!!
        scopeNetLife {
            val model = Get<HistoryEchoesDetailModel>(Api.HISTORY_ECHOES_DETAIL){
                param("id",id)
            }.await()
            binding.tvYear.text = model.data.year.toString()
            binding.tvDate.text = "${model.data.month}月${model.data.day}日"
            binding.tvTitle.text = model.data.title
            binding.tvContent.text = model.data.content
            Log.i("TAG",model.toString())
        }
    }
}