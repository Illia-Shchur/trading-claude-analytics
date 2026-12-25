# BTC — Fallen Knives — 2026-11-19 15:11

## 1. Decision snapshot

| Decision field | Reading |
| --- | --- |
| Asset / framework | BTC · Fallen Knives |
| Report time | 2026-11-19 15:11 (America/New_York) |
| Verdict | • DEPLOY — BTC adjusted 12/20 (mechanical 12, raw 12, D1=0); gates 3/9, [V] 3. Phase 1A (10%) AUTHORIZED as a resting ladder at 58-61K only; 1B/2/3 locked. 100% dry until a fill prints. Position controls DATA_LIMITED (custody UNEXPLAINED). |
| Adjusted score | **12/20** (mechanical 12, raw 12) |
| Confirmation gates | 3/9 active passed |
| Position | ⚠️ DATA_LIMITED · quantity unavailable BTC |
| Deployment | 0% deployed · 100% dry |
| Primary action | **ADD_ONLY_IF_UNLOCKED** — Mechanical 1A unlock on score and gates. The fill is restricted to a resting ladder in the named 58-61K zone, below spot. EV is demoted and is not the basis. |

## 2. Market, evidence, and data quality

| Measure | Value | Status | Confidence | As of | Reading / source |
| --- | --- | --- | --- | --- | --- |
| Canonical spot | $62,163 | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | Median of three synchronized CoinGecko/Binance/Coinbase venue-timestamped quotes.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| All-time high | $126,080 | ✅ AVAILABLE | — | 2025-10-06 | CoinGecko ATH endpoint returned HTTP 429 this run; ATH carried from the prior report's snapshot print (an ATH cannot fall).<br>Sources: [prior](reports/btc_fallen_knives_20260921_0541.json) |
| Drawdown from ATH | 50.70% | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | 1 - 62163/126080.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| ADR-5 | $2,527.92 | ✅ AVAILABLE | — | 2026-11-19 | Five Yahoo daily sessions Nov15-19 (Nov19 partial UTC day included by the tool; crypto has no holiday-abbreviated sessions).<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Brent | $89.61 | ✅ AVAILABLE | — | 2026-11-19 | -6.48% over 5 sessions.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Coinbase premium | -0.001% | ✅ AVAILABLE | — | 2026-11-18 | Negative 4 consecutive completed days.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Daily rsi14 | 20.82 Wilder RSI14 daily | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | —<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Deribit atm iv | 45.64% | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | Dec11 expiry; 90/110 moneyness skew +9.89 (puts richer).<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Dry-powder yield | 4.15% | ✅ AVAILABLE | — | 2026-11-19 | 13-week T-bill discount-rate benchmark.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Dxy | 103.91 index | ✅ AVAILABLE | — | 2026-11-19 | —<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Exchange reserve 30d pct | 1.148% | ✅ AVAILABLE | — | 2026-11-18 | Native reserve +30,786 BTC over 30d; USD net-flow series shows -$5.97B net outflow over the same window (series disagree; native reserve is the scored input).<br>Sources: [coinmetrics](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics) |
| Funding mean annualized | 6% | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | Binance 45 intervals; longest negative run 0.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Futures cvd 3d | -$546,545,468.31 | ✅ AVAILABLE | — | 2026-11-19T20:00:00.000Z | Binance single-venue.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Gold | $3,668.8 | ✅ AVAILABLE | — | 2026-11-19 | COMEX front month; -5.57% over 5 sessions.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Irx | 4.15% | ✅ AVAILABLE | — | 2026-11-19 | —<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Long short account ratio | 3.6019 ratio | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | Binance account-weighted, 100th percentile of ~30d history, rising; single venue.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Ma200 | $72,637.8 | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | 200-day SMA, falling (20-session slope -0.65%).<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Ma200w | $67,973.67 | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | Yahoo 5y weekly, 261 completed closes; spot -8.55% vs SMA.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Ma50 | $78,149.41 | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | —<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Move | 94.91 index | ✅ AVAILABLE | — | 2026-11-19 | —<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Mvrv ratio | 1.176 ratio | ✅ AVAILABLE | — | 2026-11-18 | Implied realized price ~52,860.<br>Sources: [coinmetrics](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics) |
| Mvrv z | 0.305 reconstructed MVRV-Z | ✅ AVAILABLE | — | 2026-11-18 | —<br>Sources: [coinmetrics](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics) |
| Nasdaq composite | 23,877.65 index | ✅ AVAILABLE | — | 2026-11-19 | -5.87% over 5 sessions.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Oi binance usd | $6,098,545,310.2 | ✅ AVAILABLE | — | 2026-11-18 | 35.3% below 90d high (Sep21).<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Spot | $62,163 | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | Median of CoinGecko 62163 / Binance 62194.02 / Coinbase 62113.17, all venue-timestamped within the 120-min window; spread 0.13%.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Spot cvd 24h | -$50,951,910.44 | ✅ AVAILABLE | — | 2026-11-19T20:00:00.000Z | Binance single-venue completed 4h bars.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Spot cvd 3d | $186,508,411.36 | ✅ AVAILABLE | — | 2026-11-19T20:00:00.000Z | Binance single-venue completed 4h bars.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Spx | 7,173.88 index | ✅ AVAILABLE | — | 2026-11-19 | -5.51% over 5 sessions.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Spx breadth 200dma | 51.69% | ✅ AVAILABLE | — | 2026-11-18 | —<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Stablecoin supply 30d pct | -4.36% | ✅ AVAILABLE | — | 2026-11-19T20:05:33.130Z | DefiLlama aggregate $175.0B; disclosed context.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Us10y | 5.06% | ✅ AVAILABLE | — | 2026-11-19 | —<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Vix | 27.46 index | ✅ AVAILABLE | — | 2026-11-19 | +46.8% over 5 sessions.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Weekly RSI-14 | 38.63 Wilder RSI14 weekly | ✅ AVAILABLE | — | week starting 2026-11-09 | 261 completed closes; live week excluded (36.05 including live week, same band).<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |

**Regime:** • Bear continuation: below a falling 200dma, lower lows, seventh weekly decline in progress; extreme fear — Active downtrend: Yes; Bounce age sessions: 1; Bounce pct: 0.23; Gap narrowed 20: Yes; Gap now pct: 7.59; Insufficient: —; Label: Bear continuation: below a falling 200dma, lower lows, seventh weekly decline in progress; extreme fear; Low 40s: 62,017.38; Ma200: 72,637.8; Ma200 falling: Yes; Ma200 slope20 pct: -0.65; Ma50: 78,149.41; Ma50 below ma200: No; Price below ma200: Yes; Rsi14: 20.82; Rsi14 confidence: ok; Sessions low to high: 0; Structure b: No; Trend residual: YES: below a falling 200dma and making lower lows. 6pp Rally->Retest/Bear residual applied. The Override quarter-size throttle would bind if the Override were ever in play (N/A, no deployed tranche).; Within 3pct of ma200: No; Within 3pct of ma50 from below: No

### Spot reconciliation

**✅ AVAILABLE** — Median of three synchronized independent sources; spread 0.13%

