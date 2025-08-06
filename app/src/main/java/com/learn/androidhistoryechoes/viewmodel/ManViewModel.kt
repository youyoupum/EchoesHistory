package com.learn.androidhistoryechoes.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.scopeNetLife
import com.drake.net.Get
import com.learn.androidhistoryechoes.model.Data
import com.learn.androidhistoryechoes.model.HistoryEchos
import com.learn.androidhistoryechoes.network.Api

class ManViewModel: ViewModel(){
    val historyEchosListLiveData = MutableLiveData<List<Data>>()
    fun getHistoryEchosList(time:String) {
        val pair = extractMonthAndDay(time)
        var month = pair.first
        var day = pair.second
        scopeNetLife {
            val model =  Get<HistoryEchos>(Api.HISTORY_ECHOES) {
                param("month", month)
                param("day", day)
            }.await()
            historyEchosListLiveData.postValue(model.data)
        }

    }
    private fun extractMonthAndDay(time: String):Pair<Int,Int> {
        var split = time.split("月", "日")
        val month = split[0].toInt()
        val day = split[1].toInt()
        return Pair(month,day)
    }
}