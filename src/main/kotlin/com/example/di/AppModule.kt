package com.example.di

import com.example.repository.UserRepository
import com.example.repository.UserRepositoryImpl
import com.example.service.UserService
import org.koin.dsl.module

// Koinモジュール: DIコンテナに登録するクラスを定義
val appModule = module {
    // シングルトンとしてUserRepositoryを登録
    // single: アプリケーション全体で1つのインスタンスを共有
    single<UserRepository> { UserRepositoryImpl() }

    // シングルトンとしてUserServiceを登録
    // get()でUserRepositoryのインスタンスを自動的に取得・注入
    single { UserService(get()) }
}
