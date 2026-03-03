package ru.nb.core.data.di

import io.ktor.client.engine.HttpClientEngine
import org.koin.core.module.Module
import org.koin.dsl.module
import ru.nb.core.data.log.KermitLogger
import ru.nb.core.data.net.HttpClientFactory
import ru.nb.core.domain.log.IKermitLogger

expect val platformCoreDataModule: Module

val coreDataModule = module {
    includes(platformCoreDataModule)
    single<IKermitLogger> { KermitLogger }
    single { HttpClientFactory(get()).create(get()) }
}