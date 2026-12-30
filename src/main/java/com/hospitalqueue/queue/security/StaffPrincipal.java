package com.hospitalqueue.queue.security;

public record StaffPrincipal(String email, Long hospitalId, String role) {
}