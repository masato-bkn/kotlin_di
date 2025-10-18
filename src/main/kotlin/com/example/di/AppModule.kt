package com.example.di

import com.example.repository.DatabaseUserRepository
import com.example.repository.UserRepository
import com.example.repository.InMemoryUserRepository
import com.example.service.UserService
import org.koin.dsl.module

// Koinモジュール: DIコンテナに登録するクラスを定義
val appModule = module {
    // シングルトンとしてUserServiceを登録
    // get()でUserRepositoryのインスタンスを自動的に取得・注入
    single { UserService(get()) }

    // シングルトンとしてUserRepositoryを登録
    // 環境変数ENVの値によって実装を切り替える
    single<UserRepository> {
        val env = System.getenv("ENV") ?: "development"
        println("[Koin] ENV=$env でUserRepositoryを初期化しています...")

        when (env) {
            "production" -> {
                println("[Koin] DatabaseUserRepositoryを使用します")
                DatabaseUserRepository()
            }
            else -> {
                println("[Koin] InMemoryUserRepositoryを使用します（開発環境）")
                InMemoryUserRepository()
            }
        }
    }
}

