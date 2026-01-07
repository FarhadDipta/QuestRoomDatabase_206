package com.example.myroomdatabase.repositori

import android.app.Application
import android.content.Context
import com.example.myroomdatabase.room.DatabaseSiswa

interface ContainerApp{
    val RepositoriSiswa : RepositoriSiswa
}

class ContainerDataApp(private val context: Context):
    com.example.myroomdatabase.repositori.ContainerApp {
    override val RepositoriSiswa: RepositoriSiswa by lazy {
        OfflineRepositoriSiswa(
            DatabaseSiswa.getDatabase(context).siswaDao()
        )
    }
}

class AplikasiSiswa : Application() {
    lateinit var container: com.example.myroomdatabase.repositori.ContainerApp

    override fun onCreate(){
        super.onCreate()
        container = ContainerDataApp(this)
    }
}