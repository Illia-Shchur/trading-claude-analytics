# GOLD — Fallen Knives — 2026-11-19 15:30

## 1. Decision snapshot

| Decision field | Reading |
| --- | --- |
| Asset / framework | GOLD · Fallen Knives |
| Report time | 2026-11-19 15:30 (America/New_York) |
| Verdict | • EXIT — Stand aside on accumulation (adjusted 6/20, 0/8 gates). If PAXG is still held, exit it: the 3800 catastrophic stop fired on Nov 14/18 and may not be lowered. |
| Adjusted score | **6/20** (mechanical 7, raw 5.5) |
| Confirmation gates | 0/8 active passed |
| Position | ⚠️ EXPIRED · quantity unavailable GOLD |
| Deployment | 0% deployed · 100% dry |
| Primary action | **VERIFY_THEN_EXIT_IF_HELD** — Catastrophic tier breached; enforce, never widen; verify quantity because the ledger is EXPIRED/UNEXPLAINED. |

## 2. Market, evidence, and data quality

| Measure | Value | Status | Confidence | As of | Reading / source |
| --- | --- | --- | --- | --- | --- |
| Canonical spot | $3,668.94/oz | ✅ AVAILABLE | — | 2026-11-19T20:13:52Z | Median of three live, synchronized XAU quotes (Swissquote mid 3668.94, gold-api 3669.60, GC=F 3667.30); spread 0.063%. PAXG execution median 3659.17 trades at a 0.27% discount.<br>Sources: [swissquote](https://forex-data-feed.swissquote.com/public-quotes/bboquotes/instrument/XAU/USD), [goldapi](https://api.gold-api.com/price/XAU), [yahoo_gc](https://query1.finance.yahoo.com/v8/finance/chart/GC%3DF?interval=1m&range=1d) |
| All-time high | $5,586.2/oz | ✅ AVAILABLE | — | 2026-01-26 | All-time high in the deterministic history (all_time_verified in prior runs; unchanged).<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Drawdown from ATH | 34.32% | ✅ AVAILABLE | — | 2026-11-19T20:13:52Z | 1 - 3668.94/5586.2 (compute drawdown).<br>Sources: [swissquote](https://forex-data-feed.swissquote.com/public-quotes/bboquotes/instrument/XAU/USD), [goldapi](https://api.gold-api.com/price/XAU), [yahoo_gc](https://query1.finance.yahoo.com/v8/finance/chart/GC%3DF?interval=1m&range=1d) |
| ADR-5 | $82.74 | ✅ AVAILABLE | — | 2026-11-19 | Five full sessions Nov 13-19 (Nov 19 still in session at fetch; range may widen).<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Brent | $89.67/bbl | ✅ AVAILABLE | — | 2026-11-19 | -6.42% over 5 sessions<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| BTC RV30 | 44.02% | ✅ AVAILABLE | — | 2026-11-19 | BTC 365-day annualization; like-for-like ratio 0.67x, tool-mixed ratio 0.56x — both >0.5x.<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Daily rsi14 | 26.25 RSI | ✅ AVAILABLE | — | 2026-11-19 | 0.5th percentile vs 2y (context only)<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Dry-powder yield | 4.15% | ✅ AVAILABLE | — | 2026-11-19 | 13-week T-bill (^IRX)<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Dxy | 103.88 index | ✅ AVAILABLE | — | 2026-11-19 | +0.69% over 5 sessions<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Fed funds effective | 3.88% | ✅ AVAILABLE | — | 2026-11-17 | December hike ~95% priced (CME FedWatch via CNBC)<br>Sources: [fred](https://fred.stlouisfed.org/graph/fredgraph.csv?id=DFII10), [cnbc_yields](https://www.cnbc.com/amp/2026/11/19/us-treasury-yields-investors-us-economy.html) |
| Gold RV30 | 24.45% | ✅ AVAILABLE | — | 2026-11-19 | 63.8th percentile vs 2y<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| 200-day MA | $4,451.44/oz | ✅ AVAILABLE | — | 2026-11-19 | Spot 17.6% below; 20-session slope -1.85% (falling)<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Ma50d | $4,128.3/oz | ✅ AVAILABLE | — | 2026-11-19 | Spot 11.1% below; 50dma below 200dma<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Nominal yield10y | 5.085% | ✅ AVAILABLE | — | 2026-11-19 | CNBC intraday 5.085%; Yahoo ^TNX 5.06<br>Sources: [cnbc_yields](https://www.cnbc.com/amp/2026/11/19/us-treasury-yields-investors-us-economy.html), [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| 10-year real yield | 2.89% | ✅ AVAILABLE | — | 2026-11-17 | Up from 2.39% on Aug 13; 2.78% on Nov 10<br>Sources: [fred](https://fred.stlouisfed.org/graph/fredgraph.csv?id=DFII10) |
| 200-week SMA | $3,046.61/oz | ✅ AVAILABLE | — | 2026-11-19 | Spot 20.43% above; gate-6 upper proximity boundary 3290.34<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Spx | 7,181.23 index | ✅ AVAILABLE | — | 2026-11-19 | -5.42% over 5 sessions<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Trailing 2w change pct | -10.81% | ✅ AVAILABLE | — | 2026-11-19T20:13:52Z | GC Nov 5 close 4113.5 -> canonical 3668.94<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json), [swissquote](https://forex-data-feed.swissquote.com/public-quotes/bboquotes/instrument/XAU/USD) |
| Vix | 27.64 index | ✅ AVAILABLE | — | 2026-11-19 | +47.8% over 5 sessions<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Weekly RSI-14 | 37.9 RSI | ✅ AVAILABLE | — | week starting 2026-11-09 (completed) | 261 completed closes; in-progress week reads 33.0 (not scored)<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |

**Regime:** • active downtrend — below a falling 200dma and printing 14-month lower lows — Active downtrend: Yes; Daily rsi14: 26.25; Label: active downtrend — below a falling 200dma and printing 14-month lower lows; Ma200 falling: Yes; Ma200 slope 20 pct: -1.85%; PAXG above sma20 50 100: No; Price below ma200: Yes; Trend residual: shift 6 points Rally -> Retest/Bear and widen downside bands (below major MA AND lower lows)

### Spot reconciliation

**✅ AVAILABLE** — median of three synchronized live XAU quotes; PAXG execution panel reconciled separately; spread 0.0627%

| Instrument | Value | State | Sources |
| --- | --- | --- | --- |
| XAU/USD Swissquote (mid) | $3,668.94/oz | • live 20:13:52Z | [swissquote](https://forex-data-feed.swissquote.com/public-quotes/bboquotes/instrument/XAU/USD) |
| XAU gold-api | $3,669.6/oz | • live 20:13:34Z | [goldapi](https://api.gold-api.com/price/XAU) |
| GC=F COMEX Dec | $3,667.3/oz | • live 20:03:40Z | [yahoo_gc](https://query1.finance.yahoo.com/v8/finance/chart/GC%3DF?interval=1m&range=1d) |
| GC=F / MGC=F daily bar | $3,664.1/oz | • EXCLUDED — frozen bar close | [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| PAXGUSDT Binance (mid) | $3,663.73/PAXG | ✅ live | [binance](https://api.binance.com/api/v3/ticker/bookTicker?symbol=PAXGUSDT) |
| PAXGUSD Kraken (mid) | $3,659.13/PAXG | ✅ live | [kraken](https://api.kraken.com/0/public/Ticker?pair=PAXGUSD) |
| PAXG-USD Coinbase (mid) | $3,659.22/PAXG | ✅ live | [coinbase](https://api.exchange.coinbase.com/products/PAXG-USD/ticker) |
| PAXG CoinGecko | $3,657.88/PAXG | ✅ live | [coingecko](https://api.coingecko.com/api/v3/simple/price?ids=pax-gold&vs_currencies=usd&include_last_updated_at=true) |

> All three XAU quotes fall within 11 minutes of each other and within 2h of publication; inter-source spread 0.063% (<0.5%), so no dual-extreme EV is required. Frozen Yahoo GC=F/MGC=F bar closes (3664.1/3663.8) are excluded from the median by rule. PAXG median 3659.17 (Binance mid 3663.73, Kraken mid 3659.13, Coinbase mid 3659.22, CoinGecko 3657.88), a 0.27% discount to XAU.

### Evidence inputs

| Input | Value | Status | Confidence | As of | Rationale / source |
| --- | --- | --- | --- | --- | --- |
| Central banks | 321 tonnes | ✅ AVAILABLE | MEDIUM | 2026-09-30 | Q3 2026 official-sector purchases 321t, strongest quarter since Q4 2024; 675t YTD through September.<br>Sources: [wgc_cb](https://www.kucoin.com/news/flash/world-gold-council-q3-2026-global-gold-etfs-see-211-ton-net-inflow-central-bank-purchases-hit-2024-high) |
| Correlation | 0.3518 Pearson correlation | ✅ AVAILABLE | MEDIUM | 2026-11-18 | compute corr: 29 daily log returns over 30 aligned sessions (Oct 8-Nov 18), GLD vs ^GSPC; label mild; no >0.7 surcharge; Phase-2 corr<0.8 condition true.<br>Sources: [yahoo_series](https://query1.finance.yahoo.com/v8/finance/chart/GLD?interval=1d&range=6mo) |
| COT managed-money net long | 112,341 managed-money net-long contracts | ✅ AVAILABLE | HIGH | 2026-11-10 | Managed money 127,406 long / 15,065 short = 112,341 net, +8,727 WoW; net long has fallen from the 144,747 Aug 25 peak by 32,406 over eleven weeks (a grind, never a >=20-30K or >=15% weekly flush). Nov 17 data (covering the Nov 12-18 break) is not yet published.<br>Sources: [cftc](https://www.cftc.gov/files/dea/history/fut_disagg_txt_2026.zip) |
| GLD holdings | 1,044.12 tonnes | ✅ AVAILABLE | MEDIUM | 2026-11-18 | 1,044.12t (secondary Jin10 print) vs 1,056.27t on Oct 5 (MacroMicro): -12.15t; ETFdb 1-month net flows -US$1.53bn. Issuer page renders client-side and could not be read directly this run.<br>Sources: [gld_jin10](https://longbridge.com/en/news/306030435), [gld_macromicro](https://en.macromicro.me/series/3069/gold-spdr-gold-trust-etf-tonnes), [etfdb_gld](https://etfdb.com/etf/GLD/) |
| Global etf | 4,275 tonnes | ✅ AVAILABLE | HIGH | 2026-10-31 | October +US$2.7bn, fourth consecutive monthly inflow, record 4,275t; North America the only outflow region (-US$512mn). November not yet published.<br>Sources: [wgc_etf](https://www.gold.org/goldhub/research/gold-etfs-holdings-and-flows/2026/11) |
| Macro | hostile | ✅ AVAILABLE | HIGH | 2026-11-19 | Hawkish FOMC minutes (Nov 18) pushed December-hike odds to ~95%; 10y 5.085%, 10y real 2.89%; VIX 27.6 (+48% 5d) with SPX -5.4% 5d; DXY firmer; Brent -6.4% 5d.<br>Sources: [cnbc_yields](https://www.cnbc.com/amp/2026/11/19/us-treasury-yields-investors-us-economy.html), [fred](https://fred.stlouisfed.org/graph/fredgraph.csv?id=DFII10), [snapshot](data/runs/20261119-2011-449cb056/snapshot.json), [mitrade](https://www.mitrade.com/insights/commodity-analysis/gold/gold-breaks-14-low-hawkish-fed-minutes) |
| PAXG spot | $3,659.17/PAXG | ✅ AVAILABLE | HIGH | 2026-11-19T20:13:39Z | Median of Binance 3663.73, Kraken 3659.13, Coinbase 3659.22, CoinGecko 3657.88; 0.16% panel spread; 0.27% below XAU.<br>Sources: [binance](https://api.binance.com/api/v3/ticker/bookTicker?symbol=PAXGUSDT), [kraken](https://api.kraken.com/0/public/Ticker?pair=PAXGUSD), [coinbase](https://api.exchange.coinbase.com/products/PAXG-USD/ticker), [coingecko](https://api.coingecko.com/api/v3/simple/price?ids=pax-gold&vs_currencies=usd&include_last_updated_at=true) |
| Sentiment | — | — NOT_COVERED | NONE | 2026-11-19 | No validated daily gold fear instrument; measured fallback scores 2. GVZ 28.56 (86.7th pct) and PHYS -0.25% discount (72.3rd pct) are disclosed context only and never scored.<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Underlying spot | $3,668.94/oz | ✅ AVAILABLE | HIGH | 2026-11-19T20:13:52Z | Three synchronized live XAU quotes, 0.063% spread.<br>Sources: [swissquote](https://forex-data-feed.swissquote.com/public-quotes/bboquotes/instrument/XAU/USD), [goldapi](https://api.gold-api.com/price/XAU), [yahoo_gc](https://query1.finance.yahoo.com/v8/finance/chart/GC%3DF?interval=1m&range=1d) |
| Valuation | 34.32% | ✅ AVAILABLE | HIGH | 2026-11-19T20:13:52Z | Drawdown 34.32% from the 5586.2 ATH. Low-vol adaptation unavailable: gold RV30 24.45% vs BTC RV30 44.02% = 0.56x as printed (0.67x like-for-like at a common annualization), both above the <=0.5x bar. Standard fallback band >=30% -> 1.<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Volume flush | 181,513 contracts | ✅ AVAILABLE | MEDIUM | 2026-11-19 (in session) | Latest GC=F session 181,513 contracts vs trailing-90 top-decile bar 215,643 and 30d mean+3sigma 268,700: no flush. Nov 12 (229,442) was top-decile but is a week old and outside the 24h window; Nov 18 prints a value identical to Nov 17 (160,399), a likely vendor duplicate, so it is not credited either way.<br>Sources: [yahoo_series](https://query1.finance.yahoo.com/v8/finance/chart/GLD?interval=1d&range=6mo), [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |
| Weekly RSI-14 | 37.9 RSI-14 | ✅ AVAILABLE | HIGH | week starting 2026-11-09 (completed) | Wilder RSI-14 from 261 completed Monday-boundary weekly GC=F closes; 37.9 <=40 -> 2. The in-progress week (33.0) is excluded per the in-progress-bar caution; 2.1 points from the 40 edge (not within 2).<br>Sources: [snapshot](data/runs/20261119-2011-449cb056/snapshot.json) |

**Data gaps:** 5 · **stale inputs:** 3 · **out of scope:** 3

**Data gaps**

- **gold_sentiment_daily** — — NOT_COVERED — Framework fallback leg=2; GVZ/PHYS remain unscored context.
- **position_snapshot** — ⚠️ STALE — EXPIRED (96/137 days) and custody UNEXPLAINED: no position figure; cold start for unlocks; exit audit is conditional.
- **gld_official_tonnes** — ⚠️ DATA_LIMITED — Issuer page did not render; GLD tonnes taken from two secondary series plus ETFdb flows — holder leg (b) and gate 8 marked conservatively.
- **cot_post_break** — ⚠️ DATA_LIMITED — Latest COT (Nov 10) predates the Nov 12-19 break; a washout, if any, is unobserved until the next release.
- **fred_in_tool** — ✅ AVAILABLE — Snapshot's FRED legs errored (RST_STREAM); DFII10/DGS10/DFF re-fetched directly from fredgraph CSV.

**Stale inputs**

- Ledger holdings_as_of 2026-07-05 and generated_at 2026-08-15 — EXPIRED; no attestation this session.
- Central-bank buying is Q3 (through September) data; October/November official-sector figures not yet published.
- Tool calendar-tier1.json entries are >30 days stale and carry no PCE entry; the tier-1 window was verified against BEA, BLS and the NY Fed calendar instead.

**Out of scope**

- PAXG issuer solvency, bar-level allocation audit, and off-exchange custody verification are not independently audited in this report.
- No exchange order was changed or cancelled by this analysis; recommendations are not executions.
- Gold has no crypto perpetual-funding, liquidation, or on-chain-reserve analogue; only documented gold substitutions receive credit.

## 3. Score and confirmation gates

| Component | Score | Maximum | Interpretation |
| --- | --- | --- | --- |
| Capitulation | 0 | 3 | Mechanical component |
| Holder | 1.5 | 3 | Mechanical component |
| Momentum | 2 | 4 | Mechanical component |
| Sentiment | 2 | 5 | Mechanical component |
| Valuation | 1 | 5 | Mechanical component |

| Total | Value | Meaning |
| --- | --- | --- |
| Mechanical score | 7 | Legs plus penalties |
| Raw score | 5.5 | Mechanical plus discretion (-1) |
| Adjusted score | **6/20** | Decision score |
| Rounding | half-up | Pinned convention |

**Penalties:** none

### Caps, ceilings, and line-state constraints

| Field | Cap / value | Reason |
| --- | --- | --- |
| Sentiment | 2 | Measured gold fallback after GVZ/PHYS rejection (2026-08-05) |
| Valuation | — | Low-vol adaptation unavailable (RV ratio >0.5x); standard drawdown band-set used, no documented pin below its max of 5 |
| Attainable ceiling | 17 | sentiment 2 (pinned) + momentum 4 + valuation 5 (standard band-set, unpinned) + capitulation 3 + holder 3 |
| Line states | — | P1A adjusted>=8 VACUOUS-BLOCKING (false on Aug 5/10/15 and Nov 19); P1B adjusted>=11 VACUOUS-BLOCKING; P2 adjusted>=15 LIVE-FALSE (ceiling 17); P3 mechanical>=17 LIVE-FALSE at the ceiling (requires every leg maxed); Override mechanical>=15 LIVE-FALSE, evaluated: N/A (no tagged deployed tranche); compound mechanical<8 LIVE-TRUE on three distinct dates (Aug 10, Aug 15, Nov 19) |

### Confirmation gates — 0/8 active passed

| # | State | Measurement / relight path |
| --- | --- | --- |
| 1 | • NOT PASSED | DARK [V] — COT managed money +8,727 WoW to 112,341 (Nov 10); relight needs a 20-30K or >=15% weekly washout, held or extended on the next print. Nov 17 data (Nov 20/23 release) is the first print to capture the Nov 12-18 break. |
| 2 | • NOT PASSED | DARK [V] — completed weekly RSI 37.9 (in-progress week 33.0); relight below 30, roughly another 6-8% weekly decline. |
| 3 | • NOT PASSED | DARK [V] — none-by-construction for gold (codified gold gate-3 rule); the standard >=50% drawdown bar is also unmet at 34.3%. |
| 4 | • NOT PASSED | DARK [V] — global gold ETFs +US$2.7bn in October (4th straight inflow); only North America out. Relight: multi-region trailing-month outflow among the worst of 12 months, corroborated by GLD tonnes. |
| 5 | • N/A | N/A [T] — Hash Ribbon does not apply to gold. |
| 6 | • NOT PASSED | DARK [T] — spot 20.43% above the 200-week SMA 3046.61; relight at <=3290.34 (-10.3%). |
| 7 | • NOT PASSED | DARK [V] — latest session volume below the trailing-90 top decile; Nov 12 top-decile print is a week old. Relight: a session >215,643 contracts or >268,700 (3 sigma). |
| 8 | • NOT PASSED | WATCH [V] ⚠️ — official-sector buying strong (Q3 321t) but GLD tonnes -12.15t since Oct 5 and US funds the only outflow region; relight needs GLD/US physical holdings stabilizing over 30 days alongside official buying. |
| 9 | • NOT PASSED | DARK [T] — hawkish minutes, ~95% December hike priced, 10y >5%, real yield 2.89%; relight needs a dovish repricing (e.g. PCE Nov 25 or NFP Dec 4 soft enough to pull hike odds below 50%). |

### Unlock thresholds

| Phase | Score / gate threshold |
| --- | --- |
| P1A | 3 |
| P1B | 5 |
| P2 | 6 |
| P3 | 7 |

**Alternate reading:** correlation 0.3518; surcharge off; [V] gates 0.

**Binding axis:** 2: score short 9; gates short 6 and [V] short 3 · 3: mechanical short 10; gates short 7 and [V] short 4 · 1A: score short 2 (adjusted 6 vs 8); gates short 3 and [V] short 2 — gates bind · 1B: score short 5; gates short 5 and [V] short 3 — gates bind

## 4. Probability matrix and expected value

| Scenario | Probability | Low | High | Midpoint | Rationale |
| --- | --- | --- | --- | --- | --- |
| Rally | 14% | $3,900/oz | $4,130/oz | $4,015/oz | Short-covering reclaim of the Nov 12-17 shelf (~3850-3900) toward the 50dma 4128 on a soft PCE/NFP that pulls December-hike odds down. |
| Range | 33% | $3,580/oz | $3,850/oz | $3,715/oz | Co-modal: chop between the broken shelf and the Aug resting-bid zone while the market waits for PCE (Nov 25), NFP (Dec 4) and FOMC (Dec 9). |
| Retest | 33% | $3,380/oz | $3,580/oz | $3,480/oz | Co-modal: hike delivered/validated, real yields hold near 2.9%, extension toward the September-2025 congestion zone. |
| Bear | 20% | $3,050/oz | $3,380/oz | $3,215/oz | Liquidation cascade with equities (VIX >27) and an outright tightening cycle; travel toward the 200-week SMA 3046.61 / gate-6 band top 3290. |

| EV field | Value |
| --- | --- |
| Arithmetic status | ✅ CHECKED |
| Probability sum | 1 |
| Stated EV | $3,579.45/oz |
| EV versus spot | -2.44% |

> compute ev: 0.14x4015=562.10; 0.33x3715=1225.95; 0.33x3480=1148.40; 0.20x3215=643.00; total 3579.45 (rel diff 0). EV-vs-spot contributions: Rally +1.320%, Range +0.414%, Retest -1.699%, Bear -2.475%, sum -2.44%. Sign carried by BOTH probability weight (Retest+Bear 53% vs Rally 14%) and Bear-band distance; Range and Retest tie as modal (33/33), so it is not purely geometry-driven, but the stance does not rest on the sign. Trailing two-week change -10.81% (negative EV during a negative move — no contradiction to disclose). D4: 6-10 baseline 20/35/30/15 -> 14/33/33/20 (Rally -6, Range -2, Retest +3, Bear +5; all <10pp) via the 6-point active-downtrend residual. Active downtrend: YES. Terminal vs extreme: Range is the co-modal terminal expectation; the expected path extreme sits in the Retest band 3380-3580, matching the bearish residual — no 'base' or 'floor' claim is made. EV calibration line (hand-counted from machine blocks): prior Aug-15 EV -1.18% vs realized -16.24% (4380.40 -> 3668.94) = correct; negative-sign streak now 13 distinct report dates, 12 resolved, 7 correct / 5 contradicted (58.3%) — majority-contradiction tripwire not met.

## 5. Deployment strategy

**Deployed:** 0% · **dry powder:** 100% · **throttle released:** no

| Phase | Size | State | Deployed | Entry | Stop | Prior stop | Time stop | Prior time stop | Channel | Channel regime | Canonical tag | Decision rationale |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 1A | 10% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P1A-GOLD-20261119-1530 | Adjusted 6 <8; 0/8 gates <3 and 0 [V] <2. D2 conviction path unavailable (score line unmet; gates short by 3, not 1). No ladder is authorized. |
| 1B | 15% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P1B-GOLD-20261119-1530 | Adjusted 6 <11; 0/8 gates; no tagged Phase 1A exists (the holding is UNTAGGED). |
| 2 | 30% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P2-GOLD-20261119-1530 | Adjusted 6 <15; 0/8 gates; corr 0.35 passes the <0.8 condition but nothing else does. |
| 3 | 45% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P3-GOLD-20261119-1530 | Mechanical 7 <17; 0/8 gates; no analyst channel may reach Phase 3. |

## 6. Position, custody, and execution controls

| Position field | Value |
| --- | --- |
| Status | ⚠️ EXPIRED |
| Asset | GOLD |
| Quantity | — |
| Dry powder | — |
| Basis reliable | yes |
| Average cost | — |
| Total cost basis | — |
| Custody | • UNEXPLAINED |
| Attribution | ⚠️ UNTAGGED |
| Active tags | None |

### Custody reconciliation

| Field | Value |
| --- | --- |
| Interpretation | Live balance 1.3293894 vs fill replay 1.5029894 PAXG (gap 0.1736) with no recorded transfers: a data defect, not a position. No figure is reported in either direction. The Aug-15 owner attestation does not carry forward 96 days. |
| Ledger asset | PAXG |
| Live qty | — |
| Mismatch qty | 0.1736 |
| Native ledger status | UNEXPLAINED |
| Reconciliation method | NONE |
| Requested asset | GOLD |
| Status | • UNEXPLAINED |
| Trade derived qty | — |
| User attested current | No |

### Cost basis

| Field | Value |
| --- | --- |
| Avg cost usd | — |
| Note | Ledger reports basis.reliable=true, but custody is UNEXPLAINED and the snapshot is EXPIRED, so no cost basis, unrealized PnL or ROI is quoted. Last owner-attested basis (Aug 15) was 4210.50/PAXG — historical reference only. |
| Reliable | Yes |
| Total cost usd | — |

### Phase attribution

| Field | Value |
| --- | --- |
| Active tags | None |
| Open deals | 2 |
| Phase eligibility effect | Cannot infer a phase or unlock the next tranche from quantity/timing. |
| Status | ⚠️ UNTAGGED |

### Position P&L

| Field | Value |
| --- | --- |
| Fee assumption pct | 0.10% |
| Mark source | not computed — no position of record |
| Market value usd at paxg median | — |
| Realized usd | — |
| Unrealized usd at paxg median | — |

> **Position reconciliation:** EXPIRED under Hard Rule 8: generated_at 2026-08-15 (96 days) and holdings_as_of 2026-07-05 (137 days) — the tool's newer EVENT_DRIVEN policy prints FRESH, but CLAUDE.md's 72h band governs and is applied. Custody UNEXPLAINED. Cold start per Hard Rule 4 for every unlock purpose. Prior report's narrated 1.3293894 PAXG / 10,741.58 dry powder rested on an Aug-15 attestation and is NOT carried forward as fact. The Aug-15 venue state also showed five resting PAXG BUY limits (3909/3806/3755/3703/3624); price has since traded through the first four, so up to 0.5169 PAXG (~US$1,949) may have filled without authorization — unknown until the ledger is re-exported. GOLD would be held as PAXG, not bullion.

### Open futures

- None recorded.

### Position controls

| Control status | Required | Primary action |
| --- | --- | --- |
| ⚠️ DATA_LIMITED | yes | **EXIT_NOW_IF_HELD** — Conditional on the last-attested PAXG long still being held: the prior report's catastrophic PAXG 3800 tier was printed through on Nov 14 (low 3763.57) and closed below on Nov 18 (3736.31). D6 forbids lowering it and no named-zone exception applies, so the control resolves to exit. If the book is already flat, this collapses to NO ACTION. |

### Selected control plan

| Field | Value |
| --- | --- |
| Catastrophic | PAXG 3800 unchanged (D6). It has fired. |
| Certainty | best-available-not-absolute |
| Compound | 3850 x2 weekly closes + mechanical<8 remains the recorded compound tier; moot once exited. |
| Immediate | 1) Re-export the ledger and confirm PAXG quantity + which of the five Aug-15 BUY limits filled. 2) Cancel any remaining BUY limit (3624). 3) If PAXG is held, exit it at the live executable bid. |
| Orders changed | No |
| Primary | EXIT NOW if held; NO ADD |

### Veto state

| Field | Value |
| --- | --- |
| Active | Yes |
| Reasons | Catastrophic 3800 has been breached; any HOLD candidate would lower it de facto.; D6 prohibits lowering 3800 without a named-zone exception, and no deeper buy zone is authorized.; Position quantity is unverified (EXPIRED + UNEXPLAINED). |
| Resolution | Verify, then exit if held. |

### Ratchet ledger

| Field | Value |
| --- | --- |
| Catastrophic current | 3800 |
| Catastrophic prior | 3800 |
| Checkpoint current | 2026-08-07 expired; not rolled later |
| Checkpoint prior | 2026-08-07 |
| Compound floor current | 3850 |
| Compound floor prior | 3850 |
| Migration | None |
| Score line current | 8 |
| Score line prior | 8 |
| Status | ✅ PASS |

### Risk and concentration

| Field | Value |
| --- | --- |
| Current paxg weight pct | — |
| Event risk | PCE Nov 25 08:30 ET; Thanksgiving closure Nov 26 with PAXG trading 24/7 through it; NFP Dec 4; FOMC Dec 9. |
| Gap risk | PAXG trades through the US holiday while COMEX is shut — thin liquidity can gap a stop-limit. |
| Issuer custody risk | PAXG is a tokenized allocated-gold claim, not physical bullion in the user's possession. |
| Weight if all buys fill pct before market move | — |

### Execution audit

| Field | Value |
| --- | --- |
| Instrument | PAXGUSDT/PAXGUSD |
| Orders changed | No |
| Ratio verified | PAXG median 3659.17 is 0.27% below XAU 3668.94 |
| Stop zone coherence after cancel | Yes |
| Stop zone coherence current | — |
| Stop zone test after cancel | No authorized buy zone is named in this report = N/A/pass |
| Stop zone test current | Unknown — if the 3624 resting BUY is still live, 3800 is not strictly below it (FAIL); cancel it first |
| Trigger semantics | Catastrophic is price-only (print-through); compound needs two weekly closes plus mechanical<8; no structural/volatility alternative may replace either. |
| Underlying reference | XAU/USD (Swissquote/gold-api) and GC=F |

### Liquidation zone

| Field | Value |
| --- | --- |
| Reason | No futures or leveraged PAXG position is known. |
| Status | — NOT_APPLICABLE |

### Control-level P&L

| Field | Value |
| --- | --- |
| Exit vs last attested basis pct per unit | -13.1 |
| Note | Per-unit only: 3659 vs the Aug-15 attested 4210.50 basis. No USD figure is quoted while custody is UNEXPLAINED and the snapshot is EXPIRED. |

### Candidate board summary

| Field | Value |
| --- | --- |
| Data as of | 2026-11-19T20:13:52Z |
| Phrase | no level is absolutely best; this is the best available control under current evidence. |
| Primary action | EXIT_NOW |

#### Candidate board

| Candidate | Score | Veto | Dimensions | Reason |
| --- | --- | --- | --- | --- |
| Actual venue state | — | yes | — | Unknown: last order-level snapshot is Aug 15; resting buys may have filled or been cancelled. |
| Prior catastrophic PAXG 3800 (price-only) -> EXIT NOW at live bid ~3663 | 9 | no | Coherence: 2; Event: 1; Execution: 2; Noise: 2; Thesis: 2 | Breached; enforcing the unchanged D6 baseline is the only non-vetoed protective outcome. Execution-native PAXGUSDT. |
| Prior compound: two weekly closes below PAXG 3850 AND mechanical <8 | — | yes | — | Not yet fired (week of Nov 9 closed 3887.59; current week closes Nov 22 24:00 UTC), but holding on it after the catastrophic tier broke would be a de facto widening of that tier. |
| New structural stop below the 3657 14-month low / ~3600 | — | yes | — | Lowers the catastrophic floor without a D6 exception. |
| 2xADR volatility stop ~3503 | — | yes | — | Lowers the catastrophic floor without a D6 exception. |
| HOLD and wait for PCE (Nov 25) | — | yes | — | Event-hope is not a control and conflicts with a fired catastrophic tier. |

### Venue order state

| Field | Value |
| --- | --- |
| Locked notional (USD) | — |
| Orders changed | No |
| Current protective sell | — |
| Recommended sequence | Re-export position snapshot; Cancel any surviving BUY limit; Sell held PAXG at live bid; Confirm flat and record the exit |

### Trim / exit ladder

| Field | Value |
| --- | --- |
| Status | • SUPERSEDED_BY_EXIT |
| Quantity check | No trim targets — the controlling action is a full exit of whatever PAXG is held. |
| Remaining after both PAXG trims | — |

#### Alert-only levels

| Price | Reason |
| --- | --- |
| 3850-3900 | Broken shelf; a reclaim is a Rally-band trigger, not a re-entry authorization |

### Framework risk controls

### Carry

| Field | Value |
| --- | --- |
| Dry-powder yield | 4.15% |
| Long borrow cost | none observed |
| Note | Idle cash earns the 13-week T-bill 4.15%; with a hiking Fed that benchmark is rising. |
| Status | ✅ AVAILABLE |
| Veto | No |

### Concentration

| Field | Value |
| --- | --- |
| Action | Unknown until re-export; any filled Aug-15 resting buys were unauthorized concentration. |
| Current portfolio weight | — |
| Potential portfolio weight if buys fill | — |
| Status | ⚠️ DATA_LIMITED |

### Ratchet

| Field | Value |
| --- | --- |
| Catastrophic | 3800 unchanged |
| Checkpoint | 2026-08-07 not extended |
| Compound | 3850 AND mechanical<8 unchanged |
| Parameters changed | No |
| Status | ✅ PASS |

### Stops

| Field | Value |
| --- | --- |
| Catastrophic paxg | 3800 |
| Coherence after cancel | Yes |
| Coherence current | — |
| Compound close count | 2 |
| Compound floor paxg | 3850 |
| Compound score line mechanical below | 8 |
| Current deepest buy floor | — |
| Reason | Catastrophic tier breached; enforce, do not widen. No authorized buy zone exists, so the coherence test is N/A/pass once any surviving 3624 BUY is cancelled. |
| Status | ✅ AVAILABLE |
| Stop realignment owed | No |

### Time stops

| Field | Value |
| --- | --- |
| Action | Checkpoint 2026-08-07 expired 104 days ago; reassessed here and resolved by the catastrophic breach. D6 bars rolling it later. |
| Prior checkpoint | 2026-08-07 |
| State | ⚠️ expired |
| Status | ✅ AVAILABLE |

## 7. Analyst rationale

**Summary:** No FK tranche: adjusted 6/20 (mechanical 7), 0/8 gates, active downtrend. The prior report's catastrophic PAXG 3800 stop has been breached (Nov 14 print, Nov 18 close), so any still-held PAXG is an EXIT, not a hold. Re-export the ledger first: it is EXPIRED and custody-UNEXPLAINED, and some of the Aug-15 resting buys may have filled.

**Bull case:** Structural demand is intact: central banks bought 321t in Q3 (strongest since Q4 2024) and global gold ETFs set a record 4,275t in October on a fourth straight monthly inflow. Weekly RSI 37.9 is approaching exhaustion and daily RSI sits at the 0.5th percentile of two years. IF PCE is soft and December-hike odds fall below 50%, THEN a reclaim of the 3850-3900 shelf is the Rally path; a daily close below 3580 falsifies it.

**Bear case:** Gold is in an active downtrend: 17.6% below a falling 200dma and printing 14-month lows, with the Fed pivoting toward a December hike (~95% priced), the 10y real yield at 2.89%, and the 10y nominal above 5%. Equity liquidation (SPX -5.4% in five days, VIX 27.6) is turning gold into a funding source, while US physical-ETF holders are selling. Positioning has not flushed: managed money still holds a 112K net long and added in the latest week. IF PCE on Nov 25 runs hot, THEN the Retest band 3380-3580 becomes the base case.

**Rationale:** LIVE DATA AND SCORE — Canonical spot is 3668.94/oz, the median of three synchronized live XAU quotes (Swissquote mid 3668.94, gold-api 3669.60, COMEX Dec 3667.30; 0.063% spread). PAXG executes at a 3659.17 median across Binance/Kraken/Coinbase/CoinGecko, 0.27% under XAU. Gold is 34.32% below the 5586.2 ATH, 17.6% below a now-falling 200dma (4451.44, slope -1.85%), 11.1% below the 50dma, and down 10.81% in two weeks — a 14-month low printed today after hawkish FOMC minutes pushed December-hike odds to ~95%. Legs: sentiment 2 (measured fallback; no daily gold fear gauge), momentum 2 (completed weekly RSI 37.9; the in-progress week's 33.0 is not scored), valuation 1 (34.32% drawdown on the standard band-set — the low-vol adaptation is unavailable at a 0.56x/0.67x RV ratio), capitulation 0 (no top-decile volume session in the 24h window, COT managed money +8,727 WoW, global gold ETFs still in inflow), holder 1.5 (official buying strong at 321t in Q3; GLD tonnes -12.15t since Oct 5). Leg sum 6.5 -> mechanical 7 (half-up). D1 -1 -> raw 5.5 -> adjusted 6. No [V]-gate surcharge (corr 0.3518).
> GATES AND VACUITY — 0 of 8 active gates lit (gate 5 N/A; thresholds 3/5/6/7). Gate 8 dims from lit to watch as US physical-ETF holdings fall; every other gate is dark with a relight path in gates.measurement_basis. Attainable ceiling re-derived on today's pins: 2 + 4 + 5 + 3 + 3 = 17 — higher than the prior report's 14 because the prior capped valuation at the low-vol maximum of 2 even though that adaptation was unavailable; on the standard band-set no documented pin holds valuation below 5. So Phase 2 (>=15) is LIVE-FALSE, not vacuous, and Phase 3 (mechanical >=17) is reachable only with every leg maxed. Phase 1A (>=8) has now stood false on four distinct dates (Aug 5, 10, 15, Nov 19): VACUOUS-BLOCKING; same for 1B. The compound mechanical<8 key has stood true on three dates — LIVE, one date short of VACUOUS-PERMISSIVE. The Deep-Value Override is evaluated and is N/A: no tagged tranche exists for it to follow, and mechanical 7 is far below 15. Binding axis: gates on 1A/1B (gate shortfall 3 and 5 exceed the score shortfall 2 and 5), both on 2/3.
> PROBABILITY AND EV — D4 sets Rally/Range/Retest/Bear 14/33/33/20 against the 6-10 baseline 20/35/30/15, via a 6-point active-downtrend residual (below a falling 200dma AND lower lows: YES). Weighted EV 3579.45, -2.44% vs spot; trailing two weeks -10.81%, so EV and momentum agree. Per-scenario contributions: Rally +1.32%, Range +0.41%, Retest -1.70%, Bear -2.48%. The sign is carried by both probability weight (53% Retest+Bear against 14% Rally) and the Bear band's distance; Range and Retest are co-modal, so it is not purely geometry-driven, but the stance below does not rest on the EV sign. Terminal vs extreme: the co-modal Range band 3580-3850 is a terminal expectation; the expected path extreme sits in the Retest band 3380-3580, matching the bearish residual — no base, floor or bottom is claimed. EV calibration line (hand-counted): the prior -1.18% read was followed by -16.24%, correct; negative-sign streak 13 distinct dates, 12 resolved, 7 right / 5 wrong (58.3%) — no majority-contradiction tripwire.
> POSITION RECONCILIATION — The ledger snapshot is EXPIRED under Hard Rule 8: generated 2026-08-15 (96 days) with holdings_as_of 2026-07-05 (137 days). The tool now labels it FRESH under an event-driven policy; CLAUDE.md's 72-hour band is the governing text and is applied here — that divergence is flagged for the owner. Custody is UNEXPLAINED (live 1.3293894 vs replay 1.5029894 PAXG, no recorded transfers), so no quantity, basis or PnL is reported in either direction, and every unlock reads a cold start (Hard Rule 4). The prior report's 1.3293894 PAXG and 10,741.58 dry powder rested on an owner attestation given on Aug 15; that attestation does not carry 96 days. Drift that matters: the Aug-15 venue state showed five resting PAXG BUY limits the prior report told the owner to cancel. If they were not cancelled, price has since traded through 3909 (Nov 12), 3806 (Nov 14), 3755 and 3703 (Nov 18-19), so up to 0.5169 PAXG (~$1,949) may have filled — unauthorized adds into a breaking market. Only the 3624 order would still be resting.
> OPEN-POSITION BEST-LEVEL AUDIT (conditional on the last-attested long still being held) — No level is absolutely best; this is the best available control under current evidence. Primary action: EXIT NOW. The prior report's catastrophic tier — PAXG 3800, price-only, set Aug 15 and unchanged under D6 — was printed through on Nov 14 (Binance low 3763.57) and closed below on Nov 18 (3736.31); live bid is ~3663.7. D6 forbids lowering it, and its only downward exception (activating a deeper buy zone named in a prior report) does not apply because no buy zone is authorized. Every HOLD candidate — waiting on the compound tier (two weekly closes <3850 + mechanical<8, not yet fired; the current week closes Nov 22 24:00 UTC), a new stop under the 3657 low, a 2xADR stop near 3503, or waiting for PCE — is vetoed, because each would lower a breached catastrophic floor in practice. This is not the Stop-Philosophy failure the framework warns about: that failure is a price stop firing at maximum fear (score 16, F&G 9) with value intact. Here mechanical is 7, no fear gate is lit, and the macro gate has turned hostile. Per unit, an exit at ~3659 sits about 13.1% under the last-attested 4210.50 basis; no USD loss is quoted while custody is unexplained. Sequence: re-export the ledger, cancel any surviving BUY (3624), sell the held PAXG at the live bid, record the exit. Thin holiday liquidity (Nov 26-27) argues for doing it before Thanksgiving rather than through it. This report changed no orders.
> EXIT/TRIM (§7) — Independent of the catastrophic tier, no §7 row fires: campaign mechanical peak 10 vs current 7 is a 3-point drop (25% trim needs 6); weekly RSI is 37.9, not >70; price is far from the ATH; mechanical is not <=3; no post-inflow ETF break has qualified; no narrative break (PAXG issuer/custody is unchanged). The exit comes from the stop tier, not from §7.
> ANALYST READ AND D1 LEDGER — The read: this is a rates shock, not a fear washout. Gold's August 'trend repair' was real while real yields eased; it unwound once the Fed pivoted toward a hike and the 10-year went through 5%. The legs show only mild exhaustion (RSI 37.9, drawdown 34%), and the positioning that would mark a flush — managed money dumping 20-30K contracts, US and European ETF holders capitulating — has not shown up yet. Managed money has bled about 32K since late August but added in the latest week, and global ETF holdings set a record in October. That is a market still owned, not one that has given up. What the rubric is missing, both bearish: (1) a policy regime shift, from easing-expectations to ~95% odds of a December hike after the Nov 18 minutes, with the 10y real yield at 2.89% against 2.39% in August — the macro gate sees it, no leg does; (2) a cross-asset liquidation tape (SPX -5.4% and VIX +48% in five sessions, DXY firmer), in which gold is a funding source, not a haven. Against that, official-sector demand (321t in Q3) is a real structural bid, but it is already credited in the holder leg, so counting it again would be double-counting. A positive term was considered and declined: the obvious bullish tells (daily RSI at the 0.5th percentile, GVZ at the 87th) are either a re-weighting of the momentum leg or a proxy the framework measured and rejected. D1 = -1.0, freshly argued — the fourth consecutive report at -1, so the decay rule requires new evidence, and these factors are new. Falsifier: December-hike odds below 50%, or a GC weekly close back above 3900, by the Dec 4 NFP. The prior D1 entry (Aug 15: -1 on trend repair and hedge convexity) is RETIRED: two of its three falsifier legs printed (PAXG <4020; real yield >2.50%) and its trend-repair premise is gone. D2 was not available (score line unmet; gates short by 3). D4 is active at 14/33/33/20. Ledger: 2026-08-15 | D1 | -1.0 | no capital | N/A | PAXG<4020 + RY>2.50% + Brent normalization | RETIRED 2026-11-19 | PnL N/A. 2026-11-19 | D1 | -1.0 | no capital | N/A | hike odds <50% or GC weekly >3900 by Dec 4 | LIVE. 2026-11-19 | D4 | 14/33/33/20 | no capital | N/A | weekly >3900 (Rally) / daily <3580 (Retest) | LIVE. What would change my mind: a COT print showing managed money cut by >=20K (the flush), alongside a soft PCE on Nov 25 that pulls hike odds under 50%. That combination would turn this from a rates shock into a fear setup and bring gates 1 and 9 within reach.
> BULL/BEAR SCORECARD — Bull (4): record global ETF holdings through October; official-sector buying strongest since Q4 2024; weekly momentum now in the 2-point band with daily RSI deeply oversold; the PHYS discount and a high GVZ show stress (context only). Bear (7): price below a falling 200dma with lower lows; hawkish minutes and ~95% hike odds; real yield 2.89% and rising; 10y above 5%; GLD/US physical outflows; COT managed money added in the latest week (no washout); equity-led liquidation with a firmer dollar. Net bearish by 3. Verdict-Confidence Collar ON (mechanical 7 is in the 6-10 band): no bottom/top or resolved-regime claim, and forward statements carry IF->THEN plus falsifiers.
> EXECUTABLE ACTIONS — 1) Re-export the position snapshot today (POST /link, then export) so quantity, dry powder and the fate of the five Aug-15 BUY limits are known. 2) Cancel any surviving PAXG BUY limit (the 3624 order, if live). 3) If PAXG is held, sell it at the live executable bid under the breached 3800 catastrophic tier — ideally before the Nov 26-27 holiday thin-liquidity window — and record the exit and realized loss in the ledger. 4) Authorize no FK tranche; all four phases are LOCKED (adjusted 6, 0/8 gates). 5) Re-score after the Nov 17 COT release and PCE on Nov 25; the first realistic relights are gate 1 (a COT washout) and gate 2 (weekly RSI <30, a completed weekly close below roughly 3420-3450). 6) Reconcile the 0.1736 PAXG ledger replay gap before any future attestation. Cash is a position: it earns the 4.15% T-bill benchmark while it waits.
> THE PATTERN — IF the Nov 17 COT shows a >=20K managed-money cut AND PCE on Nov 25 is soft enough to pull December-hike odds under 50%, THEN gates 1 and 9 come into reach and a Phase 1A re-evaluation becomes live at the next report (still requiring adjusted >=8 and 3/8 gates). IF PCE is hot and the hike is validated, THEN the Retest band 3380-3580 becomes the base case and gate 6 (<=3290) is the next structural reference. IF gold reclaims 3900 on a weekly close, THEN Rally probability rises, but that is a bounce inside a falling 200dma and authorizes nothing without score and gates.

**Primary action:** **VERIFY_THEN_EXIT_IF_HELD** — The catastrophic PAXG 3800 tier has been breached and D6 forbids lowering it; all accumulation phases are locked. The position quantity must be verified first because the ledger is EXPIRED and custody UNEXPLAINED.

### Decision-support arguments

| Argument | Reading |
| --- | --- |
| Exit status | No §7 trigger. The catastrophic stop tier (PAXG 3800) has fired, so EXIT NOW if a position is held. |
| Position reconciliation | EXPIRED + custody UNEXPLAINED: no figure; the prior attested 1.3293894 PAXG is not carried forward; up to 0.5169 PAXG of unauthorized resting buys may have filled. |
| Score ceiling | 17 on today's pins (standard valuation band-set); P1A/P1B VACUOUS-BLOCKING, P2/P3 LIVE-FALSE. |
| Tier1 calendar | PCE (Oct) 2026-11-25 08:30 ET is the only tier-1 release in Nov 20-27; NFP Dec 4, FOMC Dec 9 outside; Nov 26 closed, Nov 27 early close. |

### Discretion ledger

| Date | Channel | Call | Size | Stop | Falsifier | Status | P&L |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 2026-08-15 | D1 | -1.0 | none | N/A | PAXG <4020 plus real yield >2.50% and Brent normalization | • RETIRED | — |
| 2026-11-19 | D1 | -1.0 | none | N/A | December-hike odds <50% or GC weekly close >3900 by Dec 4 | ✅ LIVE | — |
| 2026-11-19 | D4 | 14/33/33/20 | none | N/A | weekly close >3900 (Rally) / daily close <3580 (Retest) | ✅ LIVE | — |

## 8. Companion framework and cross-validation

| Check | Status | Score / relationship | Reading |
| --- | --- | --- | --- |
| Companion framework | ✅ AVAILABLE | flying_rocket · 0/20 · 0 gates | Computed (compute fr-composite, channel none) per the FR NON-CRYPTO-ANNEX: gold is 34.3% below its 1y ATH under a falling 200dma, which would route to Channel B, but annex item 6 makes Channel B unscorable for non-crypto, so this is a stand-down scored on §4A for the record: euphoria 0 (no gold F&G), momentum 0 (weekly RSI 37.9), valuation 0 (>30% from ATH), distribution 0, vulnerability 0 -> 0/20; frozen schema N/A 4/6/9, 0/6 gates. Standalone FR report NOT owed: FK crosses no unlock (6), FR <9, the cap still binds, no >=$100M short-liquidation analogue. companion_fr.standalone_report_trigger: {owed:false, trigger:null, fired_on:null, reports_outstanding:0}. |
| Cross-validation | ✅ CONSISTENT | FK 6 versus computed FR 0; structurally consistent (cap-bound; both-≥12 unfalsifiable by construction) | Gold is 34.3% below its one-year ATH, so both>=12 is unfalsifiable by construction (structurally consistent, cap-bound/stand-down). No action is licensed by cross-validation. |

## 9. Watchlist, events, falsifiers, and changes

### Watchlist

| Item | Status | Trigger |
| --- | --- | --- |
| Re-export the position snapshot | ✅ AVAILABLE | Immediate — quantity, fills of the Aug-15 BUY limits, and dry powder are unknown. |
| Catastrophic exit (if held) | ✅ AVAILABLE | Fired: PAXG printed through 3800 on Nov 14 and closed below on Nov 18. |
| PCE (Oct) — tier-1 | ✅ AVAILABLE | Nov 25 08:30 ET; hot = Retest/Bear, soft = Rally. |
| COT washout | ✅ AVAILABLE | Managed-money net-long decline of 20-30K or >=15% in the Nov 17 print, then held/extended on the following print -> gate 1 provisional/lit and capitulation (b). |
| Weekly RSI <30 | ✅ AVAILABLE | Completed-week close below roughly 3420-3450 -> gate 2 and momentum leg 4. |
| Gate 6 proximity | ✅ AVAILABLE | Spot <=3290 (within 8% of the 200-week SMA). |
| Valuation band | ✅ AVAILABLE | Drawdown >=40% (spot <=3351.7) -> valuation leg 2 on the standard band-set. |

### Events

| Date / time | Event | Status | Impact |
| --- | --- | --- | --- |
| 2026-11-25T13:30:00Z | BEA Personal Income and Outlays (October) — PCE | ✅ AVAILABLE | TIER-1 inside the window: October PCE + Q3 GDP (2nd) at 08:30 ET. A hot core PCE validates the December hike (down for gold); a soft print is the most plausible Rally trigger. |
| 2026-11-26 | Thanksgiving holiday | ✅ AVAILABLE | US markets closed (Thanksgiving); Nov 27 COMEX/NYSE early close 13:00 ET. PAXG trades through on thin liquidity. |
| 2026-11-20 | CFTC COT | ✅ AVAILABLE | Next CFTC release (Nov 17 positions; some calendars list Nov 23) — first COT print covering the Nov 12-18 break; the gate-1/capitulation-(b) washout test. |
| 2026-12-04T13:30:00Z | BLS Employment Situation (November) | ✅ AVAILABLE | Outside the 5-session window; November payrolls. |
| 2026-12-09 | FOMC decision | ✅ AVAILABLE | Outside the window; ~95% priced for a 25bp hike. |
| 2026-11-19 | Tier-1 completeness check | ✅ AVAILABLE | Window Nov 20, 23, 24, 25, 27 (Nov 26 closed) contains PCE only among NFP/CPI/PCE/FOMC; FOMC minutes already printed Nov 18. Complete. |

### Falsifiers

| Claim | Condition | Status |
| --- | --- | --- |
| D1 -1 (tightening-cycle onset and liquidation-driven tape the legs cannot see) | CME December-hike odds below 50% OR a GC weekly close back above 3900 by the Dec 4 NFP retires it. | ✅ AVAILABLE |
| Exit is the controlling action if PAXG is held | Only a ledger re-export showing the book already flat changes it (to NO ACTION). A rebound does not un-fire a catastrophic tier. | ✅ AVAILABLE |
| No accumulation tranche is authorized | Requires adjusted >=8 AND >=3/8 gates with >=2 [V]; the nearest realistic relights are gate 1 (a COT washout) and gate 2 (weekly RSI <30). | ✅ AVAILABLE |
| Range/Retest co-modal over four weeks | A weekly close above 3900 shifts weight to Rally; a daily close below 3580 shifts it to Retest/Bear. | ✅ AVAILABLE |

### Change log

| Field | Previous | Current | Reason |
| --- | --- | --- | --- |
| Score.adjusted | 4 | 6 | Momentum 0->2 (weekly RSI 49.95->37.9) and valuation 0->1 (drawdown 21.6%->34.3%) outweigh holder 3->1.5 (GLD tonnes now falling). |
| Score.mechanical | 5 | 7 | Leg sum 5->6.5, half-up. |
| Position | 1.3293894 PAXG (owner-attested Aug 15) | EXPIRED / UNEXPLAINED — no figure | Attestation does not carry forward 96 days; Hard Rule 8 EXPIRED band applied. |
| Spot | 4380.40 | 3668.94 | -16.24% since the prior report; 14-month low. |
| Primary action | CANCEL_RESTING_BUYS_AND_HOLD | EXIT_NOW_IF_HELD | Catastrophic PAXG 3800 breached Nov 14 / closed below Nov 18. |
| Gates | 1/8 | 0/8 | Gate 8 dims to watch as GLD holdings fall; nothing new lights. |
| Regime | trend repair | active downtrend YES | 200dma slope +0.29% -> -1.85%; price 17.6% below it; lower lows. |
| D1 | -1 | -1 | Prior D1 (trend repair/hedge convexity) retired — its thesis broke. New -1 freshly argued from the hike-cycle onset and cross-asset liquidation; 4th consecutive report at -1, re-argued on new evidence per the decay rule. |
| Companion fr | 1, computed | 0, computed (stand-down) | Valuation fallback 1->0 at >30% from ATH; Channel B unavailable for non-crypto. |
| COT managed money net | 137662 (Aug 11) | 112341 (Nov 10) | Eleven-week grind lower from a 144,747 peak, but +8,727 in the latest week — no washout. |

## 10. Substitutions, source register, and provenance

### Asset substitutions

| Field | Original | Substitute | Reason |
| --- | --- | --- | --- |
| Position asset | physical/spot GOLD | PAXG | Hard Rule 8 ledger alias; disclosed issuer/custody and premium/discount risk. |
| Gold holder behavior | crypto LTH supply and exchange reserves | central-bank buying plus GLD tonnes | (a) official-sector accumulation, (b) 30-day physical-ETF (GLD) holdings. |
| Correlation asset | spot GOLD daily closes | GLD daily closes | Liquid listed proxy with clean daily closes, paired with ^GSPC. |
| Gold capitulation b | perpetual funding | CFTC managed-money washout | Codified gold substitution; net longs rose WoW, so no credit. |
| Gold capitulation c | crypto ETF/exchange outflow | physical-gold ETF outflow spike | Codified gold substitution; global flows positive, so no credit. |

### Sources

| ID | Name | Kind | As of | Retrieved | Note / link |
| --- | --- | --- | --- | --- | --- |
| admiral_cal | Admiral Markets 2026 market calendar | calendar | 2026-11-19 | 2026-11-19T20:17:00Z | Next FOMC decision Dec 9; Thanksgiving Nov 26 closed; Nov 27 early close.<br>[Open source](https://admiralmarkets.com/education/articles/general-trading/market-calendar-2026) |
| bea_sched | BEA release schedule | official calendar | 2026-11-19 | 2026-11-19T20:19:00Z | Personal Income and Outlays, October 2026: Nov 25, 08:30 ET.<br>[Open source](https://www.bea.gov/index.php/news/schedule/full) |
| binance | Binance PAXGUSDT book ticker + klines | venue | 2026-11-19T20:13:39Z | 2026-11-19T20:13:39Z | Bid 3663.72 / ask 3663.73; daily and weekly klines for stop semantics.<br>[Open source](https://api.binance.com/api/v3/ticker/bookTicker?symbol=PAXGUSDT) |
| bls_dec | BLS December 2026 release schedule | official calendar | 2026-11-19 | 2026-11-19T20:19:00Z | November Employment Situation: Fri Dec 4, 08:30 ET (outside the five-session window).<br>[Open source](https://www.bls.gov/schedule/2026/12_sched_list.htm) |
| cftc | CFTC Disaggregated Futures COT 2026 archive | regulator | 2026-11-10 | 2026-11-19T20:14:00Z | COMEX gold managed money: 127,406 long / 15,065 short = 112,341 net (+8,727 WoW). File updated 2026-11-13.<br>[Open source](https://www.cftc.gov/files/dea/history/fut_disagg_txt_2026.zip) |
| cnbc_yields | CNBC — Treasury yields inch higher (Nov 19) | news | 2026-11-19 | 2026-11-19T20:15:00Z | 10y +~2bp to 5.085%; CME FedWatch ~95% odds of a December quarter-point hike after the Oct minutes.<br>[Open source](https://www.cnbc.com/amp/2026/11/19/us-treasury-yields-investors-us-economy.html) |
| coinbase | Coinbase Exchange PAXG-USD ticker | venue | 2026-11-19T20:12:26Z | 2026-11-19T20:13:39Z | Bid 3658.98 / ask 3659.46.<br>[Open source](https://api.exchange.coinbase.com/products/PAXG-USD/ticker) |
| coingecko | CoinGecko PAX Gold USD | aggregator | 2026-11-19T20:12:44Z | 2026-11-19T20:13:39Z | 3657.88.<br>[Open source](https://api.coingecko.com/api/v3/simple/price?ids=pax-gold&vs_currencies=usd&include_last_updated_at=true) |
| etfdb_gld | ETFdb GLD fund flows | secondary | 2026-11-12 | 2026-11-19T20:18:00Z | 1-month net flows -US$1.53bn; 5-day +US$75.3mn (listing dated Nov 12).<br>[Open source](https://etfdb.com/etf/GLD/) |
| fred | FRED DFII10 / DGS10 / DFF | official data | 2026-11-17 | 2026-11-19T20:16:00Z | 10y TIPS real yield 2.89% (Nov 17; 2.39% in Aug); 10y nominal 5.10%; effective fed funds 3.88%.<br>[Open source](https://fred.stlouisfed.org/graph/fredgraph.csv?id=DFII10) |
| gld_jin10 | SPDR Gold Trust daily tonnes (Jin10 via Longbridge) | secondary | 2026-11-18 | 2026-11-19T20:18:00Z | 1,044.123t on Nov 18 (-4.56t d/d); 1,048.683t Nov 17; 1,046.118t Nov 16.<br>[Open source](https://longbridge.com/en/news/306030435) |
| gld_macromicro | MacroMicro SPDR Gold Trust tonnes | secondary | 2026-10-05 | 2026-11-19T20:18:00Z | 1,056.27t on 2026-10-05.<br>[Open source](https://en.macromicro.me/series/3069/gold-spdr-gold-trust-etf-tonnes) |
| goldapi | gold-api.com XAU spot | aggregator | 2026-11-19T20:13:34Z | 2026-11-19T20:13:34Z | Live spot 3669.60.<br>[Open source](https://api.gold-api.com/price/XAU) |
| kraken | Kraken PAXGUSD ticker | venue | 2026-11-19T20:13:39Z | 2026-11-19T20:13:39Z | Bid 3659.02 / ask 3659.23.<br>[Open source](https://api.kraken.com/0/public/Ticker?pair=PAXGUSD) |
| ledger | Personal-accounting PAXG position snapshot | ledger | 2026-07-05T22:35:37Z | 2026-11-19T20:05:00Z | generated_at 2026-08-15T09:30Z, holdings_as_of 2026-07-05; no owner attestation this session; custody UNEXPLAINED.<br>[Open source](exports/position-snapshot-2026-08-15_09-30-02-628Z.json) |
| mitrade | Mitrade — gold breaks 14-month low on hawkish Fed minutes | news | 2026-11-19 | 2026-11-19T20:15:00Z | Spot broke below 3,750 after FOMC minutes signalled further hikes.<br>[Open source](https://www.mitrade.com/insights/commodity-analysis/gold/gold-breaks-14-low-hawkish-fed-minutes) |
| ny_fed_cal | New York Fed economic indicators calendar, November 2026 | official calendar | 2026-11-19 | 2026-11-19T20:17:00Z | Personal income/PCE (Oct) and GDP Q3 second estimate, Nov 25 08:30 ET.<br>[Open source](https://www.newyorkfed.org/research/calendars/i-nov26.html) |
| paxos | Paxos PAX Gold product page | issuer | 2026-11-19 | 2026-11-19T20:19:00Z | Issuer/custody counterparty context for the PAXG alias.<br>[Open source](https://www.paxos.com/paxgold) |
| snapshot | Deterministic GOLD/BTC/macro snapshot | computed | 2026-11-19T20:11:24Z | 2026-11-19T20:11:24Z | Yahoo GC=F/MGC=F daily+weekly candles, GVZ/PHYS context, macro block; FRED legs errored in-tool and were re-fetched directly.<br>[Open source](data/runs/20261119-2011-449cb056/snapshot.json) |
| swissquote | Swissquote XAU/USD bbo quote | venue | 2026-11-19T20:13:52Z | 2026-11-19T20:13:52Z | Live spot bid 3668.59 / ask 3669.28 (mid 3668.94).<br>[Open source](https://forex-data-feed.swissquote.com/public-quotes/bboquotes/instrument/XAU/USD) |
| wgc_cb | WGC Q3 2026 Gold Demand Trends (via KuCoin News summary) | secondary | 2026-10-30 | 2026-11-19T20:18:00Z | Central banks +321t in Q3 2026, strongest quarter since Q4 2024; 675t YTD through September.<br>[Open source](https://www.kucoin.com/news/flash/world-gold-council-q3-2026-global-gold-etfs-see-211-ton-net-inflow-central-bank-purchases-hit-2024-high) |
| wgc_etf | World Gold Council — Gold ETF Flows: October 2026 | industry body | 2026-11-05 | 2026-11-19T20:18:00Z | Global +US$2.7bn, holdings +19t to record 4,275t; North America -US$512mn (only outflow region); Europe +1.8bn; Asia +1.3bn.<br>[Open source](https://www.gold.org/goldhub/research/gold-etfs-holdings-and-flows/2026/11) |
| yahoo_gc | Yahoo GC=F intraday chart meta | venue | 2026-11-19T20:03:40Z | 2026-11-19T20:13:40Z | COMEX front-month 3667.30 at 20:03:40Z (futures, small basis vs spot).<br>[Open source](https://query1.finance.yahoo.com/v8/finance/chart/GC%3DF?interval=1m&range=1d) |
| yahoo_gold | Yahoo Finance — gold opened at lowest level in 14 months | news | 2026-11-19 | 2026-11-19T20:15:00Z | Lowest since September 2025.<br>[Open source](https://finance.yahoo.com/personal-finance/investing/article/gold-prices-today-thursday-november-19-2026-gold-price-opened-at-the-lowest-level-in-14-months-122258391.html) |
| yahoo_series | Yahoo daily GC=F / GLD / ^GSPC series (6mo) | venue | 2026-11-18 | 2026-11-19T20:16:00Z | Inputs to the 30-session log-return correlation and the 90-session volume distribution.<br>[Open source](https://query1.finance.yahoo.com/v8/finance/chart/GLD?interval=1d&range=6mo) |

### Report timestamps

| Timestamp | Value |
| --- | --- |
| Data as of | 2026-11-19T20:13:52Z |
| Generated at | 2026-11-19T20:30:00Z |
| Report at | 2026-11-19T20:30:00Z |
| Timezone | America/New_York |

### Run provenance

| Field | Value |
| --- | --- |
| Report ID | gold_fallen_knives_20261119_1530 |
| Report filename | gold_fallen_knives_20261119_1530.json |
| Run ID | 20261119-2011-449cb056 |
| Snapshot ID | sha256:449cb056d551b883dc2cb5e73affb2037580dc2270282d7cd15f2fc3472dce88 |
| Prior report | gold_fallen_knives_20260815_1210 |
| Prior report hash | None |

#### Tool hashes

| Tool | Hash |
| --- | --- |
| compute | sha256:cb58b6c3bc543e668dc75e84a8ce08f2653147c84e355011b9bb4eaedc65c4eb |
| fetch | sha256:7296bd05f390f9004cf7110ac249df36f87dfb28726356b208bd7519a85750ba |
| snapshot | sha256:226b09178cf62b570e7baf61660373d68288f2f89720f9534b72fa8e2bf61b96 |

## 11. Phase registry and canonical tags

| Phase | Decision | Canonical tag | Instrument class |
| --- | --- | --- | --- |
| 1A | 🔒 LOCKED | FK-P1A-GOLD-20261119-1530 | non_crypto_derivative |
| 1B | 🔒 LOCKED | FK-P1B-GOLD-20261119-1530 | non_crypto_derivative |
| 2 | 🔒 LOCKED | FK-P2-GOLD-20261119-1530 | non_crypto_derivative |
| 3 | 🔒 LOCKED | FK-P3-GOLD-20261119-1530 | non_crypto_derivative |

**Registry:** report-phase-registry/2 · ✅ REGISTERED · instrument class non_crypto_derivative
**Active tags:** None
**Reserved tags:** FK-P1A-GOLD-20261119-1530, FK-P1B-GOLD-20261119-1530, FK-P2-GOLD-20261119-1530, FK-P3-GOLD-20261119-1530

## 12. Canonical machine payload

The following block is preserved exactly for deterministic linting and machine consumers; the sections above are the human reading view.

```json machine
{"change_log":[{"current":6,"field":"score.adjusted","previous":4,"reason":"Momentum 0->2 (weekly RSI 49.95->37.9) and valuation 0->1 (drawdown 21.6%->34.3%) outweigh holder 3->1.5 (GLD tonnes now falling)."},{"current":7,"field":"score.mechanical","previous":5,"reason":"Leg sum 5->6.5, half-up."},{"current":"EXPIRED / UNEXPLAINED — no figure","field":"position","previous":"1.3293894 PAXG (owner-attested Aug 15)","reason":"Attestation does not carry forward 96 days; Hard Rule 8 EXPIRED band applied."},{"current":"3668.94","field":"spot","previous":"4380.40","reason":"-16.24% since the prior report; 14-month low."},{"current":"EXIT_NOW_IF_HELD","field":"primary_action","previous":"CANCEL_RESTING_BUYS_AND_HOLD","reason":"Catastrophic PAXG 3800 breached Nov 14 / closed below Nov 18."},{"current":"0/8","field":"gates","previous":"1/8","reason":"Gate 8 dims to watch as GLD holdings fall; nothing new lights."},{"current":"active downtrend YES","field":"regime","previous":"trend repair","reason":"200dma slope +0.29% -> -1.85%; price 17.6% below it; lower lows."},{"current":-1,"field":"D1","previous":-1,"reason":"Prior D1 (trend repair/hedge convexity) retired — its thesis broke. New -1 freshly argued from the hike-cycle onset and cross-asset liquidation; 4th consecutive report at -1, re-argued on new evidence per the decay rule."},{"current":"0, computed (stand-down)","field":"companion_fr","previous":"1, computed","reason":"Valuation fallback 1->0 at >30% from ATH; Channel B unavailable for non-crypto."},{"current":"112341 (Nov 10)","field":"COT managed-money net","previous":"137662 (Aug 11)","reason":"Eleven-week grind lower from a 144,747 peak, but +8,727 in the latest week — no washout."}],"companion_framework":{"framework":"flying_rocket","gates":0,"rationale":"Computed (compute fr-composite, channel none) per the FR NON-CRYPTO-ANNEX: gold is 34.3% below its 1y ATH under a falling 200dma, which would route to Channel B, but annex item 6 makes Channel B unscorable for non-crypto, so this is a stand-down scored on §4A for the record: euphoria 0 (no gold F&G), momentum 0 (weekly RSI 37.9), valuation 0 (>30% from ATH), distribution 0, vulnerability 0 -> 0/20; frozen schema N/A 4/6/9, 0/6 gates. Standalone FR report NOT owed: FK crosses no unlock (6), FR <9, the cap still binds, no >=$100M short-liquidation analogue. companion_fr.standalone_report_trigger: {owed:false, trigger:null, fired_on:null, reports_outstanding:0}.","score":0,"status":"AVAILABLE"},"cross_validation":{"rationale":"Gold is 34.3% below its one-year ATH, so both>=12 is unfalsifiable by construction (structurally consistent, cap-bound/stand-down). No action is licensed by cross-validation.","relationship":"FK 6 versus computed FR 0; structurally consistent (cap-bound; both-≥12 unfalsifiable by construction)","status":"CONSISTENT"},"data_gaps":[{"field":"gold_sentiment_daily","impact":"Framework fallback leg=2; GVZ/PHYS remain unscored context.","source_ids":["snapshot"],"status":"NOT_COVERED"},{"field":"position_snapshot","impact":"EXPIRED (96/137 days) and custody UNEXPLAINED: no position figure; cold start for unlocks; exit audit is conditional.","source_ids":["ledger"],"status":"STALE"},{"field":"gld_official_tonnes","impact":"Issuer page did not render; GLD tonnes taken from two secondary series plus ETFdb flows — holder leg (b) and gate 8 marked conservatively.","source_ids":["gld_jin10","gld_macromicro","etfdb_gld"],"status":"DATA_LIMITED"},{"field":"cot_post_break","impact":"Latest COT (Nov 10) predates the Nov 12-19 break; a washout, if any, is unobserved until the next release.","source_ids":["cftc"],"status":"DATA_LIMITED"},{"field":"fred_in_tool","impact":"Snapshot's FRED legs errored (RST_STREAM); DFII10/DGS10/DFF re-fetched directly from fredgraph CSV.","source_ids":["fred"],"status":"AVAILABLE"}],"deployment":{"deployed_pct":"0","dry_pct":"100","throttle_released":false,"tranches":[{"channel":null,"deployed":false,"entry_price":null,"pct":"10","phase":"1A","prior_stop":null,"prior_time_stop":null,"rationale":"Adjusted 6 <8; 0/8 gates <3 and 0 [V] <2. D2 conviction path unavailable (score line unmet; gates short by 3, not 1). No ladder is authorized.","state":"LOCKED","stop":null,"tag":"FK-P1A-GOLD-20261119-1530","time_stop":null},{"channel":null,"deployed":false,"entry_price":null,"pct":"15","phase":"1B","prior_stop":null,"prior_time_stop":null,"rationale":"Adjusted 6 <11; 0/8 gates; no tagged Phase 1A exists (the holding is UNTAGGED).","state":"LOCKED","stop":null,"tag":"FK-P1B-GOLD-20261119-1530","time_stop":null},{"channel":null,"deployed":false,"entry_price":null,"pct":"30","phase":"2","prior_stop":null,"prior_time_stop":null,"rationale":"Adjusted 6 <15; 0/8 gates; corr 0.35 passes the <0.8 condition but nothing else does.","state":"LOCKED","stop":null,"tag":"FK-P2-GOLD-20261119-1530","time_stop":null},{"channel":null,"deployed":false,"entry_price":null,"pct":"45","phase":"3","prior_stop":null,"prior_time_stop":null,"rationale":"Mechanical 7 <17; 0/8 gates; no analyst channel may reach Phase 3.","state":"LOCKED","stop":null,"tag":"FK-P3-GOLD-20261119-1530","time_stop":null}]},"ev":{"arithmetic_status":"CHECKED","note":"compute ev: 0.14x4015=562.10; 0.33x3715=1225.95; 0.33x3480=1148.40; 0.20x3215=643.00; total 3579.45 (rel diff 0). EV-vs-spot contributions: Rally +1.320%, Range +0.414%, Retest -1.699%, Bear -2.475%, sum -2.44%. Sign carried by BOTH probability weight (Retest+Bear 53% vs Rally 14%) and Bear-band distance; Range and Retest tie as modal (33/33), so it is not purely geometry-driven, but the stance does not rest on the sign. Trailing two-week change -10.81% (negative EV during a negative move — no contradiction to disclose). D4: 6-10 baseline 20/35/30/15 -> 14/33/33/20 (Rally -6, Range -2, Retest +3, Bear +5; all <10pp) via the 6-point active-downtrend residual. Active downtrend: YES. Terminal vs extreme: Range is the co-modal terminal expectation; the expected path extreme sits in the Retest band 3380-3580, matching the bearish residual — no 'base' or 'floor' claim is made. EV calibration line (hand-counted from machine blocks): prior Aug-15 EV -1.18% vs realized -16.24% (4380.40 -> 3668.94) = correct; negative-sign streak now 13 distinct report dates, 12 resolved, 7 correct / 5 contradicted (58.3%) — majority-contradiction tripwire not met.","probability_sum":1,"scenarios":[{"high":"4130","low":"3900","mid":"4015","name":"Rally","probability":0.14,"rationale":"Short-covering reclaim of the Nov 12-17 shelf (~3850-3900) toward the 50dma 4128 on a soft PCE/NFP that pulls December-hike odds down."},{"high":"3850","low":"3580","mid":"3715","name":"Range","probability":0.33,"rationale":"Co-modal: chop between the broken shelf and the Aug resting-bid zone while the market waits for PCE (Nov 25), NFP (Dec 4) and FOMC (Dec 9)."},{"high":"3580","low":"3380","mid":"3480","name":"Retest","probability":0.33,"rationale":"Co-modal: hike delivered/validated, real yields hold near 2.9%, extension toward the September-2025 congestion zone."},{"high":"3380","low":"3050","mid":"3215","name":"Bear","probability":0.2,"rationale":"Liquidation cascade with equities (VIX >27) and an outright tightening cycle; travel toward the 200-week SMA 3046.61 / gate-6 band top 3290."}],"stated_ev":"3579.45","vs_spot_pct":"-2.44"},"events":[{"as_of":"2026-11-25T13:30:00Z","impact":"TIER-1 inside the window: October PCE + Q3 GDP (2nd) at 08:30 ET. A hot core PCE validates the December hike (down for gold); a soft print is the most plausible Rally trigger.","name":"BEA Personal Income and Outlays (October) — PCE","status":"AVAILABLE"},{"as_of":"2026-11-26","impact":"US markets closed (Thanksgiving); Nov 27 COMEX/NYSE early close 13:00 ET. PAXG trades through on thin liquidity.","name":"Thanksgiving holiday","status":"AVAILABLE"},{"as_of":"2026-11-20","impact":"Next CFTC release (Nov 17 positions; some calendars list Nov 23) — first COT print covering the Nov 12-18 break; the gate-1/capitulation-(b) washout test.","name":"CFTC COT","status":"AVAILABLE"},{"as_of":"2026-12-04T13:30:00Z","impact":"Outside the 5-session window; November payrolls.","name":"BLS Employment Situation (November)","status":"AVAILABLE"},{"as_of":"2026-12-09","impact":"Outside the window; ~95% priced for a 25bp hike.","name":"FOMC decision","status":"AVAILABLE"},{"as_of":"2026-11-19","impact":"Window Nov 20, 23, 24, 25, 27 (Nov 26 closed) contains PCE only among NFP/CPI/PCE/FOMC; FOMC minutes already printed Nov 18. Complete.","name":"Tier-1 completeness check","status":"AVAILABLE"}],"evidence":{"central_banks":{"as_of":"2026-09-30","confidence":"MEDIUM","rationale":"Q3 2026 official-sector purchases 321t, strongest quarter since Q4 2024; 675t YTD through September.","source_ids":["wgc_cb"],"status":"AVAILABLE","unit":"tonnes","value":"321"},"correlation":{"as_of":"2026-11-18","confidence":"MEDIUM","rationale":"compute corr: 29 daily log returns over 30 aligned sessions (Oct 8-Nov 18), GLD vs ^GSPC; label mild; no >0.7 surcharge; Phase-2 corr<0.8 condition true.","source_ids":["yahoo_series"],"status":"AVAILABLE","unit":"Pearson correlation","value":"0.3518"},"cot":{"as_of":"2026-11-10","confidence":"HIGH","rationale":"Managed money 127,406 long / 15,065 short = 112,341 net, +8,727 WoW; net long has fallen from the 144,747 Aug 25 peak by 32,406 over eleven weeks (a grind, never a >=20-30K or >=15% weekly flush). Nov 17 data (covering the Nov 12-18 break) is not yet published.","source_ids":["cftc"],"status":"AVAILABLE","unit":"managed-money net-long contracts","value":"112341"},"gld_holdings":{"as_of":"2026-11-18","confidence":"MEDIUM","rationale":"1,044.12t (secondary Jin10 print) vs 1,056.27t on Oct 5 (MacroMicro): -12.15t; ETFdb 1-month net flows -US$1.53bn. Issuer page renders client-side and could not be read directly this run.","source_ids":["gld_jin10","gld_macromicro","etfdb_gld"],"status":"AVAILABLE","unit":"tonnes","value":"1044.12"},"global_etf":{"as_of":"2026-10-31","confidence":"HIGH","rationale":"October +US$2.7bn, fourth consecutive monthly inflow, record 4,275t; North America the only outflow region (-US$512mn). November not yet published.","source_ids":["wgc_etf"],"status":"AVAILABLE","unit":"tonnes","value":"4275"},"macro":{"as_of":"2026-11-19","confidence":"HIGH","rationale":"Hawkish FOMC minutes (Nov 18) pushed December-hike odds to ~95%; 10y 5.085%, 10y real 2.89%; VIX 27.6 (+48% 5d) with SPX -5.4% 5d; DXY firmer; Brent -6.4% 5d.","source_ids":["cnbc_yields","fred","snapshot","mitrade"],"status":"AVAILABLE","unit":null,"value":"hostile"},"paxg_spot":{"as_of":"2026-11-19T20:13:39Z","confidence":"HIGH","rationale":"Median of Binance 3663.73, Kraken 3659.13, Coinbase 3659.22, CoinGecko 3657.88; 0.16% panel spread; 0.27% below XAU.","source_ids":["binance","kraken","coinbase","coingecko"],"status":"AVAILABLE","unit":"USD/PAXG","value":"3659.17"},"sentiment":{"as_of":"2026-11-19","confidence":"NONE","rationale":"No validated daily gold fear instrument; measured fallback scores 2. GVZ 28.56 (86.7th pct) and PHYS -0.25% discount (72.3rd pct) are disclosed context only and never scored.","source_ids":["snapshot"],"status":"NOT_COVERED","unit":"index","value":null},"underlying_spot":{"as_of":"2026-11-19T20:13:52Z","confidence":"HIGH","rationale":"Three synchronized live XAU quotes, 0.063% spread.","source_ids":["swissquote","goldapi","yahoo_gc"],"status":"AVAILABLE","unit":"USD/oz","value":"3668.94"},"valuation":{"as_of":"2026-11-19T20:13:52Z","confidence":"HIGH","rationale":"Drawdown 34.32% from the 5586.2 ATH. Low-vol adaptation unavailable: gold RV30 24.45% vs BTC RV30 44.02% = 0.56x as printed (0.67x like-for-like at a common annualization), both above the <=0.5x bar. Standard fallback band >=30% -> 1.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent drawdown from ATH","value":"34.32"},"volume_flush":{"as_of":"2026-11-19 (in session)","confidence":"MEDIUM","rationale":"Latest GC=F session 181,513 contracts vs trailing-90 top-decile bar 215,643 and 30d mean+3sigma 268,700: no flush. Nov 12 (229,442) was top-decile but is a week old and outside the 24h window; Nov 18 prints a value identical to Nov 17 (160,399), a likely vendor duplicate, so it is not credited either way.","source_ids":["yahoo_series","snapshot"],"status":"AVAILABLE","unit":"contracts","value":"181513"},"weekly_rsi":{"as_of":"week starting 2026-11-09 (completed)","confidence":"HIGH","rationale":"Wilder RSI-14 from 261 completed Monday-boundary weekly GC=F closes; 37.9 <=40 -> 2. The in-progress week (33.0) is excluded per the in-progress-bar caution; 2.1 points from the 40 edge (not within 2).","source_ids":["snapshot"],"status":"AVAILABLE","unit":"RSI-14","value":"37.9"}},"falsifiers":[{"claim":"D1 -1 (tightening-cycle onset and liquidation-driven tape the legs cannot see)","condition":"CME December-hike odds below 50% OR a GC weekly close back above 3900 by the Dec 4 NFP retires it.","status":"AVAILABLE"},{"claim":"Exit is the controlling action if PAXG is held","condition":"Only a ledger re-export showing the book already flat changes it (to NO ACTION). A rebound does not un-fire a catastrophic tier.","status":"AVAILABLE"},{"claim":"No accumulation tranche is authorized","condition":"Requires adjusted >=8 AND >=3/8 gates with >=2 [V]; the nearest realistic relights are gate 1 (a COT washout) and gate 2 (weekly RSI <30).","status":"AVAILABLE"},{"claim":"Range/Retest co-modal over four weeks","condition":"A weekly close above 3900 shifts weight to Rally; a daily close below 3580 shifts it to Retest/Bear.","status":"AVAILABLE"}],"gates":{"active":8,"alt_reading":{"binding_axis":{"1A":"score short 2 (adjusted 6 vs 8); gates short 3 and [V] short 2 — gates bind","1B":"score short 5; gates short 5 and [V] short 3 — gates bind","2":"score short 9; gates short 6 and [V] short 3","3":"mechanical short 10; gates short 7 and [V] short 4"},"corr":"0.3518","corr_surcharge":false,"v_count":0},"measurement_basis":{"1":"DARK [V] — COT managed money +8,727 WoW to 112,341 (Nov 10); relight needs a 20-30K or >=15% weekly washout, held or extended on the next print. Nov 17 data (Nov 20/23 release) is the first print to capture the Nov 12-18 break.","2":"DARK [V] — completed weekly RSI 37.9 (in-progress week 33.0); relight below 30, roughly another 6-8% weekly decline.","3":"DARK [V] — none-by-construction for gold (codified gold gate-3 rule); the standard >=50% drawdown bar is also unmet at 34.3%.","4":"DARK [V] — global gold ETFs +US$2.7bn in October (4th straight inflow); only North America out. Relight: multi-region trailing-month outflow among the worst of 12 months, corroborated by GLD tonnes.","5":"N/A [T] — Hash Ribbon does not apply to gold.","6":"DARK [T] — spot 20.43% above the 200-week SMA 3046.61; relight at <=3290.34 (-10.3%).","7":"DARK [V] — latest session volume below the trailing-90 top decile; Nov 12 top-decile print is a week old. Relight: a session >215,643 contracts or >268,700 (3 sigma).","8":"WATCH [V] ⚠️ — official-sector buying strong (Q3 321t) but GLD tonnes -12.15t since Oct 5 and US funds the only outflow region; relight needs GLD/US physical holdings stabilizing over 30 days alongside official buying.","9":"DARK [T] — hawkish minutes, ~95% December hike priced, 10y >5%, real yield 2.89%; relight needs a dovish repricing (e.g. PCE Nov 25 or NFP Dec 4 soft enough to pull hike odds below 50%)."},"na":[5],"passed":[],"thresholds":{"p1a":3,"p1b":5,"p2":6,"p3":7}},"identity":{"asset":"GOLD","date":"2026-11-19","filename":"gold_fallen_knives_20261119_1530.json","framework":"fallen_knives","local_time":"15:30","timezone":"America/New_York"},"market":{"ath":{"as_of":"2026-01-26","note":"All-time high in the deterministic history (all_time_verified in prior runs; unchanged).","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD/oz","value":"5586.2"},"drawdown_pct":{"as_of":"2026-11-19T20:13:52Z","note":"1 - 3668.94/5586.2 (compute drawdown).","source_ids":["swissquote","goldapi","yahoo_gc"],"status":"AVAILABLE","unit":"percent","value":"34.32"},"metrics":{"adr5":{"as_of":"2026-11-19","note":"Five full sessions Nov 13-19 (Nov 19 still in session at fetch; range may widen).","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"82.74"},"brent":{"as_of":"2026-11-19","note":"-6.42% over 5 sessions","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD/bbl","value":"89.67"},"btc_rv30":{"as_of":"2026-11-19","note":"BTC 365-day annualization; like-for-like ratio 0.67x, tool-mixed ratio 0.56x — both >0.5x.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent annualized","value":"44.02"},"daily_rsi14":{"as_of":"2026-11-19","note":"0.5th percentile vs 2y (context only)","source_ids":["snapshot"],"status":"AVAILABLE","unit":"RSI","value":"26.25"},"dry_powder_yield":{"as_of":"2026-11-19","note":"13-week T-bill (^IRX)","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"4.15"},"dxy":{"as_of":"2026-11-19","note":"+0.69% over 5 sessions","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"103.88"},"fed_funds_effective":{"as_of":"2026-11-17","note":"December hike ~95% priced (CME FedWatch via CNBC)","source_ids":["fred","cnbc_yields"],"status":"AVAILABLE","unit":"percent","value":"3.88"},"gold_rv30":{"as_of":"2026-11-19","note":"63.8th percentile vs 2y","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent annualized","value":"24.45"},"ma200d":{"as_of":"2026-11-19","note":"Spot 17.6% below; 20-session slope -1.85% (falling)","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD/oz","value":"4451.44"},"ma50d":{"as_of":"2026-11-19","note":"Spot 11.1% below; 50dma below 200dma","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD/oz","value":"4128.3"},"nominal_yield10y":{"as_of":"2026-11-19","note":"CNBC intraday 5.085%; Yahoo ^TNX 5.06","source_ids":["cnbc_yields","snapshot"],"status":"AVAILABLE","unit":"percent","value":"5.085"},"real_yield10y":{"as_of":"2026-11-17","note":"Up from 2.39% on Aug 13; 2.78% on Nov 10","source_ids":["fred"],"status":"AVAILABLE","unit":"percent","value":"2.89"},"sma200w":{"as_of":"2026-11-19","note":"Spot 20.43% above; gate-6 upper proximity boundary 3290.34","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD/oz","value":"3046.61"},"spx":{"as_of":"2026-11-19","note":"-5.42% over 5 sessions","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"7181.23"},"trailing_2w_change_pct":{"as_of":"2026-11-19T20:13:52Z","note":"GC Nov 5 close 4113.5 -> canonical 3668.94","source_ids":["snapshot","swissquote"],"status":"AVAILABLE","unit":"percent","value":"-10.81"},"vix":{"as_of":"2026-11-19","note":"+47.8% over 5 sessions","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"27.64"},"weekly_rsi14":{"as_of":"week starting 2026-11-09 (completed)","note":"261 completed closes; in-progress week reads 33.0 (not scored)","source_ids":["snapshot"],"status":"AVAILABLE","unit":"RSI","value":"37.9"}},"reconciliation":{"method":"median of three synchronized live XAU quotes; PAXG execution panel reconciled separately","note":"All three XAU quotes fall within 11 minutes of each other and within 2h of publication; inter-source spread 0.063% (<0.5%), so no dual-extreme EV is required. Frozen Yahoo GC=F/MGC=F bar closes (3664.1/3663.8) are excluded from the median by rule. PAXG median 3659.17 (Binance mid 3663.73, Kraken mid 3659.13, Coinbase mid 3659.22, CoinGecko 3657.88), a 0.27% discount to XAU.","quotes":[{"instrument":"XAU/USD Swissquote (mid)","source_ids":["swissquote"],"state":"live 20:13:52Z","value":"3668.94"},{"instrument":"XAU gold-api","source_ids":["goldapi"],"state":"live 20:13:34Z","value":"3669.6"},{"instrument":"GC=F COMEX Dec","source_ids":["yahoo_gc"],"state":"live 20:03:40Z","value":"3667.3"},{"instrument":"GC=F / MGC=F daily bar","source_ids":["snapshot"],"state":"EXCLUDED — frozen bar close","value":"3664.1"},{"instrument":"PAXGUSDT Binance (mid)","source_ids":["binance"],"state":"live","value":"3663.73"},{"instrument":"PAXGUSD Kraken (mid)","source_ids":["kraken"],"state":"live","value":"3659.13"},{"instrument":"PAXG-USD Coinbase (mid)","source_ids":["coinbase"],"state":"live","value":"3659.22"},{"instrument":"PAXG CoinGecko","source_ids":["coingecko"],"state":"live","value":"3657.88"}],"spread_pct":"0.0627","status":"AVAILABLE"},"regime":{"active_downtrend":true,"daily_rsi14":"26.25","label":"active downtrend — below a falling 200dma and printing 14-month lower lows","ma200_falling":true,"ma200_slope_20_pct":"-1.85","paxg_above_sma20_50_100":false,"price_below_ma200":true,"trend_residual":"shift 6 points Rally -> Retest/Bear and widen downside bands (below major MA AND lower lows)"},"spot":{"as_of":"2026-11-19T20:13:52Z","note":"Median of three live, synchronized XAU quotes (Swissquote mid 3668.94, gold-api 3669.60, GC=F 3667.30); spread 0.063%. PAXG execution median 3659.17 trades at a 0.27% discount.","source_ids":["swissquote","goldapi","yahoo_gc"],"status":"AVAILABLE","unit":"USD/oz","value":"3668.94"}},"narrative":{"arguments":{"discretion_ledger":[{"call":"-1.0","channel":"D1","date":"2026-08-15","falsifier":"PAXG <4020 plus real yield >2.50% and Brent normalization","realized_pnl":null,"size":"none","status":"RETIRED","stop":"N/A"},{"call":"-1.0","channel":"D1","date":"2026-11-19","falsifier":"December-hike odds <50% or GC weekly close >3900 by Dec 4","realized_pnl":null,"size":"none","status":"LIVE","stop":"N/A"},{"call":"14/33/33/20","channel":"D4","date":"2026-11-19","falsifier":"weekly close >3900 (Rally) / daily close <3580 (Retest)","realized_pnl":null,"size":"none","status":"LIVE","stop":"N/A"}],"exit_status":"No §7 trigger. The catastrophic stop tier (PAXG 3800) has fired, so EXIT NOW if a position is held.","position_reconciliation":"EXPIRED + custody UNEXPLAINED: no figure; the prior attested 1.3293894 PAXG is not carried forward; up to 0.5169 PAXG of unauthorized resting buys may have filled.","score_ceiling":"17 on today's pins (standard valuation band-set); P1A/P1B VACUOUS-BLOCKING, P2/P3 LIVE-FALSE.","tier1_calendar":"PCE (Oct) 2026-11-25 08:30 ET is the only tier-1 release in Nov 20-27; NFP Dec 4, FOMC Dec 9 outside; Nov 26 closed, Nov 27 early close."},"bear_case":"Gold is in an active downtrend: 17.6% below a falling 200dma and printing 14-month lows, with the Fed pivoting toward a December hike (~95% priced), the 10y real yield at 2.89%, and the 10y nominal above 5%. Equity liquidation (SPX -5.4% in five days, VIX 27.6) is turning gold into a funding source, while US physical-ETF holders are selling. Positioning has not flushed: managed money still holds a 112K net long and added in the latest week. IF PCE on Nov 25 runs hot, THEN the Retest band 3380-3580 becomes the base case.","bull_case":"Structural demand is intact: central banks bought 321t in Q3 (strongest since Q4 2024) and global gold ETFs set a record 4,275t in October on a fourth straight monthly inflow. Weekly RSI 37.9 is approaching exhaustion and daily RSI sits at the 0.5th percentile of two years. IF PCE is soft and December-hike odds fall below 50%, THEN a reclaim of the 3850-3900 shelf is the Rally path; a daily close below 3580 falsifies it.","primary_action":{"rationale":"The catastrophic PAXG 3800 tier has been breached and D6 forbids lowering it; all accumulation phases are locked. The position quantity must be verified first because the ledger is EXPIRED and custody UNEXPLAINED.","status":"DATA_LIMITED","value":"VERIFY_THEN_EXIT_IF_HELD"},"rationale":"LIVE DATA AND SCORE — Canonical spot is 3668.94/oz, the median of three synchronized live XAU quotes (Swissquote mid 3668.94, gold-api 3669.60, COMEX Dec 3667.30; 0.063% spread). PAXG executes at a 3659.17 median across Binance/Kraken/Coinbase/CoinGecko, 0.27% under XAU. Gold is 34.32% below the 5586.2 ATH, 17.6% below a now-falling 200dma (4451.44, slope -1.85%), 11.1% below the 50dma, and down 10.81% in two weeks — a 14-month low printed today after hawkish FOMC minutes pushed December-hike odds to ~95%. Legs: sentiment 2 (measured fallback; no daily gold fear gauge), momentum 2 (completed weekly RSI 37.9; the in-progress week's 33.0 is not scored), valuation 1 (34.32% drawdown on the standard band-set — the low-vol adaptation is unavailable at a 0.56x/0.67x RV ratio), capitulation 0 (no top-decile volume session in the 24h window, COT managed money +8,727 WoW, global gold ETFs still in inflow), holder 1.5 (official buying strong at 321t in Q3; GLD tonnes -12.15t since Oct 5). Leg sum 6.5 -> mechanical 7 (half-up). D1 -1 -> raw 5.5 -> adjusted 6. No [V]-gate surcharge (corr 0.3518).\nGATES AND VACUITY — 0 of 8 active gates lit (gate 5 N/A; thresholds 3/5/6/7). Gate 8 dims from lit to watch as US physical-ETF holdings fall; every other gate is dark with a relight path in gates.measurement_basis. Attainable ceiling re-derived on today's pins: 2 + 4 + 5 + 3 + 3 = 17 — higher than the prior report's 14 because the prior capped valuation at the low-vol maximum of 2 even though that adaptation was unavailable; on the standard band-set no documented pin holds valuation below 5. So Phase 2 (>=15) is LIVE-FALSE, not vacuous, and Phase 3 (mechanical >=17) is reachable only with every leg maxed. Phase 1A (>=8) has now stood false on four distinct dates (Aug 5, 10, 15, Nov 19): VACUOUS-BLOCKING; same for 1B. The compound mechanical<8 key has stood true on three dates — LIVE, one date short of VACUOUS-PERMISSIVE. The Deep-Value Override is evaluated and is N/A: no tagged tranche exists for it to follow, and mechanical 7 is far below 15. Binding axis: gates on 1A/1B (gate shortfall 3 and 5 exceed the score shortfall 2 and 5), both on 2/3.\nPROBABILITY AND EV — D4 sets Rally/Range/Retest/Bear 14/33/33/20 against the 6-10 baseline 20/35/30/15, via a 6-point active-downtrend residual (below a falling 200dma AND lower lows: YES). Weighted EV 3579.45, -2.44% vs spot; trailing two weeks -10.81%, so EV and momentum agree. Per-scenario contributions: Rally +1.32%, Range +0.41%, Retest -1.70%, Bear -2.48%. The sign is carried by both probability weight (53% Retest+Bear against 14% Rally) and the Bear band's distance; Range and Retest are co-modal, so it is not purely geometry-driven, but the stance below does not rest on the EV sign. Terminal vs extreme: the co-modal Range band 3580-3850 is a terminal expectation; the expected path extreme sits in the Retest band 3380-3580, matching the bearish residual — no base, floor or bottom is claimed. EV calibration line (hand-counted): the prior -1.18% read was followed by -16.24%, correct; negative-sign streak 13 distinct dates, 12 resolved, 7 right / 5 wrong (58.3%) — no majority-contradiction tripwire.\nPOSITION RECONCILIATION — The ledger snapshot is EXPIRED under Hard Rule 8: generated 2026-08-15 (96 days) with holdings_as_of 2026-07-05 (137 days). The tool now labels it FRESH under an event-driven policy; CLAUDE.md's 72-hour band is the governing text and is applied here — that divergence is flagged for the owner. Custody is UNEXPLAINED (live 1.3293894 vs replay 1.5029894 PAXG, no recorded transfers), so no quantity, basis or PnL is reported in either direction, and every unlock reads a cold start (Hard Rule 4). The prior report's 1.3293894 PAXG and 10,741.58 dry powder rested on an owner attestation given on Aug 15; that attestation does not carry 96 days. Drift that matters: the Aug-15 venue state showed five resting PAXG BUY limits the prior report told the owner to cancel. If they were not cancelled, price has since traded through 3909 (Nov 12), 3806 (Nov 14), 3755 and 3703 (Nov 18-19), so up to 0.5169 PAXG (~$1,949) may have filled — unauthorized adds into a breaking market. Only the 3624 order would still be resting.\nOPEN-POSITION BEST-LEVEL AUDIT (conditional on the last-attested long still being held) — No level is absolutely best; this is the best available control under current evidence. Primary action: EXIT NOW. The prior report's catastrophic tier — PAXG 3800, price-only, set Aug 15 and unchanged under D6 — was printed through on Nov 14 (Binance low 3763.57) and closed below on Nov 18 (3736.31); live bid is ~3663.7. D6 forbids lowering it, and its only downward exception (activating a deeper buy zone named in a prior report) does not apply because no buy zone is authorized. Every HOLD candidate — waiting on the compound tier (two weekly closes <3850 + mechanical<8, not yet fired; the current week closes Nov 22 24:00 UTC), a new stop under the 3657 low, a 2xADR stop near 3503, or waiting for PCE — is vetoed, because each would lower a breached catastrophic floor in practice. This is not the Stop-Philosophy failure the framework warns about: that failure is a price stop firing at maximum fear (score 16, F&G 9) with value intact. Here mechanical is 7, no fear gate is lit, and the macro gate has turned hostile. Per unit, an exit at ~3659 sits about 13.1% under the last-attested 4210.50 basis; no USD loss is quoted while custody is unexplained. Sequence: re-export the ledger, cancel any surviving BUY (3624), sell the held PAXG at the live bid, record the exit. Thin holiday liquidity (Nov 26-27) argues for doing it before Thanksgiving rather than through it. This report changed no orders.\nEXIT/TRIM (§7) — Independent of the catastrophic tier, no §7 row fires: campaign mechanical peak 10 vs current 7 is a 3-point drop (25% trim needs 6); weekly RSI is 37.9, not >70; price is far from the ATH; mechanical is not <=3; no post-inflow ETF break has qualified; no narrative break (PAXG issuer/custody is unchanged). The exit comes from the stop tier, not from §7.\nANALYST READ AND D1 LEDGER — The read: this is a rates shock, not a fear washout. Gold's August 'trend repair' was real while real yields eased; it unwound once the Fed pivoted toward a hike and the 10-year went through 5%. The legs show only mild exhaustion (RSI 37.9, drawdown 34%), and the positioning that would mark a flush — managed money dumping 20-30K contracts, US and European ETF holders capitulating — has not shown up yet. Managed money has bled about 32K since late August but added in the latest week, and global ETF holdings set a record in October. That is a market still owned, not one that has given up. What the rubric is missing, both bearish: (1) a policy regime shift, from easing-expectations to ~95% odds of a December hike after the Nov 18 minutes, with the 10y real yield at 2.89% against 2.39% in August — the macro gate sees it, no leg does; (2) a cross-asset liquidation tape (SPX -5.4% and VIX +48% in five sessions, DXY firmer), in which gold is a funding source, not a haven. Against that, official-sector demand (321t in Q3) is a real structural bid, but it is already credited in the holder leg, so counting it again would be double-counting. A positive term was considered and declined: the obvious bullish tells (daily RSI at the 0.5th percentile, GVZ at the 87th) are either a re-weighting of the momentum leg or a proxy the framework measured and rejected. D1 = -1.0, freshly argued — the fourth consecutive report at -1, so the decay rule requires new evidence, and these factors are new. Falsifier: December-hike odds below 50%, or a GC weekly close back above 3900, by the Dec 4 NFP. The prior D1 entry (Aug 15: -1 on trend repair and hedge convexity) is RETIRED: two of its three falsifier legs printed (PAXG <4020; real yield >2.50%) and its trend-repair premise is gone. D2 was not available (score line unmet; gates short by 3). D4 is active at 14/33/33/20. Ledger: 2026-08-15 | D1 | -1.0 | no capital | N/A | PAXG<4020 + RY>2.50% + Brent normalization | RETIRED 2026-11-19 | PnL N/A. 2026-11-19 | D1 | -1.0 | no capital | N/A | hike odds <50% or GC weekly >3900 by Dec 4 | LIVE. 2026-11-19 | D4 | 14/33/33/20 | no capital | N/A | weekly >3900 (Rally) / daily <3580 (Retest) | LIVE. What would change my mind: a COT print showing managed money cut by >=20K (the flush), alongside a soft PCE on Nov 25 that pulls hike odds under 50%. That combination would turn this from a rates shock into a fear setup and bring gates 1 and 9 within reach.\nBULL/BEAR SCORECARD — Bull (4): record global ETF holdings through October; official-sector buying strongest since Q4 2024; weekly momentum now in the 2-point band with daily RSI deeply oversold; the PHYS discount and a high GVZ show stress (context only). Bear (7): price below a falling 200dma with lower lows; hawkish minutes and ~95% hike odds; real yield 2.89% and rising; 10y above 5%; GLD/US physical outflows; COT managed money added in the latest week (no washout); equity-led liquidation with a firmer dollar. Net bearish by 3. Verdict-Confidence Collar ON (mechanical 7 is in the 6-10 band): no bottom/top or resolved-regime claim, and forward statements carry IF->THEN plus falsifiers.\nEXECUTABLE ACTIONS — 1) Re-export the position snapshot today (POST /link, then export) so quantity, dry powder and the fate of the five Aug-15 BUY limits are known. 2) Cancel any surviving PAXG BUY limit (the 3624 order, if live). 3) If PAXG is held, sell it at the live executable bid under the breached 3800 catastrophic tier — ideally before the Nov 26-27 holiday thin-liquidity window — and record the exit and realized loss in the ledger. 4) Authorize no FK tranche; all four phases are LOCKED (adjusted 6, 0/8 gates). 5) Re-score after the Nov 17 COT release and PCE on Nov 25; the first realistic relights are gate 1 (a COT washout) and gate 2 (weekly RSI <30, a completed weekly close below roughly 3420-3450). 6) Reconcile the 0.1736 PAXG ledger replay gap before any future attestation. Cash is a position: it earns the 4.15% T-bill benchmark while it waits.\nTHE PATTERN — IF the Nov 17 COT shows a >=20K managed-money cut AND PCE on Nov 25 is soft enough to pull December-hike odds under 50%, THEN gates 1 and 9 come into reach and a Phase 1A re-evaluation becomes live at the next report (still requiring adjusted >=8 and 3/8 gates). IF PCE is hot and the hike is validated, THEN the Retest band 3380-3580 becomes the base case and gate 6 (<=3290) is the next structural reference. IF gold reclaims 3900 on a weekly close, THEN Rally probability rises, but that is a bounce inside a falling 200dma and authorizes nothing without score and gates.","summary":"No FK tranche: adjusted 6/20 (mechanical 7), 0/8 gates, active downtrend. The prior report's catastrophic PAXG 3800 stop has been breached (Nov 14 print, Nov 18 close), so any still-held PAXG is an EXIT, not a hold. Re-export the ledger first: it is EXPIRED and custody-UNEXPLAINED, and some of the Aug-15 resting buys may have filled."},"out_of_scope":["PAXG issuer solvency, bar-level allocation audit, and off-exchange custody verification are not independently audited in this report.","No exchange order was changed or cancelled by this analysis; recommendations are not executions.","Gold has no crypto perpetual-funding, liquidation, or on-chain-reserve analogue; only documented gold substitutions receive credit."],"position":{"asset":"GOLD","attribution":{"active_tags":[],"open_deals":2,"phase_eligibility_effect":"Cannot infer a phase or unlock the next tranche from quantity/timing.","status":"UNTAGGED"},"basis":{"avg_cost_usd":null,"note":"Ledger reports basis.reliable=true, but custody is UNEXPLAINED and the snapshot is EXPIRED, so no cost basis, unrealized PnL or ROI is quoted. Last owner-attested basis (Aug 15) was 4210.50/PAXG — historical reference only.","reliable":true,"total_cost_usd":null},"custody":{"interpretation":"Live balance 1.3293894 vs fill replay 1.5029894 PAXG (gap 0.1736) with no recorded transfers: a data defect, not a position. No figure is reported in either direction. The Aug-15 owner attestation does not carry forward 96 days.","ledger_asset":"PAXG","live_qty":null,"mismatch_qty":"0.1736","native_ledger_status":"UNEXPLAINED","reconciliation_method":"NONE","requested_asset":"GOLD","status":"UNEXPLAINED","trade_derived_qty":null,"user_attested_current":false},"dry_powder":null,"futures":[],"pnl":{"fee_assumption_pct":"0.10","mark_source":"not computed — no position of record","market_value_usd_at_paxg_median":null,"realized_usd":null,"unrealized_usd_at_paxg_median":null},"quantity":null,"reconciliation":"EXPIRED under Hard Rule 8: generated_at 2026-08-15 (96 days) and holdings_as_of 2026-07-05 (137 days) — the tool's newer EVENT_DRIVEN policy prints FRESH, but CLAUDE.md's 72h band governs and is applied. Custody UNEXPLAINED. Cold start per Hard Rule 4 for every unlock purpose. Prior report's narrated 1.3293894 PAXG / 10,741.58 dry powder rested on an Aug-15 attestation and is NOT carried forward as fact. The Aug-15 venue state also showed five resting PAXG BUY limits (3909/3806/3755/3703/3624); price has since traded through the first four, so up to 0.5169 PAXG (~US$1,949) may have filled without authorization — unknown until the ledger is re-exported. GOLD would be held as PAXG, not bullion.","status":"EXPIRED"},"position_controls":{"action":{"rationale":"Conditional on the last-attested PAXG long still being held: the prior report's catastrophic PAXG 3800 tier was printed through on Nov 14 (low 3763.57) and closed below on Nov 18 (3736.31). D6 forbids lowering it and no named-zone exception applies, so the control resolves to exit. If the book is already flat, this collapses to NO ACTION.","status":"DATA_LIMITED","value":"EXIT_NOW_IF_HELD"},"candidate":{"board":[{"candidate":"Actual venue state","reason":"Unknown: last order-level snapshot is Aug 15; resting buys may have filled or been cancelled.","score":null,"veto":true},{"candidate":"Prior catastrophic PAXG 3800 (price-only) -> EXIT NOW at live bid ~3663","dimensions":{"coherence":2,"event":1,"execution":2,"noise":2,"thesis":2},"reason":"Breached; enforcing the unchanged D6 baseline is the only non-vetoed protective outcome. Execution-native PAXGUSDT.","score":9,"veto":false},{"candidate":"Prior compound: two weekly closes below PAXG 3850 AND mechanical <8","reason":"Not yet fired (week of Nov 9 closed 3887.59; current week closes Nov 22 24:00 UTC), but holding on it after the catastrophic tier broke would be a de facto widening of that tier.","score":null,"veto":true},{"candidate":"New structural stop below the 3657 14-month low / ~3600","reason":"Lowers the catastrophic floor without a D6 exception.","score":null,"veto":true},{"candidate":"2xADR volatility stop ~3503","reason":"Lowers the catastrophic floor without a D6 exception.","score":null,"veto":true},{"candidate":"HOLD and wait for PCE (Nov 25)","reason":"Event-hope is not a control and conflicts with a fired catastrophic tier.","score":null,"veto":true}],"data_as_of":"2026-11-19T20:13:52Z","phrase":"no level is absolutely best; this is the best available control under current evidence.","primary_action":"EXIT_NOW"},"execution_audit":{"instrument":"PAXGUSDT/PAXGUSD","orders_changed":false,"ratio_verified":"PAXG median 3659.17 is 0.27% below XAU 3668.94","stop_zone_coherence_after_cancel":true,"stop_zone_coherence_current":null,"stop_zone_test_after_cancel":"No authorized buy zone is named in this report = N/A/pass","stop_zone_test_current":"Unknown — if the 3624 resting BUY is still live, 3800 is not strictly below it (FAIL); cancel it first","trigger_semantics":"Catastrophic is price-only (print-through); compound needs two weekly closes plus mechanical<8; no structural/volatility alternative may replace either.","underlying_reference":"XAU/USD (Swissquote/gold-api) and GC=F"},"ladder":{"alerts_only":[{"price":"3850-3900","reason":"Broken shelf; a reclaim is a Rally-band trigger, not a re-entry authorization"}],"quantity_check":"No trim targets — the controlling action is a full exit of whatever PAXG is held.","remaining_after_both_paxg":null,"status":"SUPERSEDED_BY_EXIT","targets":[]},"liquidation_zone":{"reason":"No futures or leveraged PAXG position is known.","status":"NOT_APPLICABLE"},"pnl":{"exit_vs_last_attested_basis_pct_per_unit":"-13.1","note":"Per-unit only: 3659 vs the Aug-15 attested 4210.50 basis. No USD figure is quoted while custody is UNEXPLAINED and the snapshot is EXPIRED."},"ratchet":{"catastrophic_current":"3800","catastrophic_prior":"3800","checkpoint_current":"2026-08-07 expired; not rolled later","checkpoint_prior":"2026-08-07","compound_floor_current":"3850","compound_floor_prior":"3850","migration":"None","score_line_current":"8","score_line_prior":"8","status":"PASS"},"required":true,"risk":{"current_paxg_weight_pct":null,"event_risk":"PCE Nov 25 08:30 ET; Thanksgiving closure Nov 26 with PAXG trading 24/7 through it; NFP Dec 4; FOMC Dec 9.","gap_risk":"PAXG trades through the US holiday while COMEX is shut — thin liquidity can gap a stop-limit.","issuer_custody_risk":"PAXG is a tokenized allocated-gold claim, not physical bullion in the user's possession.","weight_if_all_buys_fill_pct_before_market_move":null},"selection":{"catastrophic":"PAXG 3800 unchanged (D6). It has fired.","certainty":"best-available-not-absolute","compound":"3850 x2 weekly closes + mechanical<8 remains the recorded compound tier; moot once exited.","immediate":"1) Re-export the ledger and confirm PAXG quantity + which of the five Aug-15 BUY limits filled. 2) Cancel any remaining BUY limit (3624). 3) If PAXG is held, exit it at the live executable bid.","orders_changed":false,"primary":"EXIT NOW if held; NO ADD"},"status":"DATA_LIMITED","venue_order":{"current_buy_orders":[],"current_protective_sell":null,"locked_notional_usd":null,"orders_changed":false,"recommended_sequence":["Re-export position snapshot","Cancel any surviving BUY limit","Sell held PAXG at live bid","Confirm flat and record the exit"]},"veto":{"active":true,"reasons":["Catastrophic 3800 has been breached; any HOLD candidate would lower it de facto.","D6 prohibits lowering 3800 without a named-zone exception, and no deeper buy zone is authorized.","Position quantity is unverified (EXPIRED + UNEXPLAINED)."],"resolution":"Verify, then exit if held."}},"report_id":"gold_fallen_knives_20261119_1530","risk_controls":{"carry":{"dry_powder_yield_pct":"4.15","long_borrow_cost":"none observed","note":"Idle cash earns the 13-week T-bill 4.15%; with a hiking Fed that benchmark is rising.","status":"AVAILABLE","veto":false},"concentration":{"action":"Unknown until re-export; any filled Aug-15 resting buys were unauthorized concentration.","current_weight_pct":null,"potential_weight_if_buys_fill_pct":null,"status":"DATA_LIMITED"},"ratchet":{"catastrophic":"3800 unchanged","checkpoint":"2026-08-07 not extended","compound":"3850 AND mechanical<8 unchanged","parameters_changed":false,"status":"PASS"},"stops":{"catastrophic_paxg":"3800","coherence_after_cancel":true,"coherence_current":null,"compound_close_count":2,"compound_floor_paxg":"3850","compound_score_line_mechanical_below":"8","current_deepest_buy_floor":null,"reason":"Catastrophic tier breached; enforce, do not widen. No authorized buy zone exists, so the coherence test is N/A/pass once any surviving 3624 BUY is cancelled.","status":"AVAILABLE","stop_realignment_owed":false},"time_stops":{"action":"Checkpoint 2026-08-07 expired 104 days ago; reassessed here and resolved by the catastrophic breach. D6 bars rolling it later.","prior_checkpoint":"2026-08-07","state":"expired","status":"AVAILABLE"}},"run":{"prior_report_id":"gold_fallen_knives_20260815_1210","prior_report_sha256":null,"run_id":"20261119-2011-449cb056","snapshot_id":"sha256:449cb056d551b883dc2cb5e73affb2037580dc2270282d7cd15f2fc3472dce88","tool_hashes":{"compute":"sha256:cb58b6c3bc543e668dc75e84a8ce08f2653147c84e355011b9bb4eaedc65c4eb","fetch":"sha256:7296bd05f390f9004cf7110ac249df36f87dfb28726356b208bd7519a85750ba","snapshot":"sha256:226b09178cf62b570e7baf61660373d68288f2f89720f9534b72fa8e2bf61b96"}},"schema":"report-machine/2","score":{"adjusted":6,"caps":[{"cap":2,"field":"sentiment","reason":"Measured gold fallback after GVZ/PHYS rejection (2026-08-05)"},{"field":"valuation","reason":"Low-vol adaptation unavailable (RV ratio >0.5x); standard drawdown band-set used, no documented pin below its max of 5"},{"derivation":"sentiment 2 (pinned) + momentum 4 + valuation 5 (standard band-set, unpinned) + capitulation 3 + holder 3","field":"attainable_ceiling","value":17},{"field":"line_states","value":["P1A adjusted>=8 VACUOUS-BLOCKING (false on Aug 5/10/15 and Nov 19)","P1B adjusted>=11 VACUOUS-BLOCKING","P2 adjusted>=15 LIVE-FALSE (ceiling 17)","P3 mechanical>=17 LIVE-FALSE at the ceiling (requires every leg maxed)","Override mechanical>=15 LIVE-FALSE, evaluated: N/A (no tagged deployed tranche)","compound mechanical<8 LIVE-TRUE on three distinct dates (Aug 10, Aug 15, Nov 19)"]}],"discretion":-1,"legs":{"capitulation":0,"holder":1.5,"momentum":2,"sentiment":2,"valuation":1},"mechanical":7,"penalties":[],"raw":5.5,"rounding":"half-up"},"sources":{"admiral_cal":{"as_of":"2026-11-19","kind":"calendar","name":"Admiral Markets 2026 market calendar","note":"Next FOMC decision Dec 9; Thanksgiving Nov 26 closed; Nov 27 early close.","retrieved_at":"2026-11-19T20:17:00Z","url":"https://admiralmarkets.com/education/articles/general-trading/market-calendar-2026"},"bea_sched":{"as_of":"2026-11-19","kind":"official calendar","name":"BEA release schedule","note":"Personal Income and Outlays, October 2026: Nov 25, 08:30 ET.","retrieved_at":"2026-11-19T20:19:00Z","url":"https://www.bea.gov/index.php/news/schedule/full"},"binance":{"as_of":"2026-11-19T20:13:39Z","kind":"venue","name":"Binance PAXGUSDT book ticker + klines","note":"Bid 3663.72 / ask 3663.73; daily and weekly klines for stop semantics.","retrieved_at":"2026-11-19T20:13:39Z","url":"https://api.binance.com/api/v3/ticker/bookTicker?symbol=PAXGUSDT"},"bls_dec":{"as_of":"2026-11-19","kind":"official calendar","name":"BLS December 2026 release schedule","note":"November Employment Situation: Fri Dec 4, 08:30 ET (outside the five-session window).","retrieved_at":"2026-11-19T20:19:00Z","url":"https://www.bls.gov/schedule/2026/12_sched_list.htm"},"cftc":{"as_of":"2026-11-10","kind":"regulator","name":"CFTC Disaggregated Futures COT 2026 archive","note":"COMEX gold managed money: 127,406 long / 15,065 short = 112,341 net (+8,727 WoW). File updated 2026-11-13.","retrieved_at":"2026-11-19T20:14:00Z","url":"https://www.cftc.gov/files/dea/history/fut_disagg_txt_2026.zip"},"cnbc_yields":{"as_of":"2026-11-19","kind":"news","name":"CNBC — Treasury yields inch higher (Nov 19)","note":"10y +~2bp to 5.085%; CME FedWatch ~95% odds of a December quarter-point hike after the Oct minutes.","retrieved_at":"2026-11-19T20:15:00Z","url":"https://www.cnbc.com/amp/2026/11/19/us-treasury-yields-investors-us-economy.html"},"coinbase":{"as_of":"2026-11-19T20:12:26Z","kind":"venue","name":"Coinbase Exchange PAXG-USD ticker","note":"Bid 3658.98 / ask 3659.46.","retrieved_at":"2026-11-19T20:13:39Z","url":"https://api.exchange.coinbase.com/products/PAXG-USD/ticker"},"coingecko":{"as_of":"2026-11-19T20:12:44Z","kind":"aggregator","name":"CoinGecko PAX Gold USD","note":"3657.88.","retrieved_at":"2026-11-19T20:13:39Z","url":"https://api.coingecko.com/api/v3/simple/price?ids=pax-gold&vs_currencies=usd&include_last_updated_at=true"},"etfdb_gld":{"as_of":"2026-11-12","kind":"secondary","name":"ETFdb GLD fund flows","note":"1-month net flows -US$1.53bn; 5-day +US$75.3mn (listing dated Nov 12).","retrieved_at":"2026-11-19T20:18:00Z","url":"https://etfdb.com/etf/GLD/"},"fred":{"as_of":"2026-11-17","kind":"official data","name":"FRED DFII10 / DGS10 / DFF","note":"10y TIPS real yield 2.89% (Nov 17; 2.39% in Aug); 10y nominal 5.10%; effective fed funds 3.88%.","retrieved_at":"2026-11-19T20:16:00Z","url":"https://fred.stlouisfed.org/graph/fredgraph.csv?id=DFII10"},"gld_jin10":{"as_of":"2026-11-18","kind":"secondary","name":"SPDR Gold Trust daily tonnes (Jin10 via Longbridge)","note":"1,044.123t on Nov 18 (-4.56t d/d); 1,048.683t Nov 17; 1,046.118t Nov 16.","retrieved_at":"2026-11-19T20:18:00Z","url":"https://longbridge.com/en/news/306030435"},"gld_macromicro":{"as_of":"2026-10-05","kind":"secondary","name":"MacroMicro SPDR Gold Trust tonnes","note":"1,056.27t on 2026-10-05.","retrieved_at":"2026-11-19T20:18:00Z","url":"https://en.macromicro.me/series/3069/gold-spdr-gold-trust-etf-tonnes"},"goldapi":{"as_of":"2026-11-19T20:13:34Z","kind":"aggregator","name":"gold-api.com XAU spot","note":"Live spot 3669.60.","retrieved_at":"2026-11-19T20:13:34Z","url":"https://api.gold-api.com/price/XAU"},"kraken":{"as_of":"2026-11-19T20:13:39Z","kind":"venue","name":"Kraken PAXGUSD ticker","note":"Bid 3659.02 / ask 3659.23.","retrieved_at":"2026-11-19T20:13:39Z","url":"https://api.kraken.com/0/public/Ticker?pair=PAXGUSD"},"ledger":{"as_of":"2026-07-05T22:35:37Z","kind":"ledger","name":"Personal-accounting PAXG position snapshot","note":"generated_at 2026-08-15T09:30Z, holdings_as_of 2026-07-05; no owner attestation this session; custody UNEXPLAINED.","retrieved_at":"2026-11-19T20:05:00Z","url":"exports/position-snapshot-2026-08-15_09-30-02-628Z.json"},"mitrade":{"as_of":"2026-11-19","kind":"news","name":"Mitrade — gold breaks 14-month low on hawkish Fed minutes","note":"Spot broke below 3,750 after FOMC minutes signalled further hikes.","retrieved_at":"2026-11-19T20:15:00Z","url":"https://www.mitrade.com/insights/commodity-analysis/gold/gold-breaks-14-low-hawkish-fed-minutes"},"ny_fed_cal":{"as_of":"2026-11-19","kind":"official calendar","name":"New York Fed economic indicators calendar, November 2026","note":"Personal income/PCE (Oct) and GDP Q3 second estimate, Nov 25 08:30 ET.","retrieved_at":"2026-11-19T20:17:00Z","url":"https://www.newyorkfed.org/research/calendars/i-nov26.html"},"paxos":{"as_of":"2026-11-19","kind":"issuer","name":"Paxos PAX Gold product page","note":"Issuer/custody counterparty context for the PAXG alias.","retrieved_at":"2026-11-19T20:19:00Z","url":"https://www.paxos.com/paxgold"},"snapshot":{"as_of":"2026-11-19T20:11:24Z","kind":"computed","name":"Deterministic GOLD/BTC/macro snapshot","note":"Yahoo GC=F/MGC=F daily+weekly candles, GVZ/PHYS context, macro block; FRED legs errored in-tool and were re-fetched directly.","retrieved_at":"2026-11-19T20:11:24Z","url":"data/runs/20261119-2011-449cb056/snapshot.json"},"swissquote":{"as_of":"2026-11-19T20:13:52Z","kind":"venue","name":"Swissquote XAU/USD bbo quote","note":"Live spot bid 3668.59 / ask 3669.28 (mid 3668.94).","retrieved_at":"2026-11-19T20:13:52Z","url":"https://forex-data-feed.swissquote.com/public-quotes/bboquotes/instrument/XAU/USD"},"wgc_cb":{"as_of":"2026-10-30","kind":"secondary","name":"WGC Q3 2026 Gold Demand Trends (via KuCoin News summary)","note":"Central banks +321t in Q3 2026, strongest quarter since Q4 2024; 675t YTD through September.","retrieved_at":"2026-11-19T20:18:00Z","url":"https://www.kucoin.com/news/flash/world-gold-council-q3-2026-global-gold-etfs-see-211-ton-net-inflow-central-bank-purchases-hit-2024-high"},"wgc_etf":{"as_of":"2026-11-05","kind":"industry body","name":"World Gold Council — Gold ETF Flows: October 2026","note":"Global +US$2.7bn, holdings +19t to record 4,275t; North America -US$512mn (only outflow region); Europe +1.8bn; Asia +1.3bn.","retrieved_at":"2026-11-19T20:18:00Z","url":"https://www.gold.org/goldhub/research/gold-etfs-holdings-and-flows/2026/11"},"yahoo_gc":{"as_of":"2026-11-19T20:03:40Z","kind":"venue","name":"Yahoo GC=F intraday chart meta","note":"COMEX front-month 3667.30 at 20:03:40Z (futures, small basis vs spot).","retrieved_at":"2026-11-19T20:13:40Z","url":"https://query1.finance.yahoo.com/v8/finance/chart/GC%3DF?interval=1m&range=1d"},"yahoo_gold":{"as_of":"2026-11-19","kind":"news","name":"Yahoo Finance — gold opened at lowest level in 14 months","note":"Lowest since September 2025.","retrieved_at":"2026-11-19T20:15:00Z","url":"https://finance.yahoo.com/personal-finance/investing/article/gold-prices-today-thursday-november-19-2026-gold-price-opened-at-the-lowest-level-in-14-months-122258391.html"},"yahoo_series":{"as_of":"2026-11-18","kind":"venue","name":"Yahoo daily GC=F / GLD / ^GSPC series (6mo)","note":"Inputs to the 30-session log-return correlation and the 90-session volume distribution.","retrieved_at":"2026-11-19T20:16:00Z","url":"https://query1.finance.yahoo.com/v8/finance/chart/GLD?interval=1d&range=6mo"}},"stale_inputs":["Ledger holdings_as_of 2026-07-05 and generated_at 2026-08-15 — EXPIRED; no attestation this session.","Central-bank buying is Q3 (through September) data; October/November official-sector figures not yet published.","Tool calendar-tier1.json entries are >30 days stale and carry no PCE entry; the tier-1 window was verified against BEA, BLS and the NY Fed calendar instead."],"substitutions":[{"field":"position_asset","original":"physical/spot GOLD","rationale":"Hard Rule 8 ledger alias; disclosed issuer/custody and premium/discount risk.","substitute":"PAXG"},{"field":"gold_holder_behavior","original":"crypto LTH supply and exchange reserves","rationale":"(a) official-sector accumulation, (b) 30-day physical-ETF (GLD) holdings.","substitute":"central-bank buying plus GLD tonnes"},{"field":"correlation_asset","original":"spot GOLD daily closes","rationale":"Liquid listed proxy with clean daily closes, paired with ^GSPC.","substitute":"GLD daily closes"},{"field":"gold_capitulation_b","original":"perpetual funding","rationale":"Codified gold substitution; net longs rose WoW, so no credit.","substitute":"CFTC managed-money washout"},{"field":"gold_capitulation_c","original":"crypto ETF/exchange outflow","rationale":"Codified gold substitution; global flows positive, so no credit.","substitute":"physical-gold ETF outflow spike"}],"tagging":{"active_tags":[],"entries":[{"canonical_tag":"FK-P1A-GOLD-20261119-1530","decision":"LOCKED","instrument_class":"non_crypto_derivative","phase":"1A"},{"canonical_tag":"FK-P1B-GOLD-20261119-1530","decision":"LOCKED","instrument_class":"non_crypto_derivative","phase":"1B"},{"canonical_tag":"FK-P2-GOLD-20261119-1530","decision":"LOCKED","instrument_class":"non_crypto_derivative","phase":"2"},{"canonical_tag":"FK-P3-GOLD-20261119-1530","decision":"LOCKED","instrument_class":"non_crypto_derivative","phase":"3"}],"instrument_class":"non_crypto_derivative","reserved_tags":["FK-P1A-GOLD-20261119-1530","FK-P1B-GOLD-20261119-1530","FK-P2-GOLD-20261119-1530","FK-P3-GOLD-20261119-1530"],"schema":"report-phase-registry/2","status":"REGISTERED"},"timestamps":{"data_as_of":"2026-11-19T20:13:52Z","generated_at":"2026-11-19T20:30:00Z","report_at":"2026-11-19T20:30:00Z","timezone":"America/New_York"},"verdict":{"primary_action":{"rationale":"Catastrophic tier breached; enforce, never widen; verify quantity because the ledger is EXPIRED/UNEXPLAINED.","status":"DATA_LIMITED","value":"VERIFY_THEN_EXIT_IF_HELD"},"statement":"Stand aside on accumulation (adjusted 6/20, 0/8 gates). If PAXG is still held, exit it: the 3800 catastrophic stop fired on Nov 14/18 and may not be lowered.","status":"EXIT"},"watchlist":[{"item":"Re-export the position snapshot","status":"AVAILABLE","trigger":"Immediate — quantity, fills of the Aug-15 BUY limits, and dry powder are unknown."},{"item":"Catastrophic exit (if held)","status":"AVAILABLE","trigger":"Fired: PAXG printed through 3800 on Nov 14 and closed below on Nov 18."},{"item":"PCE (Oct) — tier-1","status":"AVAILABLE","trigger":"Nov 25 08:30 ET; hot = Retest/Bear, soft = Rally."},{"item":"COT washout","status":"AVAILABLE","trigger":"Managed-money net-long decline of 20-30K or >=15% in the Nov 17 print, then held/extended on the following print -> gate 1 provisional/lit and capitulation (b)."},{"item":"Weekly RSI <30","status":"AVAILABLE","trigger":"Completed-week close below roughly 3420-3450 -> gate 2 and momentum leg 4."},{"item":"Gate 6 proximity","status":"AVAILABLE","trigger":"Spot <=3290 (within 8% of the 200-week SMA)."},{"item":"Valuation band","status":"AVAILABLE","trigger":"Drawdown >=40% (spot <=3351.7) -> valuation leg 2 on the standard band-set."}]}
```
