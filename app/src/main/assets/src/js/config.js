// src/js/config.js
// ═══════════════════════════════════════════════════════════════
//  WORLDMOBILE — Central Configuration
//
//  1.  What does it do?   Single source of truth for every constant.
//  2.  What does it own?  All frozen config objects.
//  3.  What does it need? Nothing — zero imports.
//  4.  What does it input?  Nothing at runtime.
//  5.  What does it output? Exported frozen objects.
//  6.  What does it connect to? Every module imports from here.
//  7.  What does it help?  Eliminates magic numbers, drives data-first design.
//  8.  What does it return? DESIGN, PHYSICS, PATHS, ANIMS, COMBAT, ROSTER, STAGES.
//  9.  What does it start?  Nothing — static module.
//  10. What does it finish? Nothing — static module.
// ═══════════════════════════════════════════════════════════════

// ── Canvas / design space ────────────────────────────────────────
// CSS viewport: 325×550. Canvas draws at 325×360 (fight area).
// DPR capped at 2 for Helio G25 performance.
export const DESIGN = Object.freeze({
  W:       325,
  H:       360,
  FLOOR_Y: 290,
  DPR_CAP: 2,
});

// ── Physics ──────────────────────────────────────────────────────
export const PHYSICS = Object.freeze({
  GRAVITY:   0.55,
  JUMP_VEL: -10.0,
  WALK_SPD:  2.4,
  RUN_SPD:   5.0,
  FRICTION:  0.82,
});

// ── Asset paths (relative to index.html) ─────────────────────────
export const PATHS = Object.freeze({
  PLAYER_FRAMES: 'assets/sprites/fighter/flaming/east',
  MP4_FRAMES:    'assets/sprites/fighter/east/mp4_frames',
  OPPONENTS:     'assets/sprites/opponents',
  STAGES:        'assets/sprites/stages/backgrounds',
});

// ── Player (flaming fighter) animation registry ───────────────────
// Sourced directly from BLAZEFIST config — verified frame counts.
// loop:false anims return to idle automatically via Animator.onFinish.
export const PLAYER_ANIMS = Object.freeze({
  idle:       { frames: 8,  fps: 8,  loop: true  },
  walk:       { frames: 8,  fps: 10, loop: true  },
  run:        { frames: 8,  fps: 14, loop: true  },
  jab:        { frames: 3,  fps: 20, loop: false },
  punch:      { frames: 6,  fps: 16, loop: false },
  kick:       { frames: 6,  fps: 14, loop: false },
  cross:      { frames: 6,  fps: 16, loop: false },
  uppercut:   { frames: 7,  fps: 14, loop: false },
  roundhouse: { frames: 7,  fps: 12, loop: false },
  headbutt:   { frames: 11, fps: 12, loop: false },
  jump:       { frames: 8,  fps: 14, loop: false },
  victory:    { frames: 13, fps: 8,  loop: true  },
});

// ── MP4-derived overlay animations ───────────────────────────────
// Frames extracted from video at build time via scripts/extract_frames.py.
// Used as canvas overlay effects during specials/finishers.
export const MP4_ANIMS = Object.freeze({
  fire1:     { frames: 6, fps: 14, label: 'FIRE RUSH'    },
  fire2:     { frames: 6, fps: 14, label: 'INFERNO'      },
  fire3:     { frames: 6, fps: 14, label: 'FLAME BURST'  },
  fire4:     { frames: 6, fps: 14, label: 'SOLAR BLAST'  },
  normalrun: { frames: 6, fps: 14, label: 'DASH'         },
  combo32:   { frames: 6, fps: 18, label: '32 HIT COMBO' },
  tiger:     { frames: 6, fps: 14, label: 'TIGER STRIKE' },
  ultimate:  { frames: 6, fps: 10, label: 'ULTIMATE'     },
});

