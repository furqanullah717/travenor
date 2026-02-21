package com.codewithfk.travenor.di

import android.content.Context
import com.codewithfk.data.datasource.createDataStore
import com.codewithfk.data.datasource.dataStoreFileName
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<String> { "https://unstationed-wenona-psychoprophylactic.ngrok-free.dev" }

    single {
        createDataStore(
            producerPath = {
                get<Context>().filesDir.resolve(dataStoreFileName).absolutePath
            }
        )
    }
}