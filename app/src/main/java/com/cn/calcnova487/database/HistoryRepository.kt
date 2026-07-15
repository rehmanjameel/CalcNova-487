package com.cn.calcnova487.database


class HistoryRepository(
    private val dao: HistoryDao
) {

    val history = dao.getHistory()

    suspend fun insert(history: HistoryEntity) {

        dao.insert(history)
    }

    suspend fun delete(history: HistoryEntity) {

        dao.delete(history)
    }

    suspend fun deleteAll() {

        dao.deleteAll()
    }

}