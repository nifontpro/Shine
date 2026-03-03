package ru.nb.shine.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import ru.nb.auth.presenter.di.authPresenterModule
import ru.nb.chat.data.di.chatDataModule
import ru.nb.chat.presenter.di.chatPresenterModule
import ru.nb.core.data.di.coreDataModule

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            coreDataModule,
            authPresenterModule,
            chatPresenterModule,
            chatDataModule,
            appModule,
        )
    }
}