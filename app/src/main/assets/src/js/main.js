// src/js/main.js
// ═══════════════════════════════════════════════════════════════
//  WORLDMOBILE — Main Entry Point Module
// ═══════════════════════════════════════════════════════════════

import { DESIGN, PHYSICS, PATHS, PLAYER_ANIMS, MP4_ANIMS, COMBAT, ROSTER, ROSTER_KEYS, STAGE_FILES } from './config.js';

export class WorldMobileApp {
  constructor(canvas) {
    this.canvas = canvas;
    this.ctx = canvas ? canvas.getContext('2d') : null;
    this.config = { DESIGN, PHYSICS, PATHS, PLAYER_ANIMS, MP4_ANIMS, COMBAT, ROSTER, ROSTER_KEYS, STAGE_FILES };
    this.activeRoster = ROSTER_KEYS;
    this.init();
  }

  init() {
    if (this.canvas) {
      this.canvas.width = DESIGN.W;
      this.canvas.height = DESIGN.H;
    }
  }

  getConfig() {
    return this.config;
  }
}

export function initWorldMobile(canvasElement) {
  const canvas = canvasElement || document.getElementById('gameCanvas') || document.querySelector('canvas');
  const app = new WorldMobileApp(canvas);
  window.WorldMobile = app;
  return app;
}

// Auto-initialize if canvas is found
if (typeof document !== 'undefined') {
  if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', () => initWorldMobile());
  } else {
    initWorldMobile();
  }
}
