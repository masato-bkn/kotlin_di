package com.example.service

import com.example.model.User
import com.example.repository.UserRepository

// UserRepositoryに依存するサービスクラス
// コンストラクタでUserRepositoryを受け取る（Koinが自動的に注入してくれる）
class UserService(private val userRepository: UserRepository) {

    fun displayAllUsers() {
        println("\n=== すべてのユーザー一覧 ===")
        val users = userRepository.getAllUsers()
        users.forEach { user ->
            println("${user.id}: ${user.name} (${user.email})")
        }
    }

    fun displayUserById(id: Int) {
        println("\n=== ユーザー詳細 (ID: $id) ===")
        val user = userRepository.getUserById(id)
        if (user != null) {
            println("名前: ${user.name}")
            println("メール: ${user.email}")
        } else {
            println("ユーザーが見つかりませんでした")
        }
    }

    fun getUserCount(): Int {
        return userRepository.getAllUsers().size
    }
}
