package com.privateguard.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "permission_logs")
data class AppPermissionLog(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val appName: String,
    val packageName: String,
    val permission: String,
    val timestamp: Long = System.currentTimeMillis(),
    val riskLevel: String = "NORMAL", // NORMAL, WARNING, CRITICAL
    val isSuspicious: Boolean = false,
    val appIcon: String = ""
)