package com.example.repository

import com.example.model.User

// インターフェースを定義（DIの利点: 実装を簡単に切り替えられる）
interface UserRepository {
    fun getAllUsers(): List<User>
    fun getUserById(id: Int): User?
}

// メモリ実装（開発環境用）
class InMemoryUserRepository : UserRepository {
    private val users = listOf(
        User(1, "太郎", "taro@example.com"),
        User(2, "花子", "hanako@example.com"),
        User(3, "次郎", "jiro@example.com")
    )

    override fun getAllUsers(): List<User> {
        println("[InMemoryRepository] メモリから全ユーザーを取得しています...")
        return users
    }

    override fun getUserById(id: Int): User? {
        println("[InMemoryRepository] メモリからID: $id のユーザーを取得しています...")
        return users.find { it.id == id }
    }
}

// データベース実装（本番環境用のシミュレーション）
class DatabaseUserRepository : UserRepository {
    private val users = listOf(
        User(1, "山田太郎", "yamada@production.com"),
        User(2, "佐藤花子", "sato@production.com"),
        User(3, "鈴木次郎", "suzuki@production.com"),
        User(4, "田中三郎", "tanaka@production.com")
    )

    override fun getAllUsers(): List<User> {
        println("[DatabaseRepository] データベースから全ユーザーを取得しています...")
        // 実際はデータベースアクセス
        return users
    }

    override fun getUserById(id: Int): User? {
        println("[DatabaseRepository] データベースからID: $id のユーザーを取得しています...")
        // 実際はデータベースアクセス
        return users.find { it.id == id }
    }
}
