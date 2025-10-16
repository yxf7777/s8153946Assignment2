package com.example.s8153946assignment2.util

// 用来统一表示数据加载状态的封装类
sealed class Resource<out T> {
    // 加载状态
    class Loading<out T> : Resource<T>()

    // 成功状态（包含返回数据）
    data class Success<out T>(val data: T) : Resource<T>()

    // 错误状态（包含错误信息）
    data class Error(val message: String) : Resource<Nothing>()
}
