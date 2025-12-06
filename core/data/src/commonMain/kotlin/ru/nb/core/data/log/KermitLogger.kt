package ru.nb.core.data.log

import co.touchlab.kermit.Logger
import ru.nb.core.domain.log.IKermitLogger

object KermitLogger: IKermitLogger {

    override fun debug(message: String) {
        Logger.d(message)
    }

    override fun info(message: String) {
        Logger.i(message)
    }

    override fun warn(message: String) {
        Logger.w(message)
    }

    override fun error(message: String, throwable: Throwable?) {
        Logger.e(message, throwable)
    }
}