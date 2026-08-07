// ═══════════════════════════════════════════════════════════
//  META-DEV ENGINE — Service Worker
//  Converted from: android.application + secrets Gradle plugins
//  Room DB → IndexedDB (handled in app)
//  Secrets plugin → config.js excluded from cache (see NEVER_CACHE)
//  google.services → Firebase JS SDK loaded on demand (not cached)
// ═══════════════════════════════════════════════════════════

const CACHE_VERSION = 'meta-dev-v1';

// ── Tier 1: Shell — cache on install, serve forever ─────────
const SHELL_ASSETS = [
  '/work/',
  '/work/index.html',
  '/work/manifest.json',
  '/work/assets/icons/icon-192.png',
  '/work/assets/icons/icon-512.png',
];

// ── Tier 2: Game assets — cache on first fetch ───────────────
const ASSET_PREFIXES = [
  '/work/assets/sprites/',
  '/work/assets/audio/',
  '/work/assets/tilemaps/',
  '/work/assets/data/',
];

// ── NEVER cached — secrets, API calls, Firebase ──────────────
const NEVER_CACHE = [
  '/work/config.js',          // Gemini API key — replaces secrets Gradle plugin
  'googleapis.com',
  'firebaseio.com',
  'generativelanguage.googleapis.com',
  'identitytoolkit.googleapis.com',
];

// ── Install: pre-cache shell ─────────────────────────────────
self.addEventListener('install', event => {
  event.waitUntil(
    caches.open(CACHE_VERSION).then(cache => cache.addAll(SHELL_ASSETS))
  );
  self.skipWaiting();
});

// ── Activate: purge old caches ───────────────────────────────
self.addEventListener('activate', event => {
  event.waitUntil(
    caches.keys().then(keys =>
      Promise.all(
        keys
          .filter(k => k !== CACHE_VERSION)
          .map(k => caches.delete(k))
      )
    )
  );
  self.clients.claim();
});

// ── Fetch: tiered strategy ───────────────────────────────────
self.addEventListener('fetch', event => {
  const url = event.request.url;

  // Block: never cache secrets or live API routes
  if (NEVER_CACHE.some(pattern => url.includes(pattern))) {
    event.respondWith(fetch(event.request));
    return;
  }

  // Shell assets: cache-first
  const isShell = SHELL_ASSETS.some(path => url.endsWith(path) || url.includes('/work/index.html'));
  if (isShell) {
    event.respondWith(
      caches.match(event.request).then(cached => cached || fetch(event.request))
    );
    return;
  }

  // Game assets: cache-first, auto-add on miss
  const isGameAsset = ASSET_PREFIXES.some(prefix => url.includes(prefix));
  if (isGameAsset) {
    event.respondWith(
      caches.open(CACHE_VERSION).then(async cache => {
        const cached = await cache.match(event.request);
        if (cached) return cached;
        const response = await fetch(event.request);
        if (response.ok) cache.put(event.request, response.clone());
        return response;
      })
    );
    return;
  }

  // Everything else: network-first, fallback to cache
  event.respondWith(
    fetch(event.request).catch(() => caches.match(event.request))
  );
});

// ── Message: force cache refresh from app ───────────────────
self.addEventListener('message', event => {
  if (event.data === 'SKIP_WAITING') self.skipWaiting();
  if (event.data === 'CLEAR_CACHE') {
    caches.delete(CACHE_VERSION).then(() => {
      caches.open(CACHE_VERSION).then(cache => cache.addAll(SHELL_ASSETS));
    });
  }
});
