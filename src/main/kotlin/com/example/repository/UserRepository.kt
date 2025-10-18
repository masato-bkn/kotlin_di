package com.example.repository

import com.example.model.User

// インターフェースを定義（DIの利点: 実装を簡単に切り替えられる）
interface UserRepository {
    fun getAllUsers(): List<User>
    fun getUserById(id: Int): User?
}

// 実装クラス（データベースの代わりにメモリ内リストを使用）
class UserRepositoryImpl : UserRepository {
    private val users = listOf(
        User(1, "太郎", "taro@example.com"),
        User(2, "花子", "hanako@example.com"),
        User(3, "次郎", "jiro@example.com")
    )

    override fun getAllUsers(): List<User> {
        println("[Repository] すべてのユーザーを取得しています...")
        return users
    }

    override fun getUserById(id: Int): User? {
        println("[Repository] ID: $id のユーザーを取得しています...")
        return users.find { it.id == id }
    }
}