| Instrument | Value | State | Sources |
| --- | --- | --- | --- |
| CoinGecko bitcoin | $62,163 | ✅ LIVE | [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Binance BTCUSDT | $62,194.02 | ✅ LIVE | [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Coinbase BTC-USD | $62,113.17 | ✅ LIVE | [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Yahoo BTC-USD (last daily close) | $62,117.44 | • EXCLUDED | [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |

> Spread 0.13% among synchronized venue quotes (<0.5%); simultaneous small dispersion, not staleness. No EV two-extreme stress required.

### Evidence inputs

| Input | Value | Status | Confidence | As of | Rationale / source |
| --- | --- | --- | --- | --- | --- |
| Correlation | 0.6383 Pearson daily return correlation, 30 sessions | ✅ AVAILABLE | MEDIUM | 2026-11-19 | Computed from Yahoo BTC-USD and ^GSPC common-session closes. Surcharge only above 0.7.<br>Sources: [yahoo](https://query1.finance.yahoo.com/v8/finance/chart/BTC-USD?range=6mo&interval=1d) |
| Cpi | 0.4 headline / 0.3 core MoM% | ✅ AVAILABLE | MEDIUM | 2026-11-10 | No YoY published for October (2025 shutdown gap); Sep core YoY 2.6%.<br>Sources: [cpi](https://www.bls.gov/news.release/cpi.htm) |
| Etf flows | -2,900 USD millions November MTD | ✅ AVAILABLE | MEDIUM | 2026-11-18 | Nov18 -$306.4M, Nov17 -$239.9M; MTD ~-$2.9B (Bitcoin.com: -$2.58B); Oct19-23 week -$442.6M; AUM ~$77.7B. >=2% AUM trailing-month bar met on every pairing.<br>Sources: [farside](https://www.coininsider.org/news/bitcoin-etf-outflows-november-near-three-billion/), [sosovalue](https://www.kucoin.com/news/flash/bitcoin-etfs-lose-306-5m-on-nov-18-november-outflows-near-2-9b), [news](https://www.coindesk.com/markets/2026/11/19/live-updates-bitcoin-nears-usd64-000-as-anthropic-s-record-ipo-lifts-tech) |
| Funding | 0 longest negative run (intervals) | ✅ AVAILABLE | HIGH | 2026-11-19T20:05:33.130Z | Binance 45 intervals, mean +6% annualized. Capitulation (b) not met.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Holder | 1.148% | ✅ AVAILABLE | MEDIUM | 2026-11-18 | Reserve rising, so (b) fails. True LTH provider-gated, so (a) is held 0. Holder total 0.<br>Sources: [coinmetrics](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics), [glassnode](https://research.glassnode.com/btc-market-pulse-week-47-2026/) |
| Liquidations | 1,930 USD millions marketwide 24h (Nov14) | ✅ AVAILABLE | MEDIUM | 2026-11-14 | Largest day since February (Coinotag citing CoinGlass); Bitfinex Alpha ~$2.01B Nov14-15. Market-wide scope. Latest 24h Nov18 $377M.<br>Sources: [liquidations](https://en.coinotag.com/bitcoin-long-liquidations-1-8b-largest-since-february) |
| Macro | risk-off qualitative | ✅ AVAILABLE | MEDIUM | 2026-11-19 | SPX -5.5%/5d, VIX 27.5, 10y 5.06%, DXY 103.9, gold -5.6%: broad deleveraging; gate 9 dark.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json), [fed](https://bankingjournal.aba.com/2026/11/fomc-minutes-show-close-call-over-possible-rate-hike/) |
| Policy rate | 3.75-4.00% | ✅ AVAILABLE | MEDIUM | 2026-10-28 | Oct hold 10-2 (two hike dissents); Dec9 hike ~100% priced.<br>Sources: [fed](https://bankingjournal.aba.com/2026/11/fomc-minutes-show-close-call-over-possible-rate-hike/) |
| Sentiment | 11 F&G three-day average | ✅ AVAILABLE | HIGH | 2026-11-19 | Daily 10/11/12 (Nov19/18/17); spot 10 Extreme Fear. Daily <=15 streak 6. CoinMarketCap-type secondary not needed; pinned provider only.<br>Sources: [sentiment](https://api.alternative.me/fng/?limit=30) |
| Spot | $62,163 | ✅ AVAILABLE | HIGH | 2026-11-19T20:05:33.130Z | Three-source synchronized median (CoinGecko/Binance/Coinbase), spread 0.13%.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| Valuation | 0.305 reconstructed MVRV-Z | ✅ AVAILABLE | MEDIUM | 2026-11-18 | Coin Metrics reconstruction (5968 obs); ratio 1.176. <=0.5 earns 4.<br>Sources: [coinmetrics](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics) |
| Weekly RSI-14 | 38.63 Wilder RSI14 | ✅ AVAILABLE | HIGH | week starting 2026-11-09 | 261 completed weekly closes, live week excluded; consistent with Sep21's 58.69 after a -25% move. <=40 earns 2.<br>Sources: [snapshot](data/runs/20261119-2005-0dab82f0/snapshot.json) |

**Data gaps:** 6 · **stale inputs:** 4 · **out of scope:** 3

**Data gaps**

- **custody** — ⚠️ DATA_LIMITED — No position quantity, PnL or live stop selection; export predates the Binance breach.
- **true_LTH30d** — — NOT_COVERED — Holder (a) held 0 and gate 8 dark. Debt >=3 reports: cannot be obtained because CoinMetrics Community excludes true LTH and Glassnode's series is paywalled; no proxy substituted.
- **liquidation_distribution** — ✅ AVAILABLE — Rank sourced via 'largest since February' (Coinotag) plus Bitfinex magnitude. No full 90d series downloaded; the rank claim is secondary-sourced.
- **ETF_trailing_month_exact** — ⚠️ DATA_LIMITED — Oct20-31 daily rows not retrieved; MTD alone is >=2.7% of AUM, and the October tail was net negative, so the gate verdict does not depend on it.
- **macro_FRED** — ⚠️ DATA_LIMITED — FRED timed out (real yield, HY OAS, NFCI, net liquidity unavailable); Yahoo yields used.
- **ATH** — ⚠️ DATA_LIMITED — CoinGecko 429; ATH carried (non-decreasing quantity).

**Stale inputs**

- True LTH subcomponent held at 0, provider-gated for >=3 reports; reason stated in data_gaps.
- Liquidation stale-input debt (held since Aug22) RETIRED: replaced by a sourced Nov14 rank.
- Position snapshot Aug15 (holdings Jul5) is still the newest export; the tool bands it FRESH by event policy. Custody defect independent of age.
- Coin Metrics MVRV-Z is a fresh reconstruction; flash values can revise.

**Out of scope**

- No exchange orders placed, cancelled or changed.
- No standalone Flying Rocket report produced in this run (obligation recorded as owed).
- No ledger repair; no edits to the concurrently modified CLI source.

## 3. Score and confirmation gates

| Component | Score | Maximum | Interpretation |
| --- | --- | --- | --- |
| Capitulation | 2 | 3 | Mechanical component |
| Holder | 0 | 3 | Mechanical component |
| Momentum | 2 | 4 | Mechanical component |
| Sentiment | 4 | 5 | Mechanical component |
| Valuation | 4 | 5 | Mechanical component |

| Total | Value | Meaning |
| --- | --- | --- |
| Mechanical score | 12 | Legs plus penalties |
| Raw score | 12 | Mechanical plus discretion (0) |
| Adjusted score | **12/20** | Decision score |
| Rounding | half-up | Pinned convention |

**Penalties:** none

### Caps, ceilings, and line-state constraints

| Field | Cap / value | Reason |
| --- | --- | --- |
| Attainable ceiling | 20 | Re-derived this report: 5+4+5+3+3 unpinned for BTC. True LTH being provider-gated is missing data, not a structural pin. |
| Line states | — | Distinct dates Aug22/Sep7/Sep21/Nov19. Informational only; no line moved. |

### Confirmation gates — 3/9 active passed

| # | State | Measurement / relight path |
| --- | --- | --- |
| 1 | • NOT PASSED | DARK [V]: pinned alternative.me daily prints <=15 streak 6 (Nov14 13, Nov15 10, Nov16 10, Nov17 12, Nov18 11, Nov19 10). Relights on the Nov20 print if <=15. |
| 2 | • NOT PASSED | DARK [V]: weekly RSI 38.63 (completed week Nov9; 36.05 with live week). Relight <30. |
| 3 | ✅ PASSED | LIT [V]: reconstructed MVRV-Z 0.305 <1. |
| 4 | ✅ PASSED | LIT [V]: November MTD spot-ETF net outflow ~$2.9B through Nov18 (KuCoin/Coin Insider citing Farside; Bitcoin.com $2.58B), plus a net-negative late-October tail (Oct19-23 week -$442.6M). Against AUM $77.7B now (or ~$95B at month start) the trailing month is >=2.7% on the most conservative pairing. >=2% bar met. |
| 5 | • NOT PASSED | DARK [T]: no Hash Ribbon buy. Coinbase Institutional (Nov13) projects a NEW capitulation signal ~10 days out; a capitulation is the opposite of the buy event. Relight on 30d hashrate MA recrossing above 60d after capitulation. |
| 6 | • NOT PASSED | DARK [T]: spot -8.55% vs 200-week SMA 67973.67; band [62535.78, 73411.56]. Relights on a +0.6% move. Proximity, not support. |
| 7 | ✅ PASSED | LIT [V]: Nov14 24h market-wide (CoinGlass all-exchange) liquidations ~$1.93B, longs ~$1.8B, reported as the largest day since February (Coinotag); Bitfinex Alpha corroborates ~$2.01B across Nov14-15. The largest day in ~9 months is the #1 observation of the trailing-90-day distribution, so top decile. Market-wide scope stated; the print is 5 sessions old (inside the window since the prior report). Retires the liquidation stale-input debt carried since Aug22. |
| 8 | • NOT PASSED | DARK [V]: true LTH 30d supply provider-gated (CoinMetrics Community excludes it; Glassnode series paywalled). Glassnode Week 47 says sellers were <6m holders and 1-3y holders stayed quiet. That is absence of distribution, not accumulation. Relight with sourced rising LTH supply. |
| 9 | • NOT PASSED | DARK [T]: October FOMC minutes (Nov18) say almost all participants see further hikes; CME FedWatch ~100% for a December 9 hike; 10y 5.06%, 30y ~5.46%; SPX -5.5% in 5 sessions. Relight on an actual dovish repricing, not on event passage. |

### Unlock thresholds

| Phase | Score / gate threshold |
| --- | --- |
| P1A | 3 |
| P1B | 5 |
| P2 | 6 |
| P3 | 7 |




## 4. Probability matrix and expected value

| Scenario | Probability | Low | High | Midpoint | Rationale |
| --- | --- | --- | --- | --- | --- |
| Rally | 24% | $70,000 | $76,000 | $73,000 | Relief back to the falling 200dma (72.6K) and the Nov9-12 breakdown shelf. Needs flows to stop bleeding; the Nov25 PCE is the nearest catalyst. |
| Range | 35% | $58,000 | $66,000 | $62,000 | Terminal chop around the 200-week band after the cascade. A terminal band, not a claim that the low is in. |
| Retest | 25% | $53,000 | $58,000 | $55,500 | Break of $60K toward realized price (~52.9K) and Glassnode's ~$53K risk level; ETF exits continue into the Dec9 hike. |
| Bear | 16% | $45,000 | $52,000 | $48,500 | Equity drawdown deepens, the hike comes at 50bp, or the Binance aftermath reopens. Price falls below realized price. |

| EV field | Value |
| --- | --- |
| Arithmetic status | ✅ CHECKED |
| Probability sum | 1 |
| Stated EV | $60,855.0 |
| EV versus spot | -2.1041% |

> 3-30 day terminal scenarios. Baseline row 11-14 = 30/35/22/13. The §5 trend residual is ACTIVE (below a falling 200dma, lower lows, a seventh straight weekly decline in progress): 6pp moved from Rally to Retest(+3) and Bear(+3), giving 24/35/25/16. No other D4 deviation. Rally 24% <=50%. EV = 0.24*73000 + 0.35*62000 + 0.25*55500 + 0.16*48500 = 17520 + 21700 + 13875 + 7760 = 60855; -2.10% vs spot 62163. Sign attribution: Rally +4.184%, Range -0.092%, Retest -2.680%, Bear -3.517%; sum -2.105%. Both probability weight (41% downside vs 24% upside) and band distance carry the sign. Range midpoint is below spot, so not geometry-driven. Realized trailing two weeks: Nov5 close 75942 to 62196 = -18.1%; the negative EV agrees with realized momentum. EV calibration: prior EV -8.51% at 83782 (Sep21); realized -25.80% since, prior sign RIGHT. Hand-counted continuation of the Sep21 audit (not a fresh feed recount): negative streak 20 distinct dates, 9/19 completed intervals right (47.4%). Majority still contradicted, so this is a systematic bias, not a forecast. Option (b): EV demoted to corroborative-only. It neither authorizes nor blocks the Phase 1A ladder and cannot lift the collar. Terminal vs extreme: modal Range is the terminal expectation; the expected path extreme sits in the Retest/Bear direction (41% combined, matching the downtrend shift). Nothing here claims the low is in.

## 5. Deployment strategy

**Deployed:** 0% · **dry powder:** 100% · **throttle released:** no

| Phase | Size | State | Deployed | Entry | Stop | Prior stop | Time stop | Prior time stop | Channel | Channel regime | Canonical tag | Decision rationale |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 1A | 10% | ○ DRY | no | — | — | — | — | — | — | — | FK-P1A-BTC-20261119-1511 | MECHANICAL UNLOCK: adjusted 12 >=8; gates 3/9 (3,4,7) >=3; [V] 3 >=2. Resting ladder ONLY inside the prior named zone 58000-61000 (entry-zone ratchet: spot 62163 is above the zone top; no market order, no upward re-anchor). Suggested ladder: 1/3 at 60500, 1/3 at 59500, 1/3 at 58500. Not filled; the tranche stays dry if price never trades into the zone. Mechanical channel, so no D5 stop; compound plus catastrophic stops apply at fill. Time stop at fill: reassess at the first weekly close on or after fill+26 weeks; exit if mechanical <8 and price is below blended cost. |
| 1B | 15% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P1B-BTC-20261119-1511 | LOCKED: score passes (adjusted 12 >=11) but gates are 2 short (3/5) with [V] 3 >=3 met; breadth binds. Also requires a Phase 1A fill. D2 needs exactly one gate short, so unavailable. Prior named zone 54000-58000 unchanged. |
| 2 | 30% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P2-BTC-20261119-1511 | LOCKED: 3 score points short (12 vs 15) and 3 gates short (3 vs 6); both bind. No zone change; the lowest named floor 54000 governs coherence. |
| 3 | 45% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P3-BTC-20261119-1511 | LOCKED: mechanical 5 short (12 vs 17) and 4 gates short (3 vs 7); both bind. LTH-collapse precondition unverified. |

## 6. Position, custody, and execution controls

| Position field | Value |
| --- | --- |
| Status | ⚠️ DATA_LIMITED |
| Asset | BTC |
| Quantity | — |
| Dry powder | $7,792.6440 |
| Basis reliable | no |
| Average cost | — |
| Total cost basis | — |
| Custody | • UNEXPLAINED |
| Attribution | ❔ UNKNOWN |
| Active tags | None |

### Custody reconciliation

| Field | Value |
| --- | --- |
| Reason | Live balance and fill replay disagree; neither withdrawals nor a migration seed explains the gap. |
| Status | • UNEXPLAINED |

### Cost basis

| Field | Value |
| --- | --- |
| Avg cost | — |
| Reason | Unbacked disposals make basis non-derivable; no average cost, basis, unrealized PnL or ROI is quoted. |
| Reliable | No |
| Total cost | — |

### Phase attribution

| Field | Value |
| --- | --- |
| Active tags | None |
| Note | No confirmed BTC quantity can be mapped to an FK phase. |
| Status | ❔ UNKNOWN |

### Position P&L

| Field | Value |
| --- | --- |
| Realized | — |
| Reason | Custody and basis defects prohibit a PnL claim. |
| Status | ⚠️ DATA_LIMITED |
| Unrealized | — |

> **Position reconciliation:** Position Reconciliation: unchanged from Sep21. The newest export is still position-snapshot-2026-08-15 (generated Aug15, holdings_as_of Jul5); the tool bands it FRESH under its EVENT_DRIVEN policy. BTC custody remains UNEXPLAINED (live 0.00000184 vs replay 0.0000082; no recorded transfers), with 12 unbacked disposals (0.01133 BTC oversold), so basis.reliable=false. No quantity in either direction, not flat; no average cost, basis, unrealized PnL/ROI; realized $80.77 is partial. Shared-account drawable stables $7,792.64 ($10,741.58 incl. $2,948.93 locked) as of Aug15. That predates the Oct29 Binance breach and its withdrawal halt. Re-export before sizing any 1A fill. Planning 0% deployed / 100% dry is not an account statement.

### Open futures

- None recorded.

### Position controls

| Control status | Required | Primary action |
| --- | --- | --- |
| ⚠️ DATA_LIMITED | yes | **NO_POSITION_CLAIM** — No confirmed open BTC long: custody UNEXPLAINED forbids a position claim, so no protective level or trim ladder is selected for a holding. No level is absolutely best; this is the best available control under current evidence. For the NEW 1A ladder, controls are set at fill: catastrophic 50000 (below the deepest named floor 54000), compound 2 weekly closes <55000 AND mechanical <12, time stop fill+26 weeks. Recommendations are not executions; no order was changed. |

### Framework risk controls

### Carry

| Field | Value |
| --- | --- |
| Dry-powder yield | 4.15% |
| Note | Nov19 Yahoo 13-week T-bill discount yield; opportunity benchmark, not stablecoin APY. |
| Status | ✅ AVAILABLE |
| Veto | No |

### Concentration

| Field | Value |
| --- | --- |
| Note | Planned 10% (Phase 1A) on fill; current BTC weight cannot be computed from a refused quantity claim. Venue concentration: dry powder sits on Binance, which was breached Oct29 (~$6.3B, ~95% covered, withdrawals largely restored by Nov14). |
| Planned pct | 10% |
| Status | ⚠️ DATA_LIMITED |

### Ratchet

| Field | Value |
| --- | --- |
| Note | No stop parameter changed. Catastrophic 50000 and compound 55000/<12 carried exactly; D6 migration ledger empty. |
| Parameters changed | No |
| Status | — NOT_APPLICABLE |

### Stops

| Field | Value |
| --- | --- |
| Catastrophic | 50000 |
| Coherence | Yes |
| Compound | 55000 AND mechanical<12 |
| Deepest zone floor | 54000 |
| Note | Catastrophic 50000 strictly below deepest active buy-zone floor 54000 (1B zone 54-58K): PASS. Compound fires only on >=2 consecutive weekly closes below 55000 AND mechanical <12. Today the mechanical score is 12, so the score key is not satisfied. Spot is 13.0% above 55000 (a 7,163 gap, 2.8x the 5-day ADR of 2,528) and 24.3% above 50000. No migration, no removal. Planning levels until a 1A fill. |
| Status | 🔒 LOCKED |

### Time stops

| Field | Value |
| --- | --- |
| Note | No fill yet. A 1A fill carries max-hold fill+26 weeks, reassessed at that weekly close (Sunday 00:00 UTC boundary; crypto trades daily, no venue holiday). |
| Status | — NOT_APPLICABLE |

## 7. Analyst rationale

**Summary:** BTC adjusted 12/20 (mechanical 12, D1=0); gates 3/9, [V] 3. Phase 1A AUTHORIZED as a resting 58-61K ladder; 1B/2/3 locked.

**Bull case:** Extreme fear (F&G 10), MVRV-Z 0.31, ETF capitulation >3% AUM, largest liquidation flush since Feb, realized-loss capitulation, leverage flushed.

**Bear case:** Falling 200dma and 7 weekly declines; Fed hiking into Dec with 10y at 5.06%; equity drawdown with corr 0.64; stablecoins contracting; crowded retail longs; Binance breach aftermath. Scorecard 7:9.

**Rationale:** ### BTC Analyst Read
> Bitcoin has fallen 25.8% since the Sep-21 report and 50.7% from its October-2025 ATH. Three things hit at once. A domestic rate shock: the October FOMC minutes show almost all participants expecting more hikes, December is fully priced, and the 10y sits at 5.06%. An AI-led equity drawdown: the S&P is down 5.5% in five sessions and VIX is 27. A venue shock: Binance lost about $6.3B on Oct 29. That is the setup the framework was built for. Fear is at 10, valuation (MVRV-Z 0.31) is near realized price, ETF holders are exiting at a >3%-of-AUM monthly pace, and the largest liquidation day since February printed on Nov 14. My read is that the forced-selling phase is largely spent: Binance OI is 35% below its September high, and Glassnode places the loss-selling in the under-6-month cohort. What is not spent is the macro hurdle. With 30-day correlation to the S&P at 0.64, BTC trades as equity beta until the December hike is behind it. That argues for buying in tranches, low and slow, not for calling a bottom.
> 
> ### BTC What the rubric cannot see
> - **Crowded retail longs, bearish:** the Binance account long/short ratio is 3.60, at the top of its 30-day history and still rising. Dip buyers are not flushed even though leverage (OI) is.
> - **Stablecoin contraction, bearish:** aggregate supply is -4.4% over 30 days (DefiLlama). Dry powder is leaving the system, not waiting on the sidelines.
> - **Venue risk, bearish-neutral:** Binance withdrawal normalization is still incomplete. The owner's dry powder sits there.
> - **Realized-loss capitulation, bullish:** Glassnode puts realized losses at levels seen near past lows, with supply in profit at its lowest since August. Older cohorts are not selling.
> - **Options hedging bid, bullish (contrarian):** the Deribit 90/110 skew is +9.9 with IV at 45.6. Fear is priced in options too.
> 
> ### BTC D1 term
> **D1 = 0.** I considered -0.5 to -1.0 on the crowded-long ratio plus stablecoin contraction (two sourced factors the legs cannot see). I declined because the realized-loss capitulation and put-skew factors offset them. The Phase 1A decision does not depend on this term: adjusted 10-11 would still clear >=8. Falsifier for the zero: if the L/S ratio stays above 3.5 while spot breaks $58K, the next report should take a negative term.
> 
> ### BTC Discretionary actions
> No D2 conviction path (1A unlocks mechanically; 1B is 2 gates short, not 1). No D4 deviation beyond the mandatory trend residual. Considered and declined: re-anchoring the 1A zone upward to buy near spot. Declined because the entry-zone ratchet requires five closes above a new shelf, and none exists.
> 
> ### BTC Score and binding constraints
> Legs 4/2/4/2/0 = 12; mechanical 12, D1 0, adjusted 12. Gates 3/9 (3, 4, 7), all [V]. Binding axis: 1A has none (unlocked; the zone binds, spot is 1.9% above the zone top). 1B: gates bind (2 short), plus it needs a 1A fill. P2: score 3 short, gates 3 short. P3: mechanical 5 short, gates 4 short. Gate 1 can relight tomorrow and gate 6 is 0.6% away. Neither changes posture on its own.
> 
> ### BTC Probability and EV
> 24/35/25/16 (Rally/Range/Retest/Bear). EV 60,855 (-2.10% vs spot). Contributions: Rally +4.18%, Range -0.09%, Retest -2.68%, Bear -3.52%. Calibration: the prior negative sign was right this time (-25.8%), but the 20-date negative streak is right only 9/19 times. EV stays demoted to corroborative-only and carries no stance.
> 
> ### BTC Position, risk and symmetric exits
> No confirmed BTC position (custody UNEXPLAINED), so no §7 trigger can act on a holding. Narrative-break check: the Binance breach is an exchange failure, not a BTC protocol, regulatory or consensus failure, so it does not trigger. Stops for the 1A ladder: catastrophic 50,000 (PASS, below the 54,000 floor); compound 2 weekly closes <55,000 AND mechanical <12. The score key reads 12 today, so the compound stop is two-key again. Time stop: fill+26 weeks.
> 
> ### BTC Discretion Ledger
> | Date | Channel | Call | Size | Stop | Falsifier | Status | P&L |
> |---|---|---|---|---|---|---|---|
> | 2026-11-19 | D1 | 0 (negative considered, declined) | — | — | L/S >3.5 while spot <58K | live | — |
> 
> No open discretionary entries carried from prior reports.
> 
> ### BTC Critical watchlist
> Nov20 F&G print (gate 1); spot 62,536 (gate 6); Nov25 08:30 ET PCE + GDP (tier-1, inside 5 sessions); Nov26 NYSE closed, Nov27 half-day; Binance full network reopening ~Nov21; Dec4 payrolls; Dec8-9 FOMC; Dec10 CPI.
> 
> ### BTC Strategic verdict and actions
> Adjusted 12/20, EV -2.10% (demoted), F&G 10 Extreme Fear. Stance: **ACCUMULATE: Phase 1A authorized, resting only.** The collar is ON: this report does not say the bottom is in. It says the framework's first tranche is now earned, and that it is earned only at prices below today's.
> 
> 1. Place, or keep ready, a 10%-of-book Phase 1A ladder at 60,500 / 59,500 / 58,500 (thirds), tag `FK-P1A-BTC-20261119-1511`. No order at spot.
> 2. Before placing it, re-export the position snapshot (POST /link). The Aug-15 export predates the Binance breach; confirm the drawable stablecoin balance actually exists and is withdrawable.
> 3. Decide venue: given the Oct-29 breach, consider whether resting orders and dry powder should stay concentrated on Binance. Not an execution instruction.
> 4. At any fill, record catastrophic 50,000, compound 55,000/<12 and the 26-week time stop with the fill.
> 5. Produce the owed standalone Flying Rocket BTC report (trigger fired today).
> 6. Re-score after the Nov25 PCE. Hold 1B until gates reach 5/9.
> 
> > **The Pattern**
> > - IF spot trades into 58-61K before Nov25 → THEN 1A fills in thirds; 1B still needs 5 gates, and the catastrophic 50K floor governs the book. Falsifier: mechanical <8 before the fill.
> > - IF core PCE runs hot on Nov25 and December pricing tilts to 50bp → THEN the Retest band (53-58K) becomes the likely path extreme. The 1A ladder fills fully and the 1B zone comes into play; no stop moves.
> > - IF spot reclaims 66K with ETF flows turning green for 5 sessions → THEN the 1A ladder probably does not fill. The framework accepts missing it rather than chasing above the zone.
> 
> ### BTC Cross-validation
> FK 12 vs FR 1 (Channel B, 3/9): consistent ✅. Standalone FR obligation fired today, 1 report outstanding.
> 
> ### BTC Bull vs Bear Scorecard
> Bull (7): F&G 10; MVRV-Z 0.31; ETF outflows >3% AUM (capitulation); largest liquidation day since Feb; realized-loss capitulation (Glassnode); Binance OI -35% from high; Deribit put-skew fear. Bear (9): below a falling 200dma with a 7th weekly decline; Dec hike fully priced, minutes hawkish; 10y 5.06% / 30y ~5.46%; S&P -5.5% in 5d, VIX 27; corr 0.64 to equities; stablecoin supply -4.4%; L/S ratio 3.6 crowded; exchange reserves +1.15% 30d; Binance breach aftermath. Net bearish by 2 (tape and macro) against a bullish value/fear board. That is the normal shape of an early accumulation zone, which is why the tranche is the smallest one.

**Primary action:** **ADD_ONLY_IF_UNLOCKED** — Mechanical 1A unlock on score and gates. The fill is restricted to a resting ladder in the named 58-61K zone, below spot. EV is demoted and is not the basis.

### Decision-support arguments

| Argument | Reading |
| --- | --- |
| Companion computation | Computed same-snapshot. Regime: 36.48% below 1y high (97,860.6 on Jan12), close below a 200dma falling over 20 sessions, so Channel B (Bear Continuation) is live. §4B legs: Rally Extension 0 (bounce 3.2% to session high 63985 vs 40-session low 62017); Local Momentum 0 (daily RSI 20.8; weekly 38.6 <50 qualifier holds); Resistance Confluence 0/4 (-14.4% from 200dma, far below 50dma, no breakdown-level test); Bear Structure 1/3 (lower high yes; 50dma above 200dma; weekly closes above 200dma within 8 weeks); Relative Sentiment 0/3. Mechanical 1, D1 0. Channel B gates 3/9: G4 weekly RSI<50, G7 last weekly close below 200dma, G8 funding not sustained-negative; G1/G2/G3/G5/G6/G9 dark. No short phase is near unlock. |
| Ev calibration | Prior EV -8.51% (Sep21, spot 83782); realized -25.80%: prior sign right. Negative streak 20 distinct dates, 9/19 right (47.4%), hand-counted continuation of the Sep21 audit. Majority contradicted, so systematic bias; EV demoted (option b), corroborative-only, cannot lift the collar or carry the stance. |
| Flow panel | Binance aggregate, single venue, completed 4h bars through 2026-11-19T20:00Z. Spot CVD 24h -$51.0M, 3d +$186.5M, window -$219.4M; futures CVD 24h -$158.4M, 3d -$546.5M, window -$2.91B; OI window -15.9%; OI-weighted funding positive. Interpretation candidate: LONG_DELEVERAGING. One provider family; disclosed context, never a leg or gate. |
| Standalone fr obligation | [object Object] |
| Tier1 calendar | Next five US trading sessions: Nov20 (Fri), Nov23, Nov24, Nov25, Nov27 (half-day; NYSE closed Thu Nov26 Thanksgiving). Tier-1 inside: PCE/Personal Income & Outlays (October) Wed Nov25 08:30 ET, confirmed against BEA's schedule (BEA 26-41), same morning as GDP Q3 second estimate; jobless claims reportedly moved to Wed Nov25 (single source). No NFP, CPI, FOMC decision or minutes in the window. Next: Nov payrolls Fri Dec4; FOMC Dec8-9; Nov CPI Dec10 (restores YoY after the 2025 shutdown gap). |

## 8. Companion framework and cross-validation

| Check | Status | Score / relationship | Reading |
| --- | --- | --- | --- |
| Companion framework | ✅ AVAILABLE | flying_rocket · 1/20 · 3 gates | Computed same-snapshot. Regime: 36.48% below 1y high (97,860.6 on Jan12), close below a 200dma falling over 20 sessions, so Channel B (Bear Continuation) is live. §4B legs: Rally Extension 0 (bounce 3.2% to session high 63985 vs 40-session low 62017); Local Momentum 0 (daily RSI 20.8; weekly 38.6 <50 qualifier holds); Resistance Confluence 0/4 (-14.4% from 200dma, far below 50dma, no breakdown-level test); Bear Structure 1/3 (lower high yes; 50dma above 200dma; weekly closes above 200dma within 8 weeks); Relative Sentiment 0/3. Mechanical 1, D1 0. Channel B gates 3/9: G4 weekly RSI<50, G7 last weekly close below 200dma, G8 funding not sustained-negative; G1/G2/G3/G5/G6/G9 dark. No short phase is near unlock. |
| Cross-validation | ✅ CONSISTENT | inverse | FK 12 vs FR 1: inverse, no both>=12. Channel B is live, so the FR phase-of-cycle cap does not make both>=12 unreachable: plain consistent label. Standalone FR obligation newly FIRED on Nov19 by (i) the FK Phase 1A unlock crossing and (iii) Nov18 short-side liquidations ~$108M (CoinGlass: $377.08M total, 71.3% longs). Owed, reports_outstanding 1. Flagged C5 contradiction on trigger (i) noted, not adjudicated. |

## 9. Watchlist, events, falsifiers, and changes

### Watchlist

| Item | Status | Trigger |
| --- | --- | --- |
| Next5 sessions / tier1 check | ✅ AVAILABLE | Next five US trading sessions: Nov20 (Fri), Nov23, Nov24, Nov25, Nov27 (half-day; NYSE closed Thu Nov26 Thanksgiving). Tier-1 inside: PCE/Personal Income & Outlays (October) Wed Nov25 08:30 ET, confirmed against BEA's schedule (BEA 26-41), same morning as GDP Q3 second estimate; jobless claims reportedly moved to Wed Nov25 (single source). No NFP, CPI, FOMC decision or minutes in the window. Next: Nov payrolls Fri Dec4; FOMC Dec8-9; Nov CPI Dec10 (restores YoY after the 2025 shutdown gap). |
| Gate 1 relight | ✅ AVAILABLE | Nov20 alternative.me print <=15 makes a 7-day streak: gates 4/9. Does not unlock 1B (needs 5). |
| Gate 6 relight | ✅ AVAILABLE | Spot >= 62536 (within 8% of the 67974 200-week SMA) relights gate 6. It flips off again below that. |
| Phase 1B path | ✅ AVAILABLE | 1B needs a 1A fill plus 5 gates with 3 [V]. Nearest: G1 (Nov20) + G6 (+0.6%) = 5/9. If both light, 1B unlocks at 54-58K. That price is below G6's band, so G6 would go dark by the time 1B can fill; the ladder must re-earn it. |
| PCE + GDP | ✅ AVAILABLE | Wed Nov25 08:30 ET. A hot core PCE reinforces 50bp-in-December risk (bearish BTC); a cool print eases it, but alone it does not relight gate 9. |
| Thanksgiving | ✅ AVAILABLE | NYSE closed Thu Nov26, half-day Fri Nov27: ETF flows pause; thin-liquidity weekend gap risk. |
| FOMC Dec8-9 / CPI Dec10 / payrolls Dec4 | ✅ AVAILABLE | Inside the 30-day horizon. Size of the December hike is the key macro variable. |
| Hash Ribbon | ✅ AVAILABLE | Coinbase projects a capitulation signal ~late Nov. A later buy crossover would relight gate 5. |
| Binance remaining networks | ✅ AVAILABLE | Binance targets all networks reopened by ~Nov21. Slippage past that, or a coverage downgrade, is a venue-risk escalation for resting orders and dry powder there. |
| Custody reconciliation | ⚠️ DATA_LIMITED | Re-export position-snapshot (POST /link) after the Binance breach before any 1A fill is sized in dollars. |

### Events

| Date / time | Event | Status | Impact |
| --- | --- | --- | --- |
| 2026-11-19 | Tier1 calendar | ✅ AVAILABLE | Next five US trading sessions: Nov20 (Fri), Nov23, Nov24, Nov25, Nov27 (half-day; NYSE closed Thu Nov26 Thanksgiving). Tier-1 inside: PCE/Personal Income & Outlays (October) Wed Nov25 08:30 ET, confirmed against BEA's schedule (BEA 26-41), same morning as GDP Q3 second estimate; jobless claims reportedly moved to Wed Nov25 (single source). No NFP, CPI, FOMC decision or minutes in the window. Next: Nov payrolls Fri Dec4; FOMC Dec8-9; Nov CPI Dec10 (restores YoY after the 2025 shutdown gap). |
| 2026-11-18 | FOMC minutes | ✅ AVAILABLE | October minutes: almost all participants see further hikes as likely appropriate; a couple floated >25bp for December. Policy rate 3.75-4.00% (Oct 27-28 hold, 10-2 with two hike dissents). CME FedWatch ~100% hike Dec9. Gate 9 dark. |
| 2026-11-16 | Binance security breach | ✅ AVAILABLE | ~$6.3B stolen Oct29 (FBI attributes to DPRK). Withdrawals paused, then phased reopening from Nov1; 87 networks reopened in the week to Nov14, remainder targeted by ~Nov21. Binance says it covers ~95%; $3.64B net outflows after reopening. An exchange breach, not a Bitcoin protocol failure: §7 narrative-break exit NOT triggered for BTC. Venue risk for the owner's Binance-held dry powder. |
| 2026-11-18 | ETF latest completed US session | ✅ AVAILABLE | Nov18 -$306.4M (all 12 funds red or flat; IBIT -$148.7M per Farside); Nov17 -$239.9M. November MTD ~-$2.9B (alt. $2.58B); AUM ~$77.7B, three-month low. Nov19 not yet published at report time. |
| 2026-11-18 | Liquidation cascade | ✅ AVAILABLE | Nov13 ~$1.23-1.47B; Nov14 ~$1.93B (longs $1.8B, largest since February); Nov18 $377M (longs 71.3%). Binance OI 35% below its 90d high: leverage partly flushed. Binance account L/S ratio still at the top of its 30d history. |

### Falsifiers

| Claim | Condition | Status |
| --- | --- | --- |
| Phase 1A stays authorized | Retired if, before a fill, the mechanical score drops below 8 or gates fall below 3 / [V] below 2 (e.g. the Nov14 flush ages out without a replacement and ETF outflows reverse). Re-checked every report. | ✅ AVAILABLE |
| Cascade is mostly a flush, not the start of a deeper leg | By Nov27: a daily close below 58000 with futures CVD still negative on 24h and 3d, AND a hot Nov25 core PCE, falsifies the flush read. The 1A ladder would then be fully filled at 58-61K, with the 1B zone and the catastrophic 50K floor taking over. | ✅ AVAILABLE |

### Change log

| Field | Previous | Current | Reason |
| --- | --- | --- | --- |
| Spot | 83782 | 62163 | Synchronized 3-venue median; -25.80% since Sep21. |
| Score.adjusted | 4 | 12 | Sentiment 0->4 (3d F&G 11), momentum 0->2 (wkly RSI 38.6), valuation 3->4 (Z 0.305), capitulation 1->2 (ETF outflow + liquidation flush), holder 0. |
| Gates.passed | 3 | 3; 4; 7 | Gate 4 (ETF outflows >=2% AUM) and gate 7 (largest liquidation day since Feb) lit. |
| Phase 1A | LOCKED | AUTHORIZED (resting 58-61K) | First mechanical unlock in this series since the campaign went flat. |
| Companion fr | 4 (no channel, DATA_LIMITED) | 1 (Channel B, 3/9) | 200dma rolled over; bear-continuation regime now live. |
| Correlation | 0.298 | 0.638 | BTC trading as equity beta in the AI/rates risk-off. |

## 10. Substitutions, source register, and provenance

### Asset substitutions

| Field | Original | Substitute | Reason |
| --- | --- | --- | --- |

### Sources

| ID | Name | Kind | As of | Retrieved | Note / link |
| --- | --- | --- | --- | --- | --- |
| bea | BEA release schedule | live evidence | 2026-11-19 | 2026-11-19T20:16:00Z | PCE Nov25 08:30<br>[Open source](https://www.bea.gov/index.php/news/schedule/full) |
| binance_hack | CNBC / TechCrunch / technology.org on Binance breach | live evidence | 2026-11-16 | 2026-11-19T20:20:00Z | —<br>[Open source](https://www.cnbc.com/2026/10/31/binance-hack-asset-coverage-withdrawals.html) |
| coinmetrics | Coin Metrics Community API | live evidence | 2026-11-18 | 2026-11-19T20:05:33.130Z | —<br>[Open source](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics) |
| cpi | BLS CPI release | live evidence | 2026-11-10 | 2026-11-19T20:16:00Z | —<br>[Open source](https://www.bls.gov/news.release/cpi.htm) |
| farside | Coin Insider citing Farside Investors | live evidence | 2026-11-18 | 2026-11-19T20:15:00Z | Farside direct is bot-blocked<br>[Open source](https://www.coininsider.org/news/bitcoin-etf-outflows-november-near-three-billion/) |
| fed | ABA Banking Journal: FOMC minutes | live evidence | 2026-11-18 | 2026-11-19T20:16:00Z | —<br>[Open source](https://bankingjournal.aba.com/2026/11/fomc-minutes-show-close-call-over-possible-rate-hike/) |
| glassnode | Glassnode BTC Market Pulse Week 47 | live evidence | 2026-11-17 | 2026-11-19T20:18:00Z | qualitative cohort read<br>[Open source](https://research.glassnode.com/btc-market-pulse-week-47-2026/) |
| hashribbon | Coinbase Institutional weekly 2026-11-13 | live evidence | 2026-11-13 | 2026-11-19T20:18:00Z | projection<br>[Open source](https://www.coinbase.com/institutional/research-insights/research/weekly-market-commentary/weekly-2026-11-13) |
| ledger | Newest valid ledger export | position ledger | 2026-08-15T09:30:02Z | 2026-11-19T20:02:00Z | Event-driven validity; holdings_as_of2026-07-05T22:35:37.907881Z. UNEXPLAINED custody.<br>[Open source](exports/position-snapshot-2026-08-15_09-30-02-628Z.json) |
| liquidations | Coinotag (CoinGlass data) + Bitfinex Alpha | live evidence | 2026-11-14 | 2026-11-19T20:18:00Z | corroborated magnitude; rank single-sourced<br>[Open source](https://en.coinotag.com/bitcoin-long-liquidations-1-8b-largest-since-february) |
| news | CoinDesk live updates Nov19 | live evidence | 2026-11-19 | 2026-11-19T20:15:00Z | —<br>[Open source](https://www.coindesk.com/markets/2026/11/19/live-updates-bitcoin-nears-usd64-000-as-anthropic-s-record-ipo-lifts-tech) |
| prior | reports/btc_fallen_knives_20260921_0541.json | prior report | 2026-09-21T09:41:00Z | 2026-11-19T20:11:00Z | —<br>[Open source](reports/btc_fallen_knives_20260921_0541.json) |
| sentiment | alternative.me Fear & Greed API | live evidence | 2026-11-19 | 2026-11-19T20:05:33.130Z | pinned provider<br>[Open source](https://api.alternative.me/fng/?limit=30) |
| snapshot | ./bin/analytics snapshot --macro btc (run 20261119-2005-0dab82f0) | toolchain | 2026-11-19T20:05:33.130Z | 2026-11-19T20:05:33.130Z | Yahoo, Binance, Coinbase, CoinGecko, alternative.me, Coin Metrics, Deribit, DefiLlama, Binance Data Vision<br>[Open source](data/runs/20261119-2005-0dab82f0/snapshot.json) |
| sosovalue | KuCoin News citing SoSoValue | live evidence | 2026-11-18 | 2026-11-19T20:15:00Z | —<br>[Open source](https://www.kucoin.com/news/flash/bitcoin-etfs-lose-306-5m-on-nov-18-november-outflows-near-2-9b) |
| yahoo | Yahoo chart API BTC-USD and ^GSPC 6mo daily | live quote | 2026-11-19 | 2026-11-19T20:09:00Z | correlation input<br>[Open source](https://query1.finance.yahoo.com/v8/finance/chart/BTC-USD?range=6mo&interval=1d) |

### Report timestamps

| Timestamp | Value |
| --- | --- |
| Data as of | 2026-11-19T20:05:33.130Z |
| Generated at | 2026-11-19T20:11:00Z |
| Report at | 2026-11-19T20:11:00Z |
| Timezone | America/New_York |

### Run provenance

| Field | Value |
| --- | --- |
| Report ID | btc_fallen_knives_20261119_1511 |
| Report filename | btc_fallen_knives_20261119_1511.json |
| Run ID | 20261119-2005-0dab82f0 |
| Snapshot ID | sha256:0dab82f0028302e304ee078c8cdce42417ef7417ffe0c44a78e2e5d8d4d35b6b |
| Prior report | btc_fallen_knives_20260921_0541 |
| Prior report hash | 9159e14ec71b527f907e870a5765f9ea82aa89b84c0781520d1c3e6a05457261 |

#### Tool hashes

| Tool | Hash |
| --- | --- |
| compute | sha256:a79ebb055145873293e1dc430bafe940879de8f12f271bac03c8fa1a5187be4c |
| launcher | sha256:d76783ffa0bf1ced47afce55473cdb9650d00f231c6f854d0e566817b15d3228 |
| reporting_emitter | sha256:80823b10833d57f18a5b48f8c67850aa23645360379a706470763f95b31e1791 |
| snapshot | sha256:5bde591355329fe8babb914c54226e2644e76e19f3964d49d39473b7119114e8 |

## 11. Phase registry and canonical tags

| Phase | Decision | Canonical tag | Instrument class |
| --- | --- | --- | --- |
| 1A | ✅ AUTHORIZED | FK-P1A-BTC-20261119-1511 | crypto |
| 1B | 🔒 LOCKED | FK-P1B-BTC-20261119-1511 | crypto |
| 2 | 🔒 LOCKED | FK-P2-BTC-20261119-1511 | crypto |
| 3 | 🔒 LOCKED | FK-P3-BTC-20261119-1511 | crypto |

**Registry:** report-phase-registry/2 · ✅ REGISTERED · instrument class crypto
**Active tags:** None
**Reserved tags:** FK-P1A-BTC-20261119-1511, FK-P1B-BTC-20261119-1511, FK-P2-BTC-20261119-1511, FK-P3-BTC-20261119-1511

## 12. Canonical machine payload

The following block is preserved exactly for deterministic linting and machine consumers; the sections above are the human reading view.

```json machine
{"change_log":[{"current":"62163","field":"spot","previous":"83782","reason":"Synchronized 3-venue median; -25.80% since Sep21."},{"current":12,"field":"score.adjusted","previous":4,"reason":"Sentiment 0->4 (3d F&G 11), momentum 0->2 (wkly RSI 38.6), valuation 3->4 (Z 0.305), capitulation 1->2 (ETF outflow + liquidation flush), holder 0."},{"current":[3,4,7],"field":"gates.passed","previous":[3],"reason":"Gate 4 (ETF outflows >=2% AUM) and gate 7 (largest liquidation day since Feb) lit."},{"current":"AUTHORIZED (resting 58-61K)","field":"phase_1A","previous":"LOCKED","reason":"First mechanical unlock in this series since the campaign went flat."},{"current":"1 (Channel B, 3/9)","field":"companion_fr","previous":"4 (no channel, DATA_LIMITED)","reason":"200dma rolled over; bear-continuation regime now live."},{"current":"0.638","field":"correlation","previous":"0.298","reason":"BTC trading as equity beta in the AI/rates risk-off."}],"companion_framework":{"framework":"flying_rocket","gates":3,"rationale":"Computed same-snapshot. Regime: 36.48% below 1y high (97,860.6 on Jan12), close below a 200dma falling over 20 sessions, so Channel B (Bear Continuation) is live. §4B legs: Rally Extension 0 (bounce 3.2% to session high 63985 vs 40-session low 62017); Local Momentum 0 (daily RSI 20.8; weekly 38.6 <50 qualifier holds); Resistance Confluence 0/4 (-14.4% from 200dma, far below 50dma, no breakdown-level test); Bear Structure 1/3 (lower high yes; 50dma above 200dma; weekly closes above 200dma within 8 weeks); Relative Sentiment 0/3. Mechanical 1, D1 0. Channel B gates 3/9: G4 weekly RSI<50, G7 last weekly close below 200dma, G8 funding not sustained-negative; G1/G2/G3/G5/G6/G9 dark. No short phase is near unlock.","score":1,"status":"AVAILABLE"},"cross_validation":{"rationale":"FK 12 vs FR 1: inverse, no both>=12. Channel B is live, so the FR phase-of-cycle cap does not make both>=12 unreachable: plain consistent label. Standalone FR obligation newly FIRED on Nov19 by (i) the FK Phase 1A unlock crossing and (iii) Nov18 short-side liquidations ~$108M (CoinGlass: $377.08M total, 71.3% longs). Owed, reports_outstanding 1. Flagged C5 contradiction on trigger (i) noted, not adjudicated.","relationship":"inverse","status":"CONSISTENT"},"data_gaps":[{"field":"custody","impact":"No position quantity, PnL or live stop selection; export predates the Binance breach.","source_ids":["ledger"],"status":"DATA_LIMITED"},{"field":"true_LTH30d","impact":"Holder (a) held 0 and gate 8 dark. Debt >=3 reports: cannot be obtained because CoinMetrics Community excludes true LTH and Glassnode's series is paywalled; no proxy substituted.","source_ids":["coinmetrics","glassnode"],"status":"NOT_COVERED"},{"field":"liquidation_distribution","impact":"Rank sourced via 'largest since February' (Coinotag) plus Bitfinex magnitude. No full 90d series downloaded; the rank claim is secondary-sourced.","source_ids":["liquidations"],"status":"AVAILABLE"},{"field":"ETF_trailing_month_exact","impact":"Oct20-31 daily rows not retrieved; MTD alone is >=2.7% of AUM, and the October tail was net negative, so the gate verdict does not depend on it.","source_ids":["farside","sosovalue"],"status":"DATA_LIMITED"},{"field":"macro_FRED","impact":"FRED timed out (real yield, HY OAS, NFCI, net liquidity unavailable); Yahoo yields used.","source_ids":["snapshot"],"status":"DATA_LIMITED"},{"field":"ATH","impact":"CoinGecko 429; ATH carried (non-decreasing quantity).","source_ids":["prior"],"status":"DATA_LIMITED"}],"deployment":{"deployed_pct":"0","dry_pct":"100","throttle_released":false,"tranches":[{"channel":null,"deployed":false,"entry_price":null,"pct":"10","phase":"1A","prior_stop":null,"prior_time_stop":null,"rationale":"MECHANICAL UNLOCK: adjusted 12 >=8; gates 3/9 (3,4,7) >=3; [V] 3 >=2. Resting ladder ONLY inside the prior named zone 58000-61000 (entry-zone ratchet: spot 62163 is above the zone top; no market order, no upward re-anchor). Suggested ladder: 1/3 at 60500, 1/3 at 59500, 1/3 at 58500. Not filled; the tranche stays dry if price never trades into the zone. Mechanical channel, so no D5 stop; compound plus catastrophic stops apply at fill. Time stop at fill: reassess at the first weekly close on or after fill+26 weeks; exit if mechanical <8 and price is below blended cost.","state":"DRY","stop":null,"tag":"FK-P1A-BTC-20261119-1511","time_stop":null},{"channel":null,"deployed":false,"entry_price":null,"pct":"15","phase":"1B","prior_stop":null,"prior_time_stop":null,"rationale":"LOCKED: score passes (adjusted 12 >=11) but gates are 2 short (3/5) with [V] 3 >=3 met; breadth binds. Also requires a Phase 1A fill. D2 needs exactly one gate short, so unavailable. Prior named zone 54000-58000 unchanged.","state":"LOCKED","stop":null,"tag":"FK-P1B-BTC-20261119-1511","time_stop":null},{"channel":null,"deployed":false,"entry_price":null,"pct":"30","phase":"2","prior_stop":null,"prior_time_stop":null,"rationale":"LOCKED: 3 score points short (12 vs 15) and 3 gates short (3 vs 6); both bind. No zone change; the lowest named floor 54000 governs coherence.","state":"LOCKED","stop":null,"tag":"FK-P2-BTC-20261119-1511","time_stop":null},{"channel":null,"deployed":false,"entry_price":null,"pct":"45","phase":"3","prior_stop":null,"prior_time_stop":null,"rationale":"LOCKED: mechanical 5 short (12 vs 17) and 4 gates short (3 vs 7); both bind. LTH-collapse precondition unverified.","state":"LOCKED","stop":null,"tag":"FK-P3-BTC-20261119-1511","time_stop":null}]},"ev":{"arithmetic_status":"CHECKED","note":"3-30 day terminal scenarios. Baseline row 11-14 = 30/35/22/13. The §5 trend residual is ACTIVE (below a falling 200dma, lower lows, a seventh straight weekly decline in progress): 6pp moved from Rally to Retest(+3) and Bear(+3), giving 24/35/25/16. No other D4 deviation. Rally 24% <=50%. EV = 0.24*73000 + 0.35*62000 + 0.25*55500 + 0.16*48500 = 17520 + 21700 + 13875 + 7760 = 60855; -2.10% vs spot 62163. Sign attribution: Rally +4.184%, Range -0.092%, Retest -2.680%, Bear -3.517%; sum -2.105%. Both probability weight (41% downside vs 24% upside) and band distance carry the sign. Range midpoint is below spot, so not geometry-driven. Realized trailing two weeks: Nov5 close 75942 to 62196 = -18.1%; the negative EV agrees with realized momentum. EV calibration: prior EV -8.51% at 83782 (Sep21); realized -25.80% since, prior sign RIGHT. Hand-counted continuation of the Sep21 audit (not a fresh feed recount): negative streak 20 distinct dates, 9/19 completed intervals right (47.4%). Majority still contradicted, so this is a systematic bias, not a forecast. Option (b): EV demoted to corroborative-only. It neither authorizes nor blocks the Phase 1A ladder and cannot lift the collar. Terminal vs extreme: modal Range is the terminal expectation; the expected path extreme sits in the Retest/Bear direction (41% combined, matching the downtrend shift). Nothing here claims the low is in.","probability_sum":1,"scenarios":[{"high":"76000","low":"70000","mid":"73000","name":"Rally","probability":0.24,"rationale":"Relief back to the falling 200dma (72.6K) and the Nov9-12 breakdown shelf. Needs flows to stop bleeding; the Nov25 PCE is the nearest catalyst."},{"high":"66000","low":"58000","mid":"62000","name":"Range","probability":0.35,"rationale":"Terminal chop around the 200-week band after the cascade. A terminal band, not a claim that the low is in."},{"high":"58000","low":"53000","mid":"55500","name":"Retest","probability":0.25,"rationale":"Break of $60K toward realized price (~52.9K) and Glassnode's ~$53K risk level; ETF exits continue into the Dec9 hike."},{"high":"52000","low":"45000","mid":"48500","name":"Bear","probability":0.16,"rationale":"Equity drawdown deepens, the hike comes at 50bp, or the Binance aftermath reopens. Price falls below realized price."}],"stated_ev":"60855.0","vs_spot_pct":"-2.1041"},"events":[{"as_of":"2026-11-19","impact":"Next five US trading sessions: Nov20 (Fri), Nov23, Nov24, Nov25, Nov27 (half-day; NYSE closed Thu Nov26 Thanksgiving). Tier-1 inside: PCE/Personal Income & Outlays (October) Wed Nov25 08:30 ET, confirmed against BEA's schedule (BEA 26-41), same morning as GDP Q3 second estimate; jobless claims reportedly moved to Wed Nov25 (single source). No NFP, CPI, FOMC decision or minutes in the window. Next: Nov payrolls Fri Dec4; FOMC Dec8-9; Nov CPI Dec10 (restores YoY after the 2025 shutdown gap).","name":"Tier1 calendar","status":"AVAILABLE"},{"as_of":"2026-11-18","impact":"October minutes: almost all participants see further hikes as likely appropriate; a couple floated >25bp for December. Policy rate 3.75-4.00% (Oct 27-28 hold, 10-2 with two hike dissents). CME FedWatch ~100% hike Dec9. Gate 9 dark.","name":"FOMC minutes","status":"AVAILABLE"},{"as_of":"2026-11-16","impact":"~$6.3B stolen Oct29 (FBI attributes to DPRK). Withdrawals paused, then phased reopening from Nov1; 87 networks reopened in the week to Nov14, remainder targeted by ~Nov21. Binance says it covers ~95%; $3.64B net outflows after reopening. An exchange breach, not a Bitcoin protocol failure: §7 narrative-break exit NOT triggered for BTC. Venue risk for the owner's Binance-held dry powder.","name":"Binance security breach","status":"AVAILABLE"},{"as_of":"2026-11-18","impact":"Nov18 -$306.4M (all 12 funds red or flat; IBIT -$148.7M per Farside); Nov17 -$239.9M. November MTD ~-$2.9B (alt. $2.58B); AUM ~$77.7B, three-month low. Nov19 not yet published at report time.","name":"ETF latest completed US session","status":"AVAILABLE"},{"as_of":"2026-11-18","impact":"Nov13 ~$1.23-1.47B; Nov14 ~$1.93B (longs $1.8B, largest since February); Nov18 $377M (longs 71.3%). Binance OI 35% below its 90d high: leverage partly flushed. Binance account L/S ratio still at the top of its 30d history.","name":"Liquidation cascade","status":"AVAILABLE"}],"evidence":{"correlation":{"as_of":"2026-11-19","confidence":"MEDIUM","rationale":"Computed from Yahoo BTC-USD and ^GSPC common-session closes. Surcharge only above 0.7.","source_ids":["yahoo"],"status":"AVAILABLE","unit":"Pearson daily return correlation, 30 sessions","value":"0.6383"},"cpi":{"as_of":"2026-11-10","confidence":"MEDIUM","rationale":"No YoY published for October (2025 shutdown gap); Sep core YoY 2.6%.","source_ids":["cpi"],"status":"AVAILABLE","unit":"percent MoM October","value":"0.4 headline / 0.3 core MoM"},"etf_flows":{"as_of":"2026-11-18","confidence":"MEDIUM","rationale":"Nov18 -$306.4M, Nov17 -$239.9M; MTD ~-$2.9B (Bitcoin.com: -$2.58B); Oct19-23 week -$442.6M; AUM ~$77.7B. >=2% AUM trailing-month bar met on every pairing.","source_ids":["farside","sosovalue","news"],"status":"AVAILABLE","unit":"USD millions November MTD","value":"-2900"},"funding":{"as_of":"2026-11-19T20:05:33.130Z","confidence":"HIGH","rationale":"Binance 45 intervals, mean +6% annualized. Capitulation (b) not met.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"longest negative run (intervals)","value":"0"},"holder":{"as_of":"2026-11-18","confidence":"MEDIUM","rationale":"Reserve rising, so (b) fails. True LTH provider-gated, so (a) is held 0. Holder total 0.","source_ids":["coinmetrics","glassnode"],"status":"AVAILABLE","unit":"exchange reserve change 30d percent","value":"1.148"},"liquidations":{"as_of":"2026-11-14","confidence":"MEDIUM","rationale":"Largest day since February (Coinotag citing CoinGlass); Bitfinex Alpha ~$2.01B Nov14-15. Market-wide scope. Latest 24h Nov18 $377M.","source_ids":["liquidations"],"status":"AVAILABLE","unit":"USD millions marketwide 24h (Nov14)","value":"1930"},"macro":{"as_of":"2026-11-19","confidence":"MEDIUM","rationale":"SPX -5.5%/5d, VIX 27.5, 10y 5.06%, DXY 103.9, gold -5.6%: broad deleveraging; gate 9 dark.","source_ids":["snapshot","fed"],"status":"AVAILABLE","unit":"qualitative","value":"risk-off"},"policy_rate":{"as_of":"2026-10-28","confidence":"MEDIUM","rationale":"Oct hold 10-2 (two hike dissents); Dec9 hike ~100% priced.","source_ids":["fed"],"status":"AVAILABLE","unit":"percent target range","value":"3.75-4.00"},"sentiment":{"as_of":"2026-11-19","confidence":"HIGH","rationale":"Daily 10/11/12 (Nov19/18/17); spot 10 Extreme Fear. Daily <=15 streak 6. CoinMarketCap-type secondary not needed; pinned provider only.","source_ids":["sentiment"],"status":"AVAILABLE","unit":"F&G three-day average","value":"11"},"spot":{"as_of":"2026-11-19T20:05:33.130Z","confidence":"HIGH","rationale":"Three-source synchronized median (CoinGecko/Binance/Coinbase), spread 0.13%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"62163"},"valuation":{"as_of":"2026-11-18","confidence":"MEDIUM","rationale":"Coin Metrics reconstruction (5968 obs); ratio 1.176. <=0.5 earns 4.","source_ids":["coinmetrics"],"status":"AVAILABLE","unit":"reconstructed MVRV-Z","value":"0.305"},"weekly_rsi":{"as_of":"week starting 2026-11-09","confidence":"HIGH","rationale":"261 completed weekly closes, live week excluded; consistent with Sep21's 58.69 after a -25% move. <=40 earns 2.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"Wilder RSI14","value":"38.63"}},"falsifiers":[{"claim":"Phase 1A stays authorized","condition":"Retired if, before a fill, the mechanical score drops below 8 or gates fall below 3 / [V] below 2 (e.g. the Nov14 flush ages out without a replacement and ETF outflows reverse). Re-checked every report.","status":"AVAILABLE"},{"claim":"Cascade is mostly a flush, not the start of a deeper leg","condition":"By Nov27: a daily close below 58000 with futures CVD still negative on 24h and 3d, AND a hot Nov25 core PCE, falsifies the flush read. The 1A ladder would then be fully filled at 58-61K, with the 1B zone and the catastrophic 50K floor taking over.","status":"AVAILABLE"}],"gates":{"active":9,"measurement_basis":{"1":"DARK [V]: pinned alternative.me daily prints <=15 streak 6 (Nov14 13, Nov15 10, Nov16 10, Nov17 12, Nov18 11, Nov19 10). Relights on the Nov20 print if <=15.","2":"DARK [V]: weekly RSI 38.63 (completed week Nov9; 36.05 with live week). Relight <30.","3":"LIT [V]: reconstructed MVRV-Z 0.305 <1.","4":"LIT [V]: November MTD spot-ETF net outflow ~$2.9B through Nov18 (KuCoin/Coin Insider citing Farside; Bitcoin.com $2.58B), plus a net-negative late-October tail (Oct19-23 week -$442.6M). Against AUM $77.7B now (or ~$95B at month start) the trailing month is >=2.7% on the most conservative pairing. >=2% bar met.","5":"DARK [T]: no Hash Ribbon buy. Coinbase Institutional (Nov13) projects a NEW capitulation signal ~10 days out; a capitulation is the opposite of the buy event. Relight on 30d hashrate MA recrossing above 60d after capitulation.","6":"DARK [T]: spot -8.55% vs 200-week SMA 67973.67; band [62535.78, 73411.56]. Relights on a +0.6% move. Proximity, not support.","7":"LIT [V]: Nov14 24h market-wide (CoinGlass all-exchange) liquidations ~$1.93B, longs ~$1.8B, reported as the largest day since February (Coinotag); Bitfinex Alpha corroborates ~$2.01B across Nov14-15. The largest day in ~9 months is the #1 observation of the trailing-90-day distribution, so top decile. Market-wide scope stated; the print is 5 sessions old (inside the window since the prior report). Retires the liquidation stale-input debt carried since Aug22.","8":"DARK [V]: true LTH 30d supply provider-gated (CoinMetrics Community excludes it; Glassnode series paywalled). Glassnode Week 47 says sellers were <6m holders and 1-3y holders stayed quiet. That is absence of distribution, not accumulation. Relight with sourced rising LTH supply.","9":"DARK [T]: October FOMC minutes (Nov18) say almost all participants see further hikes; CME FedWatch ~100% for a December 9 hike; 10y 5.06%, 30y ~5.46%; SPX -5.5% in 5 sessions. Relight on an actual dovish repricing, not on event passage.","correlation":"Computed 0.638 (Pearson, last 30 common-session daily close returns BTC-USD vs ^GSPC, Yahoo, through Nov19). Mild/high but <0.7: risk-on surcharge OFF; D2 path available; Phase-2 corr<0.8 condition passes."},"na":[],"passed":[3,4,7],"thresholds":{"p1a":3,"p1b":5,"p2":6,"p3":7}},"identity":{"asset":"BTC","date":"2026-11-19","filename":"btc_fallen_knives_20261119_1511.json","framework":"fallen_knives","local_time":"15:11","timezone":"America/New_York"},"market":{"ath":{"as_of":"2025-10-06","note":"CoinGecko ATH endpoint returned HTTP 429 this run; ATH carried from the prior report's snapshot print (an ATH cannot fall).","source_ids":["prior"],"status":"AVAILABLE","unit":"USD","value":"126080"},"drawdown_pct":{"as_of":"2026-11-19T20:05:33.130Z","note":"1 - 62163/126080.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"50.70"},"metrics":{"adr5":{"as_of":"2026-11-19","note":"Five Yahoo daily sessions Nov15-19 (Nov19 partial UTC day included by the tool; crypto has no holiday-abbreviated sessions).","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"2527.92"},"brent":{"as_of":"2026-11-19","note":"-6.48% over 5 sessions.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"89.61"},"coinbase_premium":{"as_of":"2026-11-18","note":"Negative 4 consecutive completed days.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"-0.001"},"daily_rsi14":{"as_of":"2026-11-19T20:05:33.130Z","note":"","source_ids":["snapshot"],"status":"AVAILABLE","unit":"Wilder RSI14 daily","value":"20.82"},"deribit_atm_iv":{"as_of":"2026-11-19T20:05:33.130Z","note":"Dec11 expiry; 90/110 moneyness skew +9.89 (puts richer).","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"45.64"},"dry_powder_yield":{"as_of":"2026-11-19","note":"13-week T-bill discount-rate benchmark.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent annualized","value":"4.15"},"dxy":{"as_of":"2026-11-19","note":"","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"103.91"},"exchange_reserve_30d_pct":{"as_of":"2026-11-18","note":"Native reserve +30,786 BTC over 30d; USD net-flow series shows -$5.97B net outflow over the same window (series disagree; native reserve is the scored input).","source_ids":["coinmetrics"],"status":"AVAILABLE","unit":"percent","value":"1.148"},"funding_mean_annualized":{"as_of":"2026-11-19T20:05:33.130Z","note":"Binance 45 intervals; longest negative run 0.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent annualized","value":"6"},"futures_cvd_3d":{"as_of":"2026-11-19T20:00:00.000Z","note":"Binance single-venue.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"-546545468.31"},"gold":{"as_of":"2026-11-19","note":"COMEX front month; -5.57% over 5 sessions.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"3668.8"},"irx":{"as_of":"2026-11-19","note":"","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"4.15"},"long_short_account_ratio":{"as_of":"2026-11-19T20:05:33.130Z","note":"Binance account-weighted, 100th percentile of ~30d history, rising; single venue.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"ratio","value":"3.6019"},"ma200":{"as_of":"2026-11-19T20:05:33.130Z","note":"200-day SMA, falling (20-session slope -0.65%).","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"72637.8"},"ma200w":{"as_of":"2026-11-19T20:05:33.130Z","note":"Yahoo 5y weekly, 261 completed closes; spot -8.55% vs SMA.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"67973.67"},"ma50":{"as_of":"2026-11-19T20:05:33.130Z","note":"","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"78149.41"},"move":{"as_of":"2026-11-19","note":"","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"94.91"},"mvrv_ratio":{"as_of":"2026-11-18","note":"Implied realized price ~52,860.","source_ids":["coinmetrics"],"status":"AVAILABLE","unit":"ratio","value":"1.176"},"mvrv_z":{"as_of":"2026-11-18","note":"","source_ids":["coinmetrics"],"status":"AVAILABLE","unit":"reconstructed MVRV-Z","value":"0.305"},"nasdaq_composite":{"as_of":"2026-11-19","note":"-5.87% over 5 sessions.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"23877.65"},"oi_binance_usd":{"as_of":"2026-11-18","note":"35.3% below 90d high (Sep21).","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"6098545310.2"},"spot":{"as_of":"2026-11-19T20:05:33.130Z","note":"Median of CoinGecko 62163 / Binance 62194.02 / Coinbase 62113.17, all venue-timestamped within the 120-min window; spread 0.13%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"62163"},"spot_cvd_24h":{"as_of":"2026-11-19T20:00:00.000Z","note":"Binance single-venue completed 4h bars.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"-50951910.44"},"spot_cvd_3d":{"as_of":"2026-11-19T20:00:00.000Z","note":"Binance single-venue completed 4h bars.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"186508411.36"},"spx":{"as_of":"2026-11-19","note":"-5.51% over 5 sessions.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"7173.88"},"spx_breadth_200dma":{"as_of":"2026-11-18","note":"","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"51.69"},"stablecoin_supply_30d_pct":{"as_of":"2026-11-19T20:05:33.130Z","note":"DefiLlama aggregate $175.0B; disclosed context.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"-4.36"},"us10y":{"as_of":"2026-11-19","note":"","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"5.06"},"vix":{"as_of":"2026-11-19","note":"+46.8% over 5 sessions.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"27.46"},"weekly_rsi14":{"as_of":"week starting 2026-11-09","note":"261 completed closes; live week excluded (36.05 including live week, same band).","source_ids":["snapshot"],"status":"AVAILABLE","unit":"Wilder RSI14 weekly","value":"38.63"}},"reconciliation":{"method":"Median of three synchronized independent sources","note":"Spread 0.13% among synchronized venue quotes (<0.5%); simultaneous small dispersion, not staleness. No EV two-extreme stress required.","quotes":[{"as_of":"2026-11-19T20:04:46+00:00","instrument":"CoinGecko bitcoin","source_ids":["snapshot"],"state":"LIVE","status":"AVAILABLE","value":"62163"},{"as_of":"2026-11-19T20:05:53.006000+00:00","instrument":"Binance BTCUSDT","source_ids":["snapshot"],"state":"LIVE","status":"AVAILABLE","value":"62194.02"},{"as_of":"2026-11-19T20:05:53.404000+00:00","instrument":"Coinbase BTC-USD","source_ids":["snapshot"],"state":"LIVE","status":"AVAILABLE","value":"62113.17"},{"as_of":null,"instrument":"Yahoo BTC-USD (last daily close)","note":"frozen bar close; never enters the median; within 0.1% of the live cluster","source_ids":["snapshot"],"state":"EXCLUDED","status":"DATA_LIMITED","value":"62117.44"}],"spread_pct":"0.13","status":"AVAILABLE"},"regime":{"active_downtrend":true,"bounce_age_sessions":1,"bounce_pct":0.23,"gap_narrowed_20":true,"gap_now_pct":7.59,"insufficient":null,"label":"Bear continuation: below a falling 200dma, lower lows, seventh weekly decline in progress; extreme fear","low_40s":62017.38,"ma200":72637.8,"ma200_falling":true,"ma200_slope20_pct":-0.65,"ma50":78149.41,"ma50_below_ma200":false,"price_below_ma200":true,"rsi14":20.82,"rsi14_confidence":"ok","sessions_low_to_high":0,"structure_b":false,"trend_residual":"YES: below a falling 200dma and making lower lows. 6pp Rally->Retest/Bear residual applied. The Override quarter-size throttle would bind if the Override were ever in play (N/A, no deployed tranche).","within_3pct_of_ma200":false,"within_3pct_of_ma50_from_below":false},"spot":{"as_of":"2026-11-19T20:05:33.130Z","note":"Median of three synchronized CoinGecko/Binance/Coinbase venue-timestamped quotes.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"62163"}},"narrative":{"arguments":{"companion_computation":"Computed same-snapshot. Regime: 36.48% below 1y high (97,860.6 on Jan12), close below a 200dma falling over 20 sessions, so Channel B (Bear Continuation) is live. §4B legs: Rally Extension 0 (bounce 3.2% to session high 63985 vs 40-session low 62017); Local Momentum 0 (daily RSI 20.8; weekly 38.6 <50 qualifier holds); Resistance Confluence 0/4 (-14.4% from 200dma, far below 50dma, no breakdown-level test); Bear Structure 1/3 (lower high yes; 50dma above 200dma; weekly closes above 200dma within 8 weeks); Relative Sentiment 0/3. Mechanical 1, D1 0. Channel B gates 3/9: G4 weekly RSI<50, G7 last weekly close below 200dma, G8 funding not sustained-negative; G1/G2/G3/G5/G6/G9 dark. No short phase is near unlock.","ev_calibration":"Prior EV -8.51% (Sep21, spot 83782); realized -25.80%: prior sign right. Negative streak 20 distinct dates, 9/19 right (47.4%), hand-counted continuation of the Sep21 audit. Majority contradicted, so systematic bias; EV demoted (option b), corroborative-only, cannot lift the collar or carry the stance.","flow_panel":"Binance aggregate, single venue, completed 4h bars through 2026-11-19T20:00Z. Spot CVD 24h -$51.0M, 3d +$186.5M, window -$219.4M; futures CVD 24h -$158.4M, 3d -$546.5M, window -$2.91B; OI window -15.9%; OI-weighted funding positive. Interpretation candidate: LONG_DELEVERAGING. One provider family; disclosed context, never a leg or gate.","standalone_fr_obligation":{"discharged_by":null,"fired_on":"2026-11-19","owed":true,"reports_outstanding":1,"trigger":"Nov19 FK Phase 1A unlock crossing + Nov18 short-side liquidations ~$108M"},"stop_migration_ledger":[],"tier1_calendar":"Next five US trading sessions: Nov20 (Fri), Nov23, Nov24, Nov25, Nov27 (half-day; NYSE closed Thu Nov26 Thanksgiving). Tier-1 inside: PCE/Personal Income & Outlays (October) Wed Nov25 08:30 ET, confirmed against BEA's schedule (BEA 26-41), same morning as GDP Q3 second estimate; jobless claims reportedly moved to Wed Nov25 (single source). No NFP, CPI, FOMC decision or minutes in the window. Next: Nov payrolls Fri Dec4; FOMC Dec8-9; Nov CPI Dec10 (restores YoY after the 2025 shutdown gap)."},"bear_case":"Falling 200dma and 7 weekly declines; Fed hiking into Dec with 10y at 5.06%; equity drawdown with corr 0.64; stablecoins contracting; crowded retail longs; Binance breach aftermath. Scorecard 7:9.","bull_case":"Extreme fear (F&G 10), MVRV-Z 0.31, ETF capitulation >3% AUM, largest liquidation flush since Feb, realized-loss capitulation, leverage flushed.","primary_action":{"rationale":"Mechanical 1A unlock on score and gates. The fill is restricted to a resting ladder in the named 58-61K zone, below spot. EV is demoted and is not the basis.","status":"AVAILABLE","value":"ADD_ONLY_IF_UNLOCKED"},"rationale":"### BTC Analyst Read\nBitcoin has fallen 25.8% since the Sep-21 report and 50.7% from its October-2025 ATH. Three things hit at once. A domestic rate shock: the October FOMC minutes show almost all participants expecting more hikes, December is fully priced, and the 10y sits at 5.06%. An AI-led equity drawdown: the S&P is down 5.5% in five sessions and VIX is 27. A venue shock: Binance lost about $6.3B on Oct 29. That is the setup the framework was built for. Fear is at 10, valuation (MVRV-Z 0.31) is near realized price, ETF holders are exiting at a >3%-of-AUM monthly pace, and the largest liquidation day since February printed on Nov 14. My read is that the forced-selling phase is largely spent: Binance OI is 35% below its September high, and Glassnode places the loss-selling in the under-6-month cohort. What is not spent is the macro hurdle. With 30-day correlation to the S&P at 0.64, BTC trades as equity beta until the December hike is behind it. That argues for buying in tranches, low and slow, not for calling a bottom.\n\n### BTC What the rubric cannot see\n- **Crowded retail longs, bearish:** the Binance account long/short ratio is 3.60, at the top of its 30-day history and still rising. Dip buyers are not flushed even though leverage (OI) is.\n- **Stablecoin contraction, bearish:** aggregate supply is -4.4% over 30 days (DefiLlama). Dry powder is leaving the system, not waiting on the sidelines.\n- **Venue risk, bearish-neutral:** Binance withdrawal normalization is still incomplete. The owner's dry powder sits there.\n- **Realized-loss capitulation, bullish:** Glassnode puts realized losses at levels seen near past lows, with supply in profit at its lowest since August. Older cohorts are not selling.\n- **Options hedging bid, bullish (contrarian):** the Deribit 90/110 skew is +9.9 with IV at 45.6. Fear is priced in options too.\n\n### BTC D1 term\n**D1 = 0.** I considered -0.5 to -1.0 on the crowded-long ratio plus stablecoin contraction (two sourced factors the legs cannot see). I declined because the realized-loss capitulation and put-skew factors offset them. The Phase 1A decision does not depend on this term: adjusted 10-11 would still clear >=8. Falsifier for the zero: if the L/S ratio stays above 3.5 while spot breaks $58K, the next report should take a negative term.\n\n### BTC Discretionary actions\nNo D2 conviction path (1A unlocks mechanically; 1B is 2 gates short, not 1). No D4 deviation beyond the mandatory trend residual. Considered and declined: re-anchoring the 1A zone upward to buy near spot. Declined because the entry-zone ratchet requires five closes above a new shelf, and none exists.\n\n### BTC Score and binding constraints\nLegs 4/2/4/2/0 = 12; mechanical 12, D1 0, adjusted 12. Gates 3/9 (3, 4, 7), all [V]. Binding axis: 1A has none (unlocked; the zone binds, spot is 1.9% above the zone top). 1B: gates bind (2 short), plus it needs a 1A fill. P2: score 3 short, gates 3 short. P3: mechanical 5 short, gates 4 short. Gate 1 can relight tomorrow and gate 6 is 0.6% away. Neither changes posture on its own.\n\n### BTC Probability and EV\n24/35/25/16 (Rally/Range/Retest/Bear). EV 60,855 (-2.10% vs spot). Contributions: Rally +4.18%, Range -0.09%, Retest -2.68%, Bear -3.52%. Calibration: the prior negative sign was right this time (-25.8%), but the 20-date negative streak is right only 9/19 times. EV stays demoted to corroborative-only and carries no stance.\n\n### BTC Position, risk and symmetric exits\nNo confirmed BTC position (custody UNEXPLAINED), so no §7 trigger can act on a holding. Narrative-break check: the Binance breach is an exchange failure, not a BTC protocol, regulatory or consensus failure, so it does not trigger. Stops for the 1A ladder: catastrophic 50,000 (PASS, below the 54,000 floor); compound 2 weekly closes <55,000 AND mechanical <12. The score key reads 12 today, so the compound stop is two-key again. Time stop: fill+26 weeks.\n\n### BTC Discretion Ledger\n| Date | Channel | Call | Size | Stop | Falsifier | Status | P&L |\n|---|---|---|---|---|---|---|---|\n| 2026-11-19 | D1 | 0 (negative considered, declined) | — | — | L/S >3.5 while spot <58K | live | — |\n\nNo open discretionary entries carried from prior reports.\n\n### BTC Critical watchlist\nNov20 F&G print (gate 1); spot 62,536 (gate 6); Nov25 08:30 ET PCE + GDP (tier-1, inside 5 sessions); Nov26 NYSE closed, Nov27 half-day; Binance full network reopening ~Nov21; Dec4 payrolls; Dec8-9 FOMC; Dec10 CPI.\n\n### BTC Strategic verdict and actions\nAdjusted 12/20, EV -2.10% (demoted), F&G 10 Extreme Fear. Stance: **ACCUMULATE: Phase 1A authorized, resting only.** The collar is ON: this report does not say the bottom is in. It says the framework's first tranche is now earned, and that it is earned only at prices below today's.\n\n1. Place, or keep ready, a 10%-of-book Phase 1A ladder at 60,500 / 59,500 / 58,500 (thirds), tag `FK-P1A-BTC-20261119-1511`. No order at spot.\n2. Before placing it, re-export the position snapshot (POST /link). The Aug-15 export predates the Binance breach; confirm the drawable stablecoin balance actually exists and is withdrawable.\n3. Decide venue: given the Oct-29 breach, consider whether resting orders and dry powder should stay concentrated on Binance. Not an execution instruction.\n4. At any fill, record catastrophic 50,000, compound 55,000/<12 and the 26-week time stop with the fill.\n5. Produce the owed standalone Flying Rocket BTC report (trigger fired today).\n6. Re-score after the Nov25 PCE. Hold 1B until gates reach 5/9.\n\n> **The Pattern**\n> - IF spot trades into 58-61K before Nov25 → THEN 1A fills in thirds; 1B still needs 5 gates, and the catastrophic 50K floor governs the book. Falsifier: mechanical <8 before the fill.\n> - IF core PCE runs hot on Nov25 and December pricing tilts to 50bp → THEN the Retest band (53-58K) becomes the likely path extreme. The 1A ladder fills fully and the 1B zone comes into play; no stop moves.\n> - IF spot reclaims 66K with ETF flows turning green for 5 sessions → THEN the 1A ladder probably does not fill. The framework accepts missing it rather than chasing above the zone.\n\n### BTC Cross-validation\nFK 12 vs FR 1 (Channel B, 3/9): consistent ✅. Standalone FR obligation fired today, 1 report outstanding.\n\n### BTC Bull vs Bear Scorecard\nBull (7): F&G 10; MVRV-Z 0.31; ETF outflows >3% AUM (capitulation); largest liquidation day since Feb; realized-loss capitulation (Glassnode); Binance OI -35% from high; Deribit put-skew fear. Bear (9): below a falling 200dma with a 7th weekly decline; Dec hike fully priced, minutes hawkish; 10y 5.06% / 30y ~5.46%; S&P -5.5% in 5d, VIX 27; corr 0.64 to equities; stablecoin supply -4.4%; L/S ratio 3.6 crowded; exchange reserves +1.15% 30d; Binance breach aftermath. Net bearish by 2 (tape and macro) against a bullish value/fear board. That is the normal shape of an early accumulation zone, which is why the tranche is the smallest one.","summary":"BTC adjusted 12/20 (mechanical 12, D1=0); gates 3/9, [V] 3. Phase 1A AUTHORIZED as a resting 58-61K ladder; 1B/2/3 locked."},"out_of_scope":["No exchange orders placed, cancelled or changed.","No standalone Flying Rocket report produced in this run (obligation recorded as owed).","No ledger repair; no edits to the concurrently modified CLI source."],"position":{"asset":"BTC","attribution":{"active_tags":[],"note":"No confirmed BTC quantity can be mapped to an FK phase.","status":"UNKNOWN"},"basis":{"avg_cost":null,"reason":"Unbacked disposals make basis non-derivable; no average cost, basis, unrealized PnL or ROI is quoted.","reliable":false,"total_cost":null},"custody":{"reason":"Live balance and fill replay disagree; neither withdrawals nor a migration seed explains the gap.","status":"UNEXPLAINED"},"dry_powder":"7792.6440","futures":[],"pnl":{"realized":null,"reason":"Custody and basis defects prohibit a PnL claim.","status":"DATA_LIMITED","unrealized":null},"quantity":null,"reconciliation":"Position Reconciliation: unchanged from Sep21. The newest export is still position-snapshot-2026-08-15 (generated Aug15, holdings_as_of Jul5); the tool bands it FRESH under its EVENT_DRIVEN policy. BTC custody remains UNEXPLAINED (live 0.00000184 vs replay 0.0000082; no recorded transfers), with 12 unbacked disposals (0.01133 BTC oversold), so basis.reliable=false. No quantity in either direction, not flat; no average cost, basis, unrealized PnL/ROI; realized $80.77 is partial. Shared-account drawable stables $7,792.64 ($10,741.58 incl. $2,948.93 locked) as of Aug15. That predates the Oct29 Binance breach and its withdrawal halt. Re-export before sizing any 1A fill. Planning 0% deployed / 100% dry is not an account statement.","status":"DATA_LIMITED"},"position_controls":{"action":{"rationale":"No confirmed open BTC long: custody UNEXPLAINED forbids a position claim, so no protective level or trim ladder is selected for a holding. No level is absolutely best; this is the best available control under current evidence. For the NEW 1A ladder, controls are set at fill: catastrophic 50000 (below the deepest named floor 54000), compound 2 weekly closes <55000 AND mechanical <12, time stop fill+26 weeks. Recommendations are not executions; no order was changed.","status":"DATA_LIMITED","value":"NO_POSITION_CLAIM"},"required":true,"status":"DATA_LIMITED"},"report_id":"btc_fallen_knives_20261119_1511","risk_controls":{"carry":{"dry_powder_yield_pct":"4.15","note":"Nov19 Yahoo 13-week T-bill discount yield; opportunity benchmark, not stablecoin APY.","status":"AVAILABLE","veto":false},"concentration":{"note":"Planned 10% (Phase 1A) on fill; current BTC weight cannot be computed from a refused quantity claim. Venue concentration: dry powder sits on Binance, which was breached Oct29 (~$6.3B, ~95% covered, withdrawals largely restored by Nov14).","planned_pct":"10","status":"DATA_LIMITED"},"ratchet":{"note":"No stop parameter changed. Catastrophic 50000 and compound 55000/<12 carried exactly; D6 migration ledger empty.","parameters_changed":false,"status":"NOT_APPLICABLE"},"stops":{"catastrophic":"50000","coherence":true,"compound":"55000 AND mechanical<12","deepest_zone_floor":"54000","note":"Catastrophic 50000 strictly below deepest active buy-zone floor 54000 (1B zone 54-58K): PASS. Compound fires only on >=2 consecutive weekly closes below 55000 AND mechanical <12. Today the mechanical score is 12, so the score key is not satisfied. Spot is 13.0% above 55000 (a 7,163 gap, 2.8x the 5-day ADR of 2,528) and 24.3% above 50000. No migration, no removal. Planning levels until a 1A fill.","status":"LOCKED"},"time_stops":{"note":"No fill yet. A 1A fill carries max-hold fill+26 weeks, reassessed at that weekly close (Sunday 00:00 UTC boundary; crypto trades daily, no venue holiday).","status":"NOT_APPLICABLE"}},"run":{"prior_report_id":"btc_fallen_knives_20260921_0541","prior_report_sha256":"9159e14ec71b527f907e870a5765f9ea82aa89b84c0781520d1c3e6a05457261","run_id":"20261119-2005-0dab82f0","snapshot_id":"sha256:0dab82f0028302e304ee078c8cdce42417ef7417ffe0c44a78e2e5d8d4d35b6b","tool_hashes":{"compute":"sha256:a79ebb055145873293e1dc430bafe940879de8f12f271bac03c8fa1a5187be4c","launcher":"sha256:d76783ffa0bf1ced47afce55473cdb9650d00f231c6f854d0e566817b15d3228","reporting_emitter":"sha256:80823b10833d57f18a5b48f8c67850aa23645360379a706470763f95b31e1791","snapshot":"sha256:5bde591355329fe8babb914c54226e2644e76e19f3964d49d39473b7119114e8"}},"schema":"report-machine/2","score":{"adjusted":12,"caps":[{"field":"attainable_ceiling","reason":"Re-derived this report: 5+4+5+3+3 unpinned for BTC. True LTH being provider-gated is missing data, not a structural pin.","value":20},{"field":"line_states","reason":"Distinct dates Aug22/Sep7/Sep21/Nov19. Informational only; no line moved.","value":["P1A>=8 LIVE (TRUE today; FALSE Aug22/Sep7/Sep21)","P1B>=11 LIVE (TRUE today)","P2>=15 VACUOUS-BLOCKING (FALSE Aug22/Sep7/Sep21/Nov19)","P3 mechanical>=17 VACUOUS-BLOCKING","Override mechanical>=15 VACUOUS-BLOCKING, still evaluated (N/A: no deployed tranche)","Compound mechanical<12 LIVE (FALSE today at 12 after four TRUE dates): score key not satisfied, so the stop is two-key again"]}],"discretion":0,"legs":{"capitulation":2,"holder":0,"momentum":2,"sentiment":4,"valuation":4},"mechanical":12,"penalties":[],"raw":12,"rounding":"half-up"},"sources":{"bea":{"as_of":"2026-11-19","kind":"live evidence","name":"BEA release schedule","note":"PCE Nov25 08:30","retrieved_at":"2026-11-19T20:16:00Z","url":"https://www.bea.gov/index.php/news/schedule/full"},"binance_hack":{"as_of":"2026-11-16","kind":"live evidence","name":"CNBC / TechCrunch / technology.org on Binance breach","note":"","retrieved_at":"2026-11-19T20:20:00Z","url":"https://www.cnbc.com/2026/10/31/binance-hack-asset-coverage-withdrawals.html"},"coinmetrics":{"as_of":"2026-11-18","kind":"live evidence","name":"Coin Metrics Community API","note":"","retrieved_at":"2026-11-19T20:05:33.130Z","url":"https://community-api.coinmetrics.io/v4/timeseries/asset-metrics"},"cpi":{"as_of":"2026-11-10","kind":"live evidence","name":"BLS CPI release","note":"","retrieved_at":"2026-11-19T20:16:00Z","url":"https://www.bls.gov/news.release/cpi.htm"},"farside":{"as_of":"2026-11-18","kind":"live evidence","name":"Coin Insider citing Farside Investors","note":"Farside direct is bot-blocked","retrieved_at":"2026-11-19T20:15:00Z","url":"https://www.coininsider.org/news/bitcoin-etf-outflows-november-near-three-billion/"},"fed":{"as_of":"2026-11-18","kind":"live evidence","name":"ABA Banking Journal: FOMC minutes","note":"","retrieved_at":"2026-11-19T20:16:00Z","url":"https://bankingjournal.aba.com/2026/11/fomc-minutes-show-close-call-over-possible-rate-hike/"},"glassnode":{"as_of":"2026-11-17","kind":"live evidence","name":"Glassnode BTC Market Pulse Week 47","note":"qualitative cohort read","retrieved_at":"2026-11-19T20:18:00Z","url":"https://research.glassnode.com/btc-market-pulse-week-47-2026/"},"hashribbon":{"as_of":"2026-11-13","kind":"live evidence","name":"Coinbase Institutional weekly 2026-11-13","note":"projection","retrieved_at":"2026-11-19T20:18:00Z","url":"https://www.coinbase.com/institutional/research-insights/research/weekly-market-commentary/weekly-2026-11-13"},"ledger":{"as_of":"2026-08-15T09:30:02Z","kind":"position ledger","name":"Newest valid ledger export","note":"Event-driven validity; holdings_as_of2026-07-05T22:35:37.907881Z. UNEXPLAINED custody.","retrieved_at":"2026-11-19T20:02:00Z","url":"exports/position-snapshot-2026-08-15_09-30-02-628Z.json"},"liquidations":{"as_of":"2026-11-14","kind":"live evidence","name":"Coinotag (CoinGlass data) + Bitfinex Alpha","note":"corroborated magnitude; rank single-sourced","retrieved_at":"2026-11-19T20:18:00Z","url":"https://en.coinotag.com/bitcoin-long-liquidations-1-8b-largest-since-february"},"news":{"as_of":"2026-11-19","kind":"live evidence","name":"CoinDesk live updates Nov19","note":"","retrieved_at":"2026-11-19T20:15:00Z","url":"https://www.coindesk.com/markets/2026/11/19/live-updates-bitcoin-nears-usd64-000-as-anthropic-s-record-ipo-lifts-tech"},"prior":{"as_of":"2026-09-21T09:41:00Z","kind":"prior report","name":"reports/btc_fallen_knives_20260921_0541.json","note":"","retrieved_at":"2026-11-19T20:11:00Z","url":"reports/btc_fallen_knives_20260921_0541.json"},"sentiment":{"as_of":"2026-11-19","kind":"live evidence","name":"alternative.me Fear & Greed API","note":"pinned provider","retrieved_at":"2026-11-19T20:05:33.130Z","url":"https://api.alternative.me/fng/?limit=30"},"snapshot":{"as_of":"2026-11-19T20:05:33.130Z","kind":"toolchain","name":"./bin/analytics snapshot --macro btc (run 20261119-2005-0dab82f0)","note":"Yahoo, Binance, Coinbase, CoinGecko, alternative.me, Coin Metrics, Deribit, DefiLlama, Binance Data Vision","retrieved_at":"2026-11-19T20:05:33.130Z","url":"data/runs/20261119-2005-0dab82f0/snapshot.json"},"sosovalue":{"as_of":"2026-11-18","kind":"live evidence","name":"KuCoin News citing SoSoValue","note":"","retrieved_at":"2026-11-19T20:15:00Z","url":"https://www.kucoin.com/news/flash/bitcoin-etfs-lose-306-5m-on-nov-18-november-outflows-near-2-9b"},"yahoo":{"as_of":"2026-11-19","kind":"live quote","name":"Yahoo chart API BTC-USD and ^GSPC 6mo daily","note":"correlation input","retrieved_at":"2026-11-19T20:09:00Z","url":"https://query1.finance.yahoo.com/v8/finance/chart/BTC-USD?range=6mo&interval=1d"}},"stale_inputs":["True LTH subcomponent held at 0, provider-gated for >=3 reports; reason stated in data_gaps.","Liquidation stale-input debt (held since Aug22) RETIRED: replaced by a sourced Nov14 rank.","Position snapshot Aug15 (holdings Jul5) is still the newest export; the tool bands it FRESH by event policy. Custody defect independent of age.","Coin Metrics MVRV-Z is a fresh reconstruction; flash values can revise."],"substitutions":[],"tagging":{"active_tags":[],"entries":[{"canonical_tag":"FK-P1A-BTC-20261119-1511","decision":"AUTHORIZED","instrument_class":"crypto","phase":"1A"},{"canonical_tag":"FK-P1B-BTC-20261119-1511","decision":"LOCKED","instrument_class":"crypto","phase":"1B"},{"canonical_tag":"FK-P2-BTC-20261119-1511","decision":"LOCKED","instrument_class":"crypto","phase":"2"},{"canonical_tag":"FK-P3-BTC-20261119-1511","decision":"LOCKED","instrument_class":"crypto","phase":"3"}],"instrument_class":"crypto","reserved_tags":["FK-P1A-BTC-20261119-1511","FK-P1B-BTC-20261119-1511","FK-P2-BTC-20261119-1511","FK-P3-BTC-20261119-1511"],"schema":"report-phase-registry/2","status":"REGISTERED"},"timestamps":{"data_as_of":"2026-11-19T20:05:33.130Z","generated_at":"2026-11-19T20:11:00Z","report_at":"2026-11-19T20:11:00Z","timezone":"America/New_York"},"verdict":{"primary_action":{"rationale":"Mechanical 1A unlock on score and gates. The fill is restricted to a resting ladder in the named 58-61K zone, below spot. EV is demoted and is not the basis.","status":"AVAILABLE","value":"ADD_ONLY_IF_UNLOCKED"},"statement":"BTC adjusted 12/20 (mechanical 12, raw 12, D1=0); gates 3/9, [V] 3. Phase 1A (10%) AUTHORIZED as a resting ladder at 58-61K only; 1B/2/3 locked. 100% dry until a fill prints. Position controls DATA_LIMITED (custody UNEXPLAINED).","status":"DEPLOY"},"watchlist":[{"item":"Next5 sessions / tier1 check","status":"AVAILABLE","trigger":"Next five US trading sessions: Nov20 (Fri), Nov23, Nov24, Nov25, Nov27 (half-day; NYSE closed Thu Nov26 Thanksgiving). Tier-1 inside: PCE/Personal Income & Outlays (October) Wed Nov25 08:30 ET, confirmed against BEA's schedule (BEA 26-41), same morning as GDP Q3 second estimate; jobless claims reportedly moved to Wed Nov25 (single source). No NFP, CPI, FOMC decision or minutes in the window. Next: Nov payrolls Fri Dec4; FOMC Dec8-9; Nov CPI Dec10 (restores YoY after the 2025 shutdown gap)."},{"item":"Gate 1 relight","status":"AVAILABLE","trigger":"Nov20 alternative.me print <=15 makes a 7-day streak: gates 4/9. Does not unlock 1B (needs 5)."},{"item":"Gate 6 relight","status":"AVAILABLE","trigger":"Spot >= 62536 (within 8% of the 67974 200-week SMA) relights gate 6. It flips off again below that."},{"item":"Phase 1B path","status":"AVAILABLE","trigger":"1B needs a 1A fill plus 5 gates with 3 [V]. Nearest: G1 (Nov20) + G6 (+0.6%) = 5/9. If both light, 1B unlocks at 54-58K. That price is below G6's band, so G6 would go dark by the time 1B can fill; the ladder must re-earn it."},{"item":"PCE + GDP","status":"AVAILABLE","trigger":"Wed Nov25 08:30 ET. A hot core PCE reinforces 50bp-in-December risk (bearish BTC); a cool print eases it, but alone it does not relight gate 9."},{"item":"Thanksgiving","status":"AVAILABLE","trigger":"NYSE closed Thu Nov26, half-day Fri Nov27: ETF flows pause; thin-liquidity weekend gap risk."},{"item":"FOMC Dec8-9 / CPI Dec10 / payrolls Dec4","status":"AVAILABLE","trigger":"Inside the 30-day horizon. Size of the December hike is the key macro variable."},{"item":"Hash Ribbon","status":"AVAILABLE","trigger":"Coinbase projects a capitulation signal ~late Nov. A later buy crossover would relight gate 5."},{"item":"Binance remaining networks","status":"AVAILABLE","trigger":"Binance targets all networks reopened by ~Nov21. Slippage past that, or a coverage downgrade, is a venue-risk escalation for resting orders and dry powder there."},{"item":"Custody reconciliation","status":"DATA_LIMITED","trigger":"Re-export position-snapshot (POST /link) after the Binance breach before any 1A fill is sized in dollars."}]}
```
