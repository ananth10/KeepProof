package com.ananth.keepproof

/**
 * Base class for common tests that need a real platform runtime: Compose UI tests and Android
 * `Bundle`-backed saved state. On Android host tests it runs under Robolectric; on iOS it runs
 * natively.
 */
expect abstract class PlatformTest()
