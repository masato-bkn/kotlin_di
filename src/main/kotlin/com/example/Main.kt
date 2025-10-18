package com.example

import com.example.di.appModule
import com.example.service.UserService
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.java.KoinJavaComponent.inject

fun main() {
    println("=================================")
    println("  Koin DI サンプルアプリケーション")
    println("=================================")

    // 1. Koinを起動してモジュールを登録
    println("\n[1] Koinコンテナを初期化しています...")
    startKoin {
        modules(appModule)
    }
    println("✓ Koinコンテナが起動しました")

    // 2. Koinから依存性を注入してUserServiceを取得
    println("\n[2] UserServiceを取得しています...")
    val userService: UserService by inject(UserService::class.java)
    println("✓ UserServiceが注入されました")

    // 3. サービスを使用
    println("\n[3] サービスを使用しています...\n")

    // すべてのユーザーを表示
    userService.displayAllUsers()

    // 特定のユーザーを表示
    userService.displayUserById(1)
    userService.displayUserById(2)

    // ユーザー数を表示
    println("\n登録ユーザー数: ${userService.getUserCount()}人")

    // 4. Koinをクリーンアップ
    println("\n[4] Koinコンテナを停止しています...")
    stopKoin()
    println("✓ Koinコンテナが停止しました")

    println("\n=================================")
    println("  サンプル実行完了!")
    println("=================================")
}
