package fr.lachemoilagrappe.domain.model

enum class CallDecision {
    ALLOWED,
    REJECTED,
    REJECTED_TELEMARKETER,
    REJECTED_HIDDEN,
    REJECTED_FOREIGN,
    BLOCKED
}