// ── Combat constants ──────────────────────────────────────────────
export const COMBAT = Object.freeze({
  PLAYER_REACH:    90,   // px
  ENEMY_REACH:     75,   // px
  JAB_DMG:          8,
  PUNCH_DMG:       14,
  KICK_DMG:        18,
  CROSS_DMG:       16,
  UPPERCUT_DMG:    20,
  ROUNDHOUSE_DMG:  22,
  HEADBUTT_DMG:    26,
  SPECIAL_DMG:     45,
  COMBO_WINDOW:   420,   // ms to land next combo link
  ATTACK_LOCK:    260,   // ms fighter locked in attack anim
  KO_PAUSE:      2200,   // ms hold before next round
  HEAL_ON_WIN:     20,
  SUPER_COOLDOWN: 6000,  // ms
  BLOCK_ABSORB:   0.12,  // fraction of damage through block
  ROUNDS_TO_WIN:    2,
  ROUND_TIME:      99,   // seconds
});

// ── Fighter roster ────────────────────────────────────────────────
// img loaded from PATHS.OPPONENTS/{key}.png
export const ROSTER = Object.freeze({
  persian:  { name:'XERXES',  title:'Persian Warlord',    origin:'Ancient Persia 480 BC', style:'Sword & Shield',    hp:110, atk:85, spd:75, def:90,  color:'#C47A1E', special:'Solar Fury'     },
  finnish:  { name:'TAPIO',   title:'Crusader Knight',    origin:'Finland 1250 AD',       style:'Armored Brawler',   hp:120, atk:90, spd:65, def:95,  color:'#8B4513', special:'Iron Tempest'   },
  scottish: { name:'ANGUS',   title:'Highland Warrior',   origin:'Scotland 1314 AD',      style:'Kilt & Chain',      hp:115, atk:88, spd:70, def:85,  color:'#228B22', special:'Thistle Storm'  },
  korean:   { name:'JOON',    title:'Joseon Champion',    origin:'Korea 1598 AD',         style:'Boxing & Grapple',  hp:100, atk:92, spd:88, def:75,  color:'#4169E1', special:'Dragon Rush'    },
  kenyan:   { name:'OTIENO',  title:'Maasai Warrior',     origin:'Kenya 1880 AD',         style:'Stick Fighting',    hp:105, atk:87, spd:92, def:70,  color:'#CC2200', special:'Savanna Strike' },
  wizard:   { name:'ALDRIC',  title:'Battle Mage',        origin:'Unknown Realm',         style:'Arcane Combat',     hp:90,  atk:95, spd:78, def:72,  color:'#7B2FBE', special:'Arcane Blast'   },
  egyptian: { name:'SENEB',   title:"Pharaoh's Champion", origin:'Egypt 1274 BC',         style:'Khopesh Dueling',   hp:100, atk:88, spd:82, def:80,  color:'#DAA520', special:'Sand Vortex'    },
  rogue:    { name:'KADE',    title:'Time Rogue',         origin:'Unknown 1942 AD',       style:'Street Fighting',   hp:95,  atk:90, spd:90, def:72,  color:'#8B0000', special:'Rogue Strike'   },
  ogre:     { name:'GORM',    title:'Orc Berserker',      origin:'Dark Realm',            style:'Axe Berserker',     hp:140, atk:98, spd:55, def:100, color:'#4A7A4A', special:'Battlecry'      },
  brazilian:{ name:'RENZO',   title:'MMA Champion',       origin:'Brazil 2024 AD',        style:'BJJ & Muay Thai',   hp:105, atk:90, spd:85, def:80,  color:'#009C3B', special:'Ground & Pound' },
});

export const ROSTER_KEYS = Object.freeze(Object.keys(ROSTER));

// ── Stage list ────────────────────────────────────────────────────
export const STAGE_FILES = Object.freeze([
  'stage1.png','stage2.png','stage3.png','stage4.png','stage5.png',
  'stage6.png','stage7.png','stage8.png','stage9.png',
]);
