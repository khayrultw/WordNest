package com.kht.testapp.di

import org.koin.core.module.Module

/**
 * Platform-specific Koin module providing platform implementations.
 * Each platform provides its own AudioPlayer implementation.
 */
expect fun platformModule(): Module

