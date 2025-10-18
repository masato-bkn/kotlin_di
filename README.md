# Kotlin DI サンプル（Koin使用）

このプロジェクトは、KotlinでKoinライブラリを使った依存性注入（DI: Dependency Injection）を体験するためのサンプルアプリケーションです。

## プロジェクト構成

```
kotlin-di/
├── build.gradle.kts          # Gradleビルド設定（Koin依存関係含む）
├── settings.gradle.kts
├── gradle.properties
└── src/main/kotlin/com/example/
    ├── Main.kt               # メインアプリケーション
    ├── model/
    │   └── User.kt          # ユーザーデータモデル
    ├── repository/
    │   └── UserRepository.kt # データ層（インターフェース・実装）
    ├── service/
    │   └── UserService.kt    # ビジネスロジック層
    └── di/
        └── AppModule.kt      # Koin DIモジュール定義
```

## Koinとは？

KoinはKotlin専用に設計された軽量なDIフレームワークです。以下の特徴があります：

- **シンプル**: アノテーション不要、DSLで直感的に記述
- **軽量**: リフレクション不使用で高速
- **Kotlinネイティブ**: Kotlinの機能を最大限活用

## このサンプルで学べること

### 1. DIの基本概念

**従来の方法（DIなし）:**
```kotlin
class UserService {
    private val repository = UserRepositoryImpl()  // 直接インスタンス化
}
```

**DIを使った方法:**
```kotlin
class UserService(private val repository: UserRepository) {
    // コンストラクタで受け取る（Koinが自動注入）
}
```

### 2. Koinモジュールの定義

`src/main/kotlin/com/example/di/AppModule.kt:7-14` でDIコンテナに登録するクラスを定義：

```kotlin
val appModule = module {
    single<UserRepository> { UserRepositoryImpl() }
    single { UserService(get()) }
}
```

- `single`: シングルトンスコープ（アプリ全体で1インスタンス）
- `get()`: 他の依存性を自動解決

### 3. Koinの初期化と使用

`src/main/kotlin/com/example/Main.kt:12-14` でKoinを起動：

```kotlin
startKoin {
    modules(appModule)
}
```

`src/main/kotlin/com/example/Main.kt:18` で依存性を注入：

```kotlin
val userService: UserService by inject(UserService::class.java)
```

## 実行方法

### Gradleを使って実行

```bash
./gradlew run
```

Windowsの場合:
```bash
gradlew.bat run
```

### ビルドのみ

```bash
./gradlew build
```

## 実行結果の例

```
=================================
  Koin DI サンプルアプリケーション
=================================

[1] Koinコンテナを初期化しています...
✓ Koinコンテナが起動しました

[2] UserServiceを取得しています...
✓ UserServiceが注入されました

[3] サービスを使用しています...

[Repository] すべてのユーザーを取得しています...

=== すべてのユーザー一覧 ===
1: 太郎 (taro@example.com)
2: 花子 (hanako@example.com)
3: 次郎 (jiro@example.com)

[Repository] ID: 1 のユーザーを取得しています...

=== ユーザー詳細 (ID: 1) ===
名前: 太郎
メール: taro@example.com

登録ユーザー数: 3人

[4] Koinコンテナを停止しています...
✓ Koinコンテナが停止しました
```

## DIのメリット

1. **疎結合**: クラス間の依存関係が弱くなる
2. **テスト容易性**: モックやスタブに簡単に差し替え可能
3. **保守性**: 実装の変更が他のコードに影響しにくい
4. **再利用性**: コンポーネントの再利用が簡単

## 次のステップ

このサンプルを拡張してみましょう：

- 別の`UserRepository`実装（例: DatabaseUserRepository）を作成して切り替える
- `factory`スコープを使った毎回新しいインスタンスの作成を試す
- Koinのテスト機能を使ったユニットテストを書く
- Androidアプリケーションでの利用を試す

## 参考リンク

- [Koin公式ドキュメント](https://insert-koin.io/)
- [Koin GitHub](https://github.com/InsertKoinIO/koin)
