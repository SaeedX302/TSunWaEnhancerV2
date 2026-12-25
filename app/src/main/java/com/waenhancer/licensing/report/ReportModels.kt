package com.waenhancer.licensing.report

import android.content.Context
import android.content.Intent
import android.net.Uri
import java.io.File

enum class IssueKind {
    BUG, ERROR, MALFUNCTION, FEATURE;

    fun prefixedTitle(title: String): String {
        val prefix = when (this) {
            BUG -> "[Bug]"
            ERROR -> "[Error]"
            MALFUNCTION -> "[Malfunction]"
            FEATURE -> "[Feature]"
        }
        return "$prefix $title"
    }
}

data class ReportHook(
    val name: String,
    val className: String,
    val category: String,
    val status: String,
    val error: String?
)

data class ReportTarget(
    val packageName: String,
    val appName: String,
    val versionName: String,
    val runtimeStatus: String,
    val bridgeStatus: String,
    val injectionEvidence: String,
    val scopeState: String,
    val initializationError: String?,
    val hooks: List<ReportHook>
)

object ReportLogin {
    data class Login(val label: String)
    data class Issue(
        val id: Int,
        val issueUrl: String,
        val status: String,
        val title: String,
        val createdAt: String,
        val closedAt: String?
    )
    sealed class IssuesResult {
        class Loaded(val issues: List<Issue>) : IssuesResult()
        object Failed : IssuesResult()
        object SessionExpired : IssuesResult()
    }

    @JvmStatic fun isLoggedIn(context: Context): Boolean = false
    @JvmStatic fun login(context: Context): Login? = null
    @JvmStatic fun currentUser(context: Context): String? = null
    @JvmStatic fun loadMyIssues(context: Context): IssuesResult = IssuesResult.Failed
    @JvmStatic fun logout(context: Context) {}
    @JvmStatic fun clear(context: Context) {}
    @JvmStatic fun newToken(): String = java.util.UUID.randomUUID().toString()
    @JvmStatic fun loginIntent(token: String): Intent = github()
    @JvmStatic fun addDeviceSlotIntent(): Intent = github()

    private fun github(): Intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/SaeedX302/TSunWaEnhancerV2/issues")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
}

object TelegramLoginFlow {
    sealed class Outcome {
        class LoggedIn(val label: String) : Outcome()
        class LicenseConflict(val licenseUsername: String) : Outcome()
        object TimedOut : Outcome()
    }
    @JvmStatic fun await(context: Context, token: String): Outcome = Outcome.TimedOut
}

object ReportSubmission {
    data class Request(
        val kind: IssueKind,
        val title: String,
        val description: String,
        val details: List<Pair<String, String>>,
        val targets: List<ReportTarget>,
        val settingsSections: List<Pair<String, String>>,
        val journalFile: () -> File
    )
    sealed class Progress {
        class Preparing(val appName: String, val index: Int, val count: Int, val fraction: Float) : Progress()
        class Submitting(val fraction: Float) : Progress()
    }
    sealed class Outcome {
        object Sent : Outcome()
        object RateLimited : Outcome()
        class Rejected(val message: String) : Outcome()
        object Unconfirmed : Outcome()
        class LogsUnavailable(val appName: String) : Outcome()
        class NoSession(val fallbackMessage: String) : Outcome()
        class SessionExpired(val fallbackMessage: String) : Outcome()
    }

    @JvmStatic
    fun submit(context: Context, request: Request, onProgress: (Progress) -> Unit): Outcome =
        Outcome.Rejected("Send feedback at https://github.com/SaeedX302/TSunWaEnhancerV2/issues")
}
