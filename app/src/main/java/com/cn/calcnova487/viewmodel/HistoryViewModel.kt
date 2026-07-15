package com.cn.calcnova487.viewmodel


import android.app.Application
import androidx.lifecycle.*
import com.cn.calcnova487.database.HistoryDatabase
import com.cn.calcnova487.database.HistoryEntity
import com.cn.calcnova487.database.HistoryRepository
import kotlinx.coroutines.launch

class HistoryViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository: HistoryRepository

    val history: LiveData<List<HistoryEntity>>

    init {

        val dao = HistoryDatabase
            .getDatabase(application)
            .historyDao()

        repository = HistoryRepository(dao)

        history = repository.history
    }

    fun insert(history: HistoryEntity) {

        viewModelScope.launch {

            repository.insert(history)
        }
    }

    fun delete(history: HistoryEntity) {

        viewModelScope.launch {

            repository.delete(history)
        }
    }

    fun deleteAll() {

        viewModelScope.launch {

            repository.deleteAll()
        }
    }

}