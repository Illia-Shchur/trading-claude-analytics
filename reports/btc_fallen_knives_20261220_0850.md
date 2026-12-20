# BTC — Fallen Knives — 2026-12-20 08:50

## 1. Decision snapshot

| Decision field | Reading |
| --- | --- |
| Asset / framework | BTC · Fallen Knives |
| Report time | 2026-12-20 08:50 (America/New_York) |
| Verdict | • WAIT — 13/20 adjusted, 4 of 9 gates. Phase 1A is unlocked on score and gates but not fillable: stop realignment is owed and the ledger is expired. Wait, prepare the 43,000-47,000 ladder, and export the ledger. |
| Adjusted score | **13/20** (mechanical 14, raw 13) |
| Confirmation gates | 4/9 active passed |
| Position | ⚠️ EXPIRED · quantity unavailable BTC |
| Deployment | 0% deployed · 100% dry |
| Primary action | **WAIT_PREPARE_PHASE_1A** — Export the ledger. Phase 1A passes score and gates, but carried stops sit above spot and the book is unverified. |

## 2. Market, evidence, and data quality

| Measure | Value | Status | Confidence | As of | Reading / source |
| --- | --- | --- | --- | --- | --- |
| Canonical spot | $47,254 | ✅ AVAILABLE | — | 2026-12-20T13:38:14.427Z | Median of CoinGecko 47,254, Binance 47,292.21 and Coinbase 47,252.46, all venue-timestamped within two minutes of each other.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| All-time high | $126,080 | ✅ AVAILABLE | — | 2025-10-06 | CoinGecko all-time high.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Drawdown from ATH | 62.52% | ✅ AVAILABLE | — | 2026-12-20T13:38:14.427Z | Versus all-time high.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| ADR-5 | $2,407.53 | ✅ AVAILABLE | — | 2026-12-19 | Binance, five full UTC sessions Dec 15-19. The snapshot figure of 2,095.91 included the partial Dec 20 session and was replaced.<br>Sources: [binance](https://api.binance.com/api/v3/klines?symbol=BTCUSDT&interval=1d&limit=120) |
| Brent | $87.8 | ✅ AVAILABLE | — | 2026-12-18 | Brent front month; five-session change +3.57%.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Coinbase premium | 0.007% | ✅ AVAILABLE | — | 2026-12-19 | Coinbase versus Binance daily close.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Dow | 49,574.63 index | ✅ AVAILABLE | — | 2026-12-18 | Last close.<br>Sources: [DJI](https://query1.finance.yahoo.com/v8/finance/chart/%5EDJI?range=5d&interval=1d) |
| Dry-powder yield | 4.29% | ✅ AVAILABLE | — | 2026-12-18 | 13-week T-bill discount rate; the cost of idle cash, not a stablecoin yield.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Dvol | 69.4 index | ✅ AVAILABLE | — | 2026-12-20T13:38:14.427Z | Deribit implied-volatility index. Context only.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Dxy | 106.29 index | ✅ AVAILABLE | — | 2026-12-18 | US Dollar Index; five-session change +0.74%.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Futures cvd 24h | -$148,260,713.63 | ✅ AVAILABLE | — | 2026-12-20T12:00:00.000Z | Binance only, completed 4h bars.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Futures cvd 3d | $180,458,747.52 | ✅ AVAILABLE | — | 2026-12-20T12:00:00.000Z | Binance only, completed 4h bars.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Gold | $3,677.9 | ✅ AVAILABLE | — | 2026-12-18 | COMEX front month; five-session change -1.76%.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Low cycle | $40,832.87 | ✅ AVAILABLE | — | 2026-12-05 | Binance low of the decline; the retest low was 42,507 on Dec 16.<br>Sources: [binance](https://api.binance.com/api/v3/klines?symbol=BTCUSDT&interval=1d&limit=120) |
| Ma200 | $68,814.19 | ✅ AVAILABLE | — | 2026-12-20T13:38:14.427Z | 200-day average, falling 3.76% over 20 sessions.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Ma50 | $59,613.66 | ✅ AVAILABLE | — | 2026-12-20T13:38:14.427Z | 50-day average, below the 200-day.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Move | 87.04 index | ✅ AVAILABLE | — | 2026-12-18 | Bond volatility; five-session change -0.63%.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Nasdaq composite | 24,888.18 index | ✅ AVAILABLE | — | 2026-12-18 | Nasdaq Composite; five-session change +5.51%.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Oi vs 90d high | -41.518% | ✅ AVAILABLE | — | 2026-12-19 | Binance futures open interest versus its 90-day high. Context only.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Rv30 | 85.59% | ✅ AVAILABLE | — | 2026-12-20T13:38:14.427Z | 30-day realized volatility, 99th percentile of two years. Context only.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Skew | 7.11 vol points | ✅ AVAILABLE | — | 2026-12-20T13:38:14.427Z | 10% OTM put minus call, Jan 8 expiry; positive means downside hedges cost more. Context only.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| 200-week SMA | $68,593.06 | ✅ AVAILABLE | — | 2026-12-20T13:38:14.427Z | 200-week average; spot is 31.11% below it.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Spot cvd 24h | $20,243,014.17 | ✅ AVAILABLE | — | 2026-12-20T12:00:00.000Z | Binance only, completed 4h bars.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Spot cvd 3d | $213,446,178.32 | ✅ AVAILABLE | — | 2026-12-20T12:00:00.000Z | Binance only, completed 4h bars.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Spx | 7,301.33 index | ✅ AVAILABLE | — | 2026-12-18 | S&P 500; five-session change +3.33%.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Stablecoin supply | $170,004,118,121 | ✅ AVAILABLE | — | 2026-12-20 | DefiLlama; -2.79% over 30 days and -7.26% over 90 days.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Us10y | 4.98% | ✅ AVAILABLE | — | 2026-12-18 | US 10-year nominal yield; five-session change +1.97%.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Vix | 17.39 index | ✅ AVAILABLE | — | 2026-12-18 | VIX; five-session change -25.20%.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Wti | $80.69 | ✅ AVAILABLE | — | 2026-12-18 | Front month.<br>Sources: [CLF](https://query1.finance.yahoo.com/v8/finance/chart/CL%3DF?range=5d&interval=1d) |

**Regime:** • Downtrend below a falling 200-day average, stabilising above a panic low — Active downtrend: Yes; Bounce age sessions: 15; Bounce pct: 15.64; Gap narrowed 20: No; Gap now pct: 13.37; Insufficient: —; Label: Downtrend below a falling 200-day average, stabilising above a panic low; Low 40s: 40,863.93; Ma200: 68,814.19; Ma200 falling: Yes; Ma200 slope20 pct: -3.76; Ma50: 59,613.66; Ma50 below ma200: Yes; Price below ma200: Yes; Rsi14: 38.53; Rsi14 confidence: ok; Sessions low to high: 4; Structure b: No; Trend residual: YES (bearish): below the 50-day, 200-day and 200-week averages. The Dec 16 low (42,507) sits above the Dec 5 low (40,833), but that higher low is unconfirmed until price closes above the 51,100 swing high.; Within 3pct of ma200: No; Within 3pct of ma50 from below: No

### Spot reconciliation

**✅ AVAILABLE** — Median of three synchronized independent sources; spread 0.084%

| Instrument | Value | State | Sources |
| --- | --- | --- | --- |
| CoinGecko bitcoin | $47,254 | ✅ LIVE | [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Binance BTCUSDT | $47,292.21 | ✅ LIVE | [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Coinbase BTC-USD | $47,252.46 | ✅ LIVE | [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Yahoo BTC-USD BTC-USD | $47,250.33 | • EXCLUDED | [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Kraken XBTUSD | $47,249.1 | • EXCLUDED | [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |

> Spread 0.084% is genuine simultaneous dispersion and far below 0.5%, so EV is not recomputed at the extremes. Yahoo (frozen bar) and Kraken (no venue timestamp) are excluded but agree within 0.02%.

### Evidence inputs

| Input | Value | Status | Confidence | As of | Rationale / source |
| --- | --- | --- | --- | --- | --- |
| Correlation | 0.50 Pearson, 30 daily log returns vs S&P 500 | ✅ AVAILABLE | HIGH | 2026-12-18 | Computed from aligned session closes. Below 0.7, so no gate surcharge.<br>Sources: [binance](https://api.binance.com/api/v3/klines?symbol=BTCUSDT&interval=1d&limit=120), [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Cpi | 3.7 headline / 2.9 core% | ✅ AVAILABLE | MEDIUM | 2026-12-10 | Monthly headline -0.1%.<br>Sources: [cpi](https://www.bls.gov/cpi/), [cpi2](https://www.stocktitan.net/articles/november-2026-cpi-inflation-report) |
| Crypto premise | UNRESOLVED qualitative | ✅ AVAILABLE | MEDIUM | 2026-12-20 | US agencies said on Dec 2 that AI firms privately disclosed findings affecting some cryptography in use, with no immediate and widespread threat. They did not name secp256k1. No public attack on it has been shown and no theft traced to one was found.<br>Sources: [advisory](https://complexdiscovery.com/nsa-cisa-and-the-white-house-cyber-office-say-ai-firms-disclosed-discoveries-affecting-some-cryptography-in-use/), [venturebeat](https://venturebeat.com/security/nsa-cites-ai-discoveries-in-encryption-warning-as-a-cryptographer-says-the-threat-may-not-require-quantum-computers), [drake](https://unchainedcrypto.com/justin-drake-says-ai-found-an-attack-on-bitcoins-curve-tells-binance-to-migrate-asap/), [ruffing](https://news.bitcoin.com/featured/bitcoin-cryptographer-urges-secp256k1-exit-as-critics-demand-proof/), [consortium](https://bitcoinmagazine.com/news/bitcoin-security-consortium-valsorda) |
| Etf flows | -1,706.3 USD millions, Dec 1-18 | ✅ AVAILABLE | MEDIUM | 2026-12-18 | Dec 18 +$12.55M ended six straight outflow sessions (Dec 10-17). Dec 14-17 lost $914.9M; the week of Dec 7-11 took in about $571M. December to date is about -$1,706M, which is 3.25% of $52.51B in net assets. November lost a record $6.2B. The latest green streak is one session. The exact trailing-month total was not obtainable, but every session from Nov 19 to Dec 1 was an outflow, so it is larger than the December figure.<br>Sources: [etf_daily](https://www.tokenpost.com/news/investing/78914), [etf_dec15](https://www.tokenpost.com/news/investing/76362), [etf_dec16](https://www.tokenpost.com/news/investing/77123), [etf_aum](https://www.kucoin.com/news/flash/bitcoin-spot-etfs-see-12-55m-net-inflow-ending-six-day-outflow-streak), [etf_week](https://wisevoter.com/world/us/2026/12/12/us-spot-bitcoin-etfs-weekly-inflows-december-2026), [etf_nov](https://www.theblock.co/newsletters/the-daily/2026-12-02-bitcoin-etfs-record-6-2-billion-outflows-november-fidelity-hyperliquid-fund-trust-more-crypto-news-448336) |
| Exchange reserves | -11.99% | ✅ AVAILABLE | LOW | 2026-12-19 | NOT CREDITED. Labelled reserves rose 2.4% from Nov 19 to Dec 6, then fell 391K BTC, mostly on Dec 9-12 and Dec 18. Binance alone is reported to have moved about 340.5K BTC to fresh addresses on Dec 6, and Upbit and Coinbase were also re-addressing. This is most likely lost labels, not withdrawals; the dates lag by days, so it is an inference.<br>Sources: [coinmetrics](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics), [binance_move](https://www.cryptotimes.io/2026/12/07/binance-moves-15-billion-in-bitcoin-to-cold-wallets-under-post-quantum-plan/) |
| Funding | 0.0083% | ✅ AVAILABLE | HIGH | 2026-12-20T08:00:00Z | Positive for six straight settlements. A three-interval negative run did occur on Dec 7-8 and has since reset. The fetch tool reported a longest negative run of zero, which the raw settlements contradict.<br>Sources: [binance](https://api.binance.com/api/v3/klines?symbol=BTCUSDT&interval=1d&limit=120) |
| Hash ribbon | 972.8 / 991.3 EH/s, 30-day / 60-day average | ✅ AVAILABLE | MEDIUM | 2026-12-19 | The 30-day average is below the 60-day: miner capitulation is in progress and no buy signal has printed. A separate tracker agrees on the state.<br>Sources: [coinmetrics](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics), [hashribbon](https://coineras.com/analytics/hash-ribbons) |
| Holder | 0 leg credit | ✅ AVAILABLE | LOW | 2026-12-19 | Neither half can be credited. Long-term-holder supply is reported down about 344K BTC in five days, and reserves are contaminated by re-addressing. Both are distorted by coins moving between an owner's own addresses.<br>Sources: [lth](https://www.newsbtc.com/bitcoin-news/bitcoin-long-term-holders-1-84-million-btc), [coinmetrics](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics), [binance_move](https://www.cryptotimes.io/2026/12/07/binance-moves-15-billion-in-bitcoin-to-cold-wallets-under-post-quantum-plan/), [vaneck](https://www.vaneck.com/us/en/blogs/digital-assets/vaneck-mid-december-2026-bitcoin-chaincheck/) |
| Liquidations | 131 USD millions, market-wide 24h | ✅ AVAILABLE | MEDIUM | 2026-12-20 | Quiet. Larger 24h prints inside the last 90 days include $3.74B (Dec 5), $2.64B (early December), about $729M (mid-December) and $385M (Dec 19), plus several undated reports of $336-503M. Today is very unlikely to be a top-decile day. The credit carried from August is retired.<br>Sources: [liq_now](https://tokenpost.com/news/investing/79035), [liq_peak](https://www.kucoin.com/news/flash/global-crypto-liquidations-exceed-3-74-billion-in-24-hours-rank-fifth-on-coinglass-history-list), [liq_dec3](https://cryptobriefing.com/crypto-liquidations-2-64-billion-coinglass/) |
| Payrolls | -6 thousand, November | ✅ AVAILABLE | MEDIUM | 2026-12-04 | Unemployment rate 4.0%.<br>Sources: [jobs](https://www.bls.gov/news.release/empsit.htm) |
| Policy rate | 4.00-4.25% | ✅ AVAILABLE | MEDIUM | 2026-12-09 | Raised 25bp, the second hike in three months.<br>Sources: [fed](https://www.advisorperspectives.com/dshort/updates/2026/12/09/feds-interest-rate-decision-december-9-2026) |
| Real yield | 2.86% | ✅ AVAILABLE | LOW | 2026-12-17 | Secondary quote of FRED; the FRED endpoint failed.<br>Sources: [realyield](https://daveweisberger.substack.com/p/if-the-10-year-yield-falls-below) |
| Sentiment | 11.67 F&G three-day average | ✅ AVAILABLE | HIGH | 2026-12-20 | Daily 10 / 12 / 13. Twenty consecutive daily prints at or below 15 (Dec 1-20).<br>Sources: [sentiment](https://api.alternative.me/fng/?limit=40), [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Spot | $47,254 | ✅ AVAILABLE | HIGH | 2026-12-20T13:38:14.427Z | Three-source synchronized median.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Valuation | -0.087 reconstructed MVRV-Z | ✅ AVAILABLE | MEDIUM | 2026-12-19 | MVRV ratio 0.946, so price is below aggregate on-chain cost (about $49.8K, derived). Mass re-addressing marks old coins to current prices and lowers realized cap, which pushes MVRV up. That bias works against this reading, not for it.<br>Sources: [coinmetrics](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics), [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| Weekly RSI-14 | 27.93 Wilder RSI-14 | ✅ AVAILABLE | HIGH | week starting 2026-12-07 | 260 completed Yahoo weekly closes (Monday 00:00 UTC boundary); 27.95 with the live week included.<br>Sources: [snapshot](data/runs/20261220-1338-727b0dc3/snapshot.json) |

**Data gaps:** 6 · **stale inputs:** 3 · **out of scope:** 3

**Data gaps**

- **position_ledger** — ⚠️ EXPIRED — The newest export is 127 days old, so it is EXPIRED under CLAUDE.md Rule 8 even though the tool labels it FRESH under its event-driven policy. Custody is also UNEXPLAINED. No holding, cost, profit or cash figure is stated.
- **etf_daily_table** — ⚠️ DATA_LIMITED — Farside and SoSoValue were blocked in this session. Flows come from news reports citing SoSoValue, so the exact trailing-month total and YTD are missing. The 2% test passes on December alone.
- **true_LTH_30d** — ⚠️ DATA_LIMITED — No direct 30-day long-term-holder series. Reported declines are distorted by re-addressing. Gate 8 stays dark.
- **liquidation_distribution** — ⚠️ DATA_LIMITED — No full 90-day series. Today is judged outside the top decile from larger reported prints, not from a computed percentile.
- **primary_cryptography_sources** — ⚠️ DATA_LIMITED — NSA, Delving Bitcoin and lab statements were read only through search extracts and secondary coverage.
- **macro_series** — ⚠️ DATA_LIMITED — FRED real yield, HY OAS, NFCI and net liquidity failed to load. No current 2-year yield was found.

**Stale inputs**

- Liquidation credit carried since Aug 22 is retired: today is measured and does not qualify.
- True long-term-holder supply has been unavailable for more than three reports. The free Coin Metrics tier does not carry it, so the holder leg stays at 0.
- No BTC Fallen Knives report was published between Sep 21 and Dec 20, so the fall from $83.8K to $40.8K was not tracked by this series.

**Out of scope**

- No exchange order was placed, changed or cancelled.
- No framework parameter, threshold or tool code was changed.
- The standalone Flying Rocket report owed below was not produced in this run.

## 3. Score and confirmation gates

| Component | Score | Maximum | Interpretation |
| --- | --- | --- | --- |
| Capitulation | 1 | 3 | Mechanical component |
| Holder | 0 | 3 | Mechanical component |
| Momentum | 4 | 4 | Mechanical component |
| Sentiment | 4 | 5 | Mechanical component |
| Valuation | 5 | 5 | Mechanical component |

| Total | Value | Meaning |
| --- | --- | --- |
| Mechanical score | 14 | Legs plus penalties |
| Raw score | 13 | Mechanical plus discretion (-1) |
| Adjusted score | **13/20** | Decision score |
| Rounding | half-up | Pinned convention |

**Penalties:** none

### Caps, ceilings, and line-state constraints

| Field | Cap / value | Reason |
| --- | --- | --- |
| Attainable ceiling | 20 | 5+4+5+3+3. No structural pins on BTC; missing holder data is uncertainty, not a cap. |
| Line states | P1A >=8 LIVE (met); P1B >=11 LIVE (met); P2 >=15 VACUOUS-BLOCKING; P3 mechanical >=17 VACUOUS-BLOCKING; Override mechanical >=15 VACUOUS-BLOCKING, still evaluated; Compound stop mechanical <12 LIVE (not met) | Checked Aug 22, Sep 7, Sep 21 and Dec 20. Disclosure only; moves no line. |

### Confirmation gates — 4/9 active passed

| # | State | Measurement / relight path |
| --- | --- | --- |
| 1 | ✅ PASSED | LIT [V]: 20 consecutive daily F&G prints at or below 15; seven needed. |
| 2 | ✅ PASSED | LIT [V]: weekly RSI 27.93, below 30. |
| 3 | ✅ PASSED | LIT [V]: MVRV-Z -0.087, below 1. |
| 4 | ✅ PASSED | LIT [V]: December-to-date outflow alone is about 3.25% of assets; 2% needed. |
| 5 | • NOT PASSED | DARK [T]: 30-day hash rate 972.8 EH/s is below the 60-day 991.3. Relights when the 30-day crosses back above. |
| 6 | • NOT PASSED | DARK [T]: spot is 31.11% below the 200-week average of 68,593. Relights above about 63,106. |
| 7 | • NOT PASSED | DARK [V]: $131M of liquidations today. The $3.74B flush was on Dec 5 and is no longer current. Relights on a new top-decile day. |
| 8 | • NOT PASSED | DARK [V]: holder data distorted by re-addressing. Relights on an entity-adjusted 30-day rise in long-term-holder supply. |
| 9 | • NOT PASSED | DARK [T]: Fed hiked on Dec 9, real yield 2.86%, dollar index 106.29. Relights on an actual easing in rates, or an official statement clearing secp256k1. |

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
| Rally | 24% | $51,000 | $59,000 | $55,000 | A close above 51,100 confirms the higher low and opens the early-December gap towards 59,000. |
| Range | 35% | $44,000 | $51,000 | $47,500 | Base-building between the mid-December closes and the Dec 9 high while the cryptography question stays open. |
| Retest | 26% | $40,500 | $44,000 | $42,250 | A return to the Dec 5 low on thin holiday liquidity or renewed ETF selling. |
| Bear | 15% | $32,000 | $40,500 | $36,250 | The panic low breaks, most plausibly on confirmation that secp256k1 is affected or on forced selling. |

| EV field | Value |
| --- | --- |
| Arithmetic status | ✅ CHECKED |
| Probability sum | 1 |
| Stated EV | $46,247.5 |
| EV versus spot | -2.1300% |

> 3-30 day horizon. The baseline for scores 11-14 is 30/35/22/13; the live downtrend moves six points from Rally to Retest (+4) and Bear (+2). The old bands (62,000-86,000) all sit above spot, so new ones were measured from current structure. They were lowered, not raised into a bounce.

## 5. Deployment strategy

**Deployed:** 0% · **dry powder:** 100% · **throttle released:** no

| Phase | Size | State | Deployed | Entry | Stop | Prior stop | Time stop | Prior time stop | Channel | Channel regime | Canonical tag | Decision rationale |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 1A | 10% | ○ DRY | no | — | — | — | — | — | — | — | FK-P1A-BTC-20261220-0850 | UNLOCKED on score (13 vs 8) and gates (4 vs 3; 4 [V] vs 2). No fill authorised yet: spot is above the new 43,000-47,000 ladder, and the carried stops (50,000 and 55,000) sit above spot, so a fill would have no valid stop. Binding constraint: stop realignment, which needs a fresh ledger export. |
| 1B | 15% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P1B-BTC-20261220-0850 | Score met (13 vs 11). One gate short (4 vs 5), and Phase 1A is not filled. The conviction path is unavailable for the same reason. Prospective zone 38,000-42,000. |
| 2 | 30% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P2-BTC-20261220-0850 | Two score points short (13 vs 15) and two gates short (4 vs 6). No zone named. |
| 3 | 45% | 🔒 LOCKED | no | — | — | — | — | — | — | — | FK-P3-BTC-20261220-0850 | Three mechanical points short (14 vs 17) and three gates short (4 vs 7). No zone named. |

## 6. Position, custody, and execution controls

| Position field | Value |
| --- | --- |
| Status | ⚠️ EXPIRED |
| Asset | BTC |
| Quantity | — |
| Dry powder | — |
| Basis reliable | no |
| Average cost | — |
| Total cost basis | — |
| Custody | • UNEXPLAINED |
| Attribution | ❔ UNKNOWN |
| Active tags | None |

### Custody reconciliation

| Field | Value |
| --- | --- |
| Reason | Live balance and fill replay disagree, and no recorded transfer explains the gap. |
| Status | • UNEXPLAINED |

### Cost basis

| Field | Value |
| --- | --- |
| Avg cost | — |
| Reason | The ledger saw sales of coins it never saw bought, so cost is unknown. |
| Reliable | No |
| Total cost | — |

### Phase attribution

| Field | Value |
| --- | --- |
| Active tags | None |
| Note | Open deals in the ledger carry no phase tag. |
| Status | ❔ UNKNOWN |

### Position P&L

| Field | Value |
| --- | --- |
| Realized | — |
| Reason | Custody and basis defects rule out a profit figure. |
| Status | ⚠️ DATA_LIMITED |
| Unrealized | — |

> **Position reconciliation:** Position Reconciliation: the prior report called the same Aug 15 export FRESH. Its own clock is now 127 days old and its balances date from Jul 5, so this report treats it as EXPIRED and uses a cold-start plan (0% deployed, 100% dry). That is a planning state, not a statement that the account is flat.

### Open futures

- None recorded.

### Position controls

| Control status | Required | Primary action |
| --- | --- | --- |
| ⚠️ DATA_LIMITED | yes | **NO_POSITION_CLAIM** — No holding can be confirmed, so no stop, trim or exit is sized. No level is absolutely best; a best-available control needs a reconciled position. Keep any stop you already have. No live order was changed. |

### Framework risk controls

### Carry

| Field | Value |
| --- | --- |
| Dry-powder yield | 4.29% |
| Note | 13-week T-bill, Dec 18. Opportunity cost of waiting. |
| Status | ✅ AVAILABLE |
| Veto | No |

### Concentration

| Field | Value |
| --- | --- |
| Note | Current BTC weight cannot be computed. |
| Planned pct | 0% |
| Status | ⚠️ DATA_LIMITED |

### Ratchet

| Field | Value |
| --- | --- |
| Note | Moving the carried stops down is only allowed as a first calibration of a new campaign (needs confirmation that the book is flat), or for the catastrophic floor alone by activating a zone named in an earlier report. |
| Parameters changed | No |
| Status | • OWED |

### Stops

| Field | Value |
| --- | --- |
| Catastrophic | 50000 |
| Coherence | No |
| Compound | 55000 AND mechanical<12 |
| Deepest zone floor | 38000 |
| Note | Carried 50,000 strictly below the deepest named floor 38,000: FAIL. Proposed 36,000 below 38,000: PASS. No position is attached to the carried levels. The compound stop has its price half met (two weekly closes below 55,000) but not its score half (mechanical 14). Nothing was migrated in this report. |
| Proposed catastrophic | 36000 |
| Proposed coherence | Yes |
| Proposed compound | 40800 AND mechanical<12 |
| Status | • STOP REALIGNMENT OWED |

### Time stops

| Field | Value |
| --- | --- |
| Note | No confirmed fill. A Phase 1A fill would carry a 90-day review date set at fill. |
| Status | — NOT_APPLICABLE |

## 7. Analyst rationale

**Summary:** BTC scores 13/20 (mechanical 14, D1 -1.0) with 4 of 9 gates lit. Phase 1A is unlocked on score and gates, but cannot be filled until stops are realigned, which needs a fresh ledger export.

**Bull case:** Below aggregate on-chain cost, weekly RSI under 28, 20 days of extreme fear, steady spot absorption above the Dec 5 low, and much less leverage.

**Bear case:** The security of Bitcoin's signature curve is in question and unresolved, ETFs lost about $1.7B in December, the Fed is hiking, and price is 31% below its 200-week average.

**Rationale:** ### Analyst read
> BTC is cheap, washed out and possibly impaired, and the rubric only sees the first two. It fell from a 58,935 close to a 40,833 low in three sessions after US agencies said AI firms had found weaknesses in some deployed cryptography. Buyers have since absorbed a second sell-off above that low. Price is below the average on-chain cost of all coins, weekly RSI is under 28, and fear has been extreme for 20 straight days. On those measures this is the setup the framework was built to buy.
> 
> The difference this time is the cause. Earlier washouts in this series were about leverage, rates or flows. This one is about whether the signature scheme that defines ownership is sound. Public evidence says no attack on secp256k1 has been shown. Credible people close to the code still want to leave it quickly, and the underlying findings are not public. That question is close to binary, and no leg or gate measures it.
> 
> My view: a base is more likely than a collapse (59% for Range or Rally against 15% for Bear), and a small, laddered first tranche is reasonable once it can carry a valid stop. Anything larger should wait for evidence about the curve.
> 
> ### What the rubric misses
> - **Bearish: the premise.** Valuation earns 5 of 5 by assuming BTC returns to its cost basis. That assumes ownership stays secure.
> - **Bearish: dollar liquidity.** Stablecoin supply is down 2.79% in 30 days and 7.26% in 90.
> - **Bullish: absorption.** Binance spot buying was net positive over 24 hours (+$20.2M), three days (+$213.4M) and seven days (+$557.0M) while price slipped 2.8% on the week. This is one venue and counts as one factor.
> - **Bullish: leverage is out.** Binance open interest is 41.5% below its 90-day high.
> 
> ### Data traps this month
> Two widely quoted readings are not usable:
> - **Exchange reserves down 12%.** This would have added 1.5 points and lifted the mechanical score to 16, past the Phase 2 line. Labelled balances were rising until exchanges began moving coins to new addresses. It gets zero.
> - **Long-term holders dumping.** The reported 344K BTC drop overlaps the same re-addressing. It is not counted as selling or as accumulation.
> 
> ### Narrative-break check
> **Not fired.** The trigger is a critical security breach. What exists is an advisory that does not name the curve, unpublished claims, and calls to migrate. It fires on a verified key recovery, a theft attributed to one, or an official statement that secp256k1 is practically breakable. In that case the rule is to exit 100%.
> 
> ### Why Phase 1A is unlocked but not fillable
> 1. **Score and gates pass.** Adjusted 13 against 8; four gates, all value gates, against three.
> 2. **Price is above the ladder.** Every zone carried from the last report (54,000-61,000) is above spot. The new ladder is 43,000-47,000, and spot is 47,254.
> 3. **There is no valid stop.** The carried levels, 50,000 and 55,000, are above spot. Moving them down is allowed only as the first calibration of a new campaign, and that needs proof the book is flat. The $48-53K and below-$48K zones were named in June, which could support re-anchoring the 50,000 floor alone, but not the 55,000 line.
> 
> A fresh ledger export resolves the third point. If it shows BTC flat, the proposed plan is below. If it shows a holding, the stop question must be answered for that holding first.
> 
> | Step | Proposed setting |
> |---|---|
> | Phase 1A, 10% of book | Thirds at 46,500 / 44,750 / 43,000 |
> | Phase 1B, 15% (locked) | 38,000-42,000 |
> | Catastrophic stop | 36,000, set before the first fill |
> | Compound stop | Two weekly closes below 40,800 and mechanical score below 12 |
> | Loss if a full 1A from 44,750 hits 36,000 | About 2.0% of book |
> 
> Waiting has a real cost. Spot is only 0.5% above the ladder, and BTC traded inside it as recently as 13:00 UTC today (46,511 on Binance) before a 1.6% jump. The missing export, more than price, is what blocks the first tranche.
> 
> ### Probability and EV
> 3-30 day horizon. The baseline for scores 11-14 is 30/35/22/13; the live downtrend moves six points from Rally to Retest (+4) and Bear (+2). The old bands (62,000-86,000) all sit above spot, so new ones were measured from current structure. They were lowered, not raised into a bounce.
> 
> 0.24 x 55,000 + 0.35 x 47,500 + 0.26 x 42,250 + 0.15 x 36,250 = **46,247.50, or -2.13% versus spot.** By scenario: Rally +3.93, Range +0.18, Retest -2.75, Bear -3.49 points. The Range midpoint is slightly above spot and the distance of the lower bands carries the sign, so this is **geometry-driven: a risk-adjusted number, not a directional forecast**. BTC rose 1.78% over the trailing two weeks, against the negative EV.
> 
> Range is where price most likely ends up, not how far it may travel. The likelier path extreme is lower, in the 32,000-44,000 Retest and Bear bands (41% combined). This does not claim the low is in.
> 
> The prior EV was -8.51% and BTC then fell 43.60%: right sign, but far too small. The negative streak is now 20 report dates with 9 of 19 completed intervals correct (47.4%), counted by hand by extending the prior audit. Contradicted in the majority, so EV remains a systematic bias, not a forecast. It is corroborative only and does not support the stance. The EV consistency check does not apply because the mechanical score is 14, one point below its line.
> 
> ### Discretion
> - **D1 = -1.0** (mechanical 14 to adjusted 13). Two independent factors: the unresolved cryptography question and shrinking stablecoin supply. It changes no unlock today. Falsifiers are listed in section 9.
> - **D2: not available.** Phase 1B is one gate short, but Phase 1A must be filled first.
> - **D4:** no cell deviates more than 10 points from baseline.
> - **Deep-Value Override: not applicable.** It needs a filled tranche and a mechanical score of 15.
> 
> | Date | Channel | Call | Size | Stop | Falsifier | Status |
> |---|---|---|---|---|---|---|
> | Sep 21 | D1 | 0 | 0% | none | n/a | closed, no position |
> | Sep 21 | D4 | 20/40/25/15, bands 62,000-86,000 | 0% | none | Sep 25 support, Sep 30 PCE | closed: price later fell far below every band |
> | Dec 20 | D1 | -1.0 | 0% | none | secp256k1 cleared, or stablecoins growing | live |
> 
> ### Exit and trim status
> No trigger can be confirmed as fired.
> - **Score drop of 6 or more; score 3 or less with a 40% gain:** no.
> - **Greed 75+ for seven days with weekly RSI above 70; MVRV-Z above 3:** no.
> - **ETF outflows of 3% of assets after a sustained inflow regime:** the outflow half is met (about 3.25% in December alone). The inflow half depends on when a position was opened, so it cannot be tested. If you held BTC through an inflow streak of five or more sessions, this rule calls for a 25% trim.
> - **Narrative break:** no, see above.
> 
> ### Bull and bear scorecard
> **Bull (6):** price below aggregate on-chain cost; weekly RSI 27.9; 20-day fear streak; spot absorption on three horizons; Dec 16 low above Dec 5 low; open interest 41.5% below its high.
> 
> **Bear (7):** unresolved cryptography; about $1.7B of ETF outflows in December; Fed at 4.00-4.25% with a 2.86% real yield; 31% below the 200-week average and under a falling 200-day; miner capitulation in progress; stablecoin supply shrinking; about a third of supply still in addresses with exposed keys.
> 
> Net: one point bearish. The balance is within one and EV is demoted, so no claim is made that a bottom is in.
> 
> ### Verdict and actions
> Adjusted 13/20, mechanical 14, four of nine gates, EV -2.13% (corroborative only), F&G 13. **Stance: wait, with Phase 1A prepared.** The accumulation reading is strong, and it is attached to a risk the framework cannot measure.
> 
> 1. Export the ledger now. It is what stands between an unlocked Phase 1A and a fillable one.
> 2. Do not buy at market. If the export shows BTC flat, re-run this report to activate the 43,000-47,000 ladder with the 36,000 stop.
> 3. Do not go beyond Phase 1A until a fifth gate lights.
> 4. If you self-custody BTC on addresses that have already spent, check your wallet provider's guidance on moving to a fresh address, and beware of scams posing as migration help.
> 5. Exit in full if a narrative-break condition is verified, whatever the score says.
> 6. Re-check after PCE on Dec 23.
> 
> > IF price trades into 43,000-47,000 with stops realigned, THEN Phase 1A fills in thirds.
> > IF BTC closes above 51,100, THEN the higher low is confirmed and the downtrend adjustment is reviewed; the ladder is not chased.
> > IF BTC closes below 40,800, THEN the base has failed and only the 38,000-42,000 zone matters, still subject to a fifth gate.
> 

**Primary action:** **WAIT_PREPARE_PHASE_1A** — Export the ledger. Phase 1A passes score and gates, but carried stops sit above spot and the book is unverified.

### Decision-support arguments

| Argument | Reading |
| --- | --- |
| Companion computation | Computed with the Java companion tool from the same snapshot. Channel B (51.7% below the one-year high, under a falling 200-day average). Legs: rally extension 2 (bounce 15.64%), daily momentum 0 (RSI 38.5), resistance 0 of 4, bear structure 2 of 3, sentiment 0 of 3. No penalty. Gates 6 of 9 (1, 2, 4, 6, 7, 8). No stall confirmation and the score is below 13, so no short unlocks. |
| Ev calibration | The prior EV was -8.51% and BTC then fell 43.60%: right sign, but far too small. The negative streak is now 20 report dates with 9 of 19 completed intervals correct (47.4%), counted by hand by extending the prior audit. Contradicted in the majority, so EV remains a systematic bias, not a forecast. It is corroborative only and does not support the stance. |
| Flow panel | Binance only, completed 4h bars through 2026-12-20T12:00Z. Spot CVD +$20.2M (24h), +$213.4M (3d), +$557.0M (7d). Futures CVD -$148.3M (24h), +$180.5M (3d), -$63.4M (7d). Open interest -3.06% (24h), +0.95% (3d). One provider family, context only. |
| Standalone fr obligation | OWED. Trigger: the primary FK score crossed the Phase 1A and 1B unlock lines. Fired 2026-12-20. Reports outstanding: 1. |
| Tier1 calendar | Next five US sessions: Dec 21, 22, 23, 24 (early close 13:00 ET) and 28; markets are shut Dec 25. One tier-1 release falls inside: November PCE, Wed Dec 23 08:30 ET, alongside the Q3 GDP estimate. After that: FOMC minutes Wed Dec 30 14:00 ET, payrolls Fri Jan 8 08:30 ET, CPI Wed Jan 13 08:30 ET. The January FOMC date was not verified. |

## 8. Companion framework and cross-validation

| Check | Status | Score / relationship | Reading |
| --- | --- | --- | --- |
| Companion framework | ✅ AVAILABLE | flying_rocket · 4/20 · 6 gates | Computed with the Java companion tool from the same snapshot. Channel B (51.7% below the one-year high, under a falling 200-day average). Legs: rally extension 2 (bounce 15.64%), daily momentum 0 (RSI 38.5), resistance 0 of 4, bear structure 2 of 3, sentiment 0 of 3. No penalty. Gates 6 of 9 (1, 2, 4, 6, 7, 8). No stall confirmation and the score is below 13, so no short unlocks. |
| Cross-validation | ✅ CONSISTENT | Structurally consistent (cap-bound; both >=12 unfalsifiable by construction) | Fallen Knives mechanical 14 against Flying Rocket 4 is the expected inverse. While BTC is more than 20% below its one-year high this check carries little evidential weight. A standalone Flying Rocket report is owed because the score crossed the 8 and 11 unlock lines (first report outstanding). |

## 9. Watchlist, events, falsifiers, and changes

### Watchlist

| Item | Status | Trigger |
| --- | --- | --- |
| Ledger export | ⚠️ EXPIRED | Run an export now. If BTC is flat, a new campaign can set coherent stops and the next report can authorise Phase 1A. |
| Tier-1 calendar | ✅ AVAILABLE | Next five US sessions: Dec 21, 22, 23, 24 (early close 13:00 ET) and 28; markets are shut Dec 25. One tier-1 release falls inside: November PCE, Wed Dec 23 08:30 ET, alongside the Q3 GDP estimate. After that: FOMC minutes Wed Dec 30 14:00 ET, payrolls Fri Jan 8 08:30 ET, CPI Wed Jan 13 08:30 ET. The January FOMC date was not verified. |
| PCE, Wed Dec 23 08:30 ET | ✅ AVAILABLE | A hot core print with higher real yields supports the Retest case. A soft print helps gate 9 but does not light it alone. |
| Options expiry, Fri Dec 25 08:00 UTC | ✅ AVAILABLE | Roughly $9.5-10B on Deribit, in thin holiday liquidity. Reported max pain near $64,000 is not a target. |
| secp256k1 status | ✅ AVAILABLE | Any official or peer-reviewed statement naming or clearing the curve. This outranks every other item. |
| Phase 1A ladder | ✅ AVAILABLE | 43,000-47,000, resting only, active only after stops are realigned. |
| Phase 1B fifth gate | ✅ AVAILABLE | Most likely from a hash-ribbon recovery (gate 5) or a new liquidation flush (gate 7). |

### Events

| Date / time | Event | Status | Impact |
| --- | --- | --- | --- |
| 2026-12-02 | US cryptography advisory | ✅ AVAILABLE | NSA, CISA and the White House cyber office: AI firms disclosed findings affecting some cryptography in use. The curve Bitcoin uses was not named. |
| 2026-12-05 | BTC panic low | ✅ AVAILABLE | 40,833 on Binance, three sessions after a 58,935 close; about $3.74B liquidated market-wide in 24 hours. |
| 2026-12-06 | Exchange re-addressing | ✅ AVAILABLE | Binance reported to have moved about 340.5K BTC to fresh addresses; Upbit and Coinbase also re-addressed. Distorts reserve and holder data. |
| 2026-12-09 | Fed hike | ✅ AVAILABLE | 25bp to 4.00-4.25%. |
| 2026-12-12 | Ruffing post | ✅ AVAILABLE | The maintainer of Bitcoin's signature library argued for leaving secp256k1 quickly; critics said he offered no evidence it is broken. |
| 2026-12-18 | ETF outflow streak ends | ✅ AVAILABLE | Dec 18 +$12.55M ended six straight outflow sessions (Dec 10-17). Dec 14-17 lost $914.9M; the week of Dec 7-11 took in about $571M. December to date is about -$1,706M, which is 3.25% of $52.51B in net assets. November lost a record $6.2B. The latest green streak is one session. |

### Falsifiers

| Claim | Condition | Status |
| --- | --- | --- |
| The 40,833 low holds and BTC is basing | A daily close below 42,500 by Jan 8 weakens it; a close below 40,800 ends it. | ✅ AVAILABLE |
| D1 = -1.0 is warranted | Retire it if an official or peer-reviewed source clears secp256k1, or if 30-day stablecoin supply growth turns positive. Re-argue by the third report from now. | ✅ AVAILABLE |
| The investment premise is intact | A verified private-key recovery from a public key, theft attributed to one, or an official statement that secp256k1 is practically breakable. Any of these fires the narrative-break exit. | ✅ AVAILABLE |

### Change log

| Field | Previous | Current | Reason |
| --- | --- | --- | --- |
| Spot | 83782 | 47254 | Down 43.6% in 90 days; low 40,833 on Dec 5. |
| Score.mechanical | 4 | 14 | Sentiment 0 to 4, momentum 0 to 4, valuation 3 to 5; capitulation 1 and holder 0 unchanged. |
| Score.adjusted | 4 | 13 | Includes D1 = -1.0. |
| Gates.passed | 3 | 1; 2; 3; 4 | Fear streak, weekly RSI and ETF outflows lit. |
| Phase 1A | LOCKED | UNLOCKED, not fillable yet | Score and gates pass; stop realignment owed. |
| Capitulation source | liquidations (carried) | ETF outflows (measured) | The stale credit was retired and replaced by a measured one. |
| Policy rate | 3.75-4.00 | 4.00-4.25 | Fed hike on Dec 9. |
| Position.status | DATA_LIMITED | EXPIRED | Same export, now 127 days old. |

## 10. Substitutions, source register, and provenance

### Asset substitutions

| Field | Original | Substitute | Reason |
| --- | --- | --- | --- |

### Sources

| ID | Name | Kind | As of | Retrieved | Note / link |
| --- | --- | --- | --- | --- | --- |
| CLF | Yahoo WTI front month | market quote | 2026-12-18T21:59:53Z | 2026-12-20T13:44:30Z | Last available<br>[Open source](https://query1.finance.yahoo.com/v8/finance/chart/CL%3DF?range=5d&interval=1d) |
| DJI | Yahoo Dow Jones | market quote | 2026-12-18T21:40:41Z | 2026-12-20T13:44:30Z | Last close<br>[Open source](https://query1.finance.yahoo.com/v8/finance/chart/%5EDJI?range=5d&interval=1d) |
| advisory | ComplexDiscovery on the NSA/CISA/White House statement | web search extract | 2026-12-02 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://complexdiscovery.com/nsa-cisa-and-the-white-house-cyber-office-say-ai-firms-disclosed-discoveries-affecting-some-cryptography-in-use/) |
| binance | Binance spot daily/weekly klines and settled funding | exchange API | 2026-12-20 | 2026-12-20T13:40:04Z | Funding: https://fapi.binance.com/fapi/v1/fundingRate?symbol=BTCUSDT&limit=200<br>[Open source](https://api.binance.com/api/v3/klines?symbol=BTCUSDT&interval=1d&limit=120) |
| binance_move | CryptoTimes on Binance cold-wallet re-addressing | web search extract | 2026-12-07 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.cryptotimes.io/2026/12/07/binance-moves-15-billion-in-bitcoin-to-cold-wallets-under-post-quantum-plan/) |
| cal_bls | BLS Employment Situation schedule | web search extract | 2026-12-20 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.bls.gov/schedule/news_release/empsit.htm) |
| cal_fed | Federal Reserve meeting calendar | web search extract | 2026-12-09 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.federalreserve.gov/monetarypolicy/fomccalendars.htm) |
| cal_pce | MLQ week-ahead: PCE and Q3 GDP Dec 23 | web search extract | 2026-12-18 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://mlq.ai/news/week-ahead-pce-inflation-q3-gdp-and-paychex-in-a-christmas-shortened-week/) |
| coinmetrics | Coin Metrics Community API | on-chain API | 2026-12-19 | 2026-12-20T13:40:04Z | MVRV, exchange supply and hash rate; recent days can be revised.<br>[Open source](https://community-api.coinmetrics.io/v4/timeseries/asset-metrics) |
| consortium | Bitcoin Magazine on Bitcoin Security Consortium: no public attack | web search extract | 2026-12 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://bitcoinmagazine.com/news/bitcoin-security-consortium-valsorda) |
| cpi | BLS CPI home | web search extract | 2026-12-10 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.bls.gov/cpi/) |
| cpi2 | StockTitan, November CPI year-on-year | web search extract | 2026-12-10 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.stocktitan.net/articles/november-2026-cpi-inflation-report) |
| drake | Unchained on Justin Drake claim | web search extract | 2026-12-03 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://unchainedcrypto.com/justin-drake-says-ai-found-an-attack-on-bitcoins-curve-tells-binance-to-migrate-asap/) |
| etf_aum | KuCoin flash citing SoSoValue, net assets and Dec 18 flow | web search extract | 2026-12-18 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.kucoin.com/news/flash/bitcoin-spot-etfs-see-12-55m-net-inflow-ending-six-day-outflow-streak) |
| etf_daily | TokenPost citing SoSoValue, Dec 18 ETF flow | web search extract | 2026-12-18 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.tokenpost.com/news/investing/78914) |
| etf_dec15 | TokenPost citing SoSoValue, Dec 15 ETF flow | web search extract | 2026-12-15 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.tokenpost.com/news/investing/76362) |
| etf_dec16 | TokenPost citing SoSoValue, Dec 16 ETF flow | web search extract | 2026-12-16 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.tokenpost.com/news/investing/77123) |
| etf_nov | The Block, record November outflow | web search extract | 2026-12-02 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.theblock.co/newsletters/the-daily/2026-12-02-bitcoin-etfs-record-6-2-billion-outflows-november-fidelity-hyperliquid-fund-trust-more-crypto-news-448336) |
| etf_week | Wisevoter, week of Dec 7-11 and December month-to-date | web search extract | 2026-12-11 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://wisevoter.com/world/us/2026/12/12/us-spot-bitcoin-etfs-weekly-inflows-december-2026) |
| fed | Advisor Perspectives, Fed decision Dec 9 | web search extract | 2026-12-09 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.advisorperspectives.com/dshort/updates/2026/12/09/feds-interest-rate-decision-december-9-2026) |
| hashribbon | Coineras Hash Ribbons tracker | web search extract | 2026-12-16 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://coineras.com/analytics/hash-ribbons) |
| jobs | BLS Employment Situation, November | web search extract | 2026-12-04 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.bls.gov/news.release/empsit.htm) |
| ledger | Newest ledger export | position ledger | 2026-08-15T09:30:02Z | 2026-12-20T13:50:49Z | holdings_as_of 2026-07-05; 127 days old at report time.<br>[Open source](exports/position-snapshot-2026-08-15_09-30-02-628Z.json) |
| liq_dec3 | CryptoBriefing citing CoinGlass, $2.64B in 24h | web search extract | 2026-12 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://cryptobriefing.com/crypto-liquidations-2-64-billion-coinglass/) |
| liq_now | TokenPost, 24h liquidations Dec 20 | web search extract | 2026-12-20 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://tokenpost.com/news/investing/79035) |
| liq_peak | KuCoin flash citing CoinGlass, $3.74B in 24h | web search extract | 2026-12-05 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.kucoin.com/news/flash/global-crypto-liquidations-exceed-3-74-billion-in-24-hours-rank-fifth-on-coinglass-history-list) |
| lth | NewsBTC citing Glassnode Week 49, long-term-holder supply | web search extract | 2026-12 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.newsbtc.com/bitcoin-news/bitcoin-long-term-holders-1-84-million-btc) |
| options | Blockchain Reporter on Dec 25 expiry | web search extract | 2026-12-13 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://blockchainreporter.net/bitcoin-options-expiry-december-25-max-pain/) |
| prior | Previous BTC Fallen Knives report | prior report | 2026-09-21T09:41:00Z | 2026-12-20T13:50:49Z | Historical evidence only.<br>[Open source](reports/btc_fallen_knives_20260921_0541.json) |
| realyield | Dave Weisberger Substack quoting FRED DFII10 | web search extract | 2026-12-17 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://daveweisberger.substack.com/p/if-the-10-year-yield-falls-below) |
| ruffing | Bitcoin.com News on Tim Ruffing and critics | web search extract | 2026-12-12 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://news.bitcoin.com/featured/bitcoin-cryptographer-urges-secp256k1-exit-as-critics-demand-proof/) |
| sentiment | Alternative.me Fear & Greed (pinned provider) | sentiment API | 2026-12-20 | 2026-12-20T13:40:04Z | Daily series<br>[Open source](https://api.alternative.me/fng/?limit=40) |
| snapshot | Java numeric snapshot (CoinGecko, Binance, Coinbase, Yahoo, Alternative.me, Coin Metrics, Deribit, DefiLlama) | computed live snapshot | 2026-12-20T13:38:14.427Z | 2026-12-20T13:38:14.427Z | Stored in gitignored data/runs. Weekly and daily candles from Yahoo; spot panel venue-timestamped.<br>[Open source](data/runs/20261220-1338-727b0dc3/snapshot.json) |
| vaneck | VanEck Mid-December 2026 Bitcoin ChainCheck | web search extract | 2026-12-17 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://www.vaneck.com/us/en/blogs/digital-assets/vaneck-mid-december-2026-bitcoin-chaincheck/) |
| venturebeat | VentureBeat on the NSA advisory and expert inference | web search extract | 2026-12 | 2026-12-20T13:43:40Z | Read through web-search extracts; the page itself was not opened.<br>[Open source](https://venturebeat.com/security/nsa-cites-ai-discoveries-in-encryption-warning-as-a-cryptographer-says-the-threat-may-not-require-quantum-computers) |
| zones | Jun 13 report naming the $48-53K and <$48K zones | prior report | 2026-06-13 | 2026-12-20T13:50:49Z | Historical evidence only.<br>[Open source](reports/btc_fallen_knives_20260613_1030.md) |

### Report timestamps

| Timestamp | Value |
| --- | --- |
| Data as of | 2026-12-20T13:38:14.427Z |
| Generated at | 2026-12-20T13:50:49Z |
| Report at | 2026-12-20T13:50:00Z |
| Timezone | America/New_York |

### Run provenance

| Field | Value |
| --- | --- |
| Report ID | btc_fallen_knives_20261220_0850 |
| Report filename | btc_fallen_knives_20261220_0850.json |
| Run ID | 20261220-1338-727b0dc3 |
| Snapshot ID | sha256:727b0dc338cd3b7d7e5a3b0470bdc1133b20684178b0e526fe087ce9570afeba |
| Prior report | btc_fallen_knives_20260921_0541 |
| Prior report hash | 9159e14ec71b527f907e870a5765f9ea82aa89b84c0781520d1c3e6a05457261 |

#### Tool hashes

| Tool | Hash |
| --- | --- |
| compute | sha256:a79ebb055145873293e1dc430bafe940879de8f12f271bac03c8fa1a5187be4c |
| launcher | sha256:d76783ffa0bf1ced47afce55473cdb9650d00f231c6f854d0e566817b15d3228 |
| reporting_emitter | sha256:4e7b6095895787e5e8d4bd8326018a783ced09d99148535c94e7521695698715 |
| snapshot | sha256:a6366d932179156206b4a9dcc0432b4dd20b118f8a71c9d21ec12b495f35c211 |

## 11. Phase registry and canonical tags

| Phase | Decision | Canonical tag | Instrument class |
| --- | --- | --- | --- |
| 1A | • STAND_DOWN | FK-P1A-BTC-20261220-0850 | crypto |
| 1B | 🔒 LOCKED | FK-P1B-BTC-20261220-0850 | crypto |
| 2 | 🔒 LOCKED | FK-P2-BTC-20261220-0850 | crypto |
| 3 | 🔒 LOCKED | FK-P3-BTC-20261220-0850 | crypto |

**Registry:** report-phase-registry/2 · ✅ REGISTERED · instrument class crypto
**Active tags:** None
**Reserved tags:** FK-P1A-BTC-20261220-0850, FK-P1B-BTC-20261220-0850, FK-P2-BTC-20261220-0850, FK-P3-BTC-20261220-0850

## 12. Canonical machine payload

The following block is preserved exactly for deterministic linting and machine consumers; the sections above are the human reading view.

```json machine
{"change_log":[{"current":"47254","field":"spot","previous":"83782","reason":"Down 43.6% in 90 days; low 40,833 on Dec 5."},{"current":14,"field":"score.mechanical","previous":4,"reason":"Sentiment 0 to 4, momentum 0 to 4, valuation 3 to 5; capitulation 1 and holder 0 unchanged."},{"current":13,"field":"score.adjusted","previous":4,"reason":"Includes D1 = -1.0."},{"current":[1,2,3,4],"field":"gates.passed","previous":[3],"reason":"Fear streak, weekly RSI and ETF outflows lit."},{"current":"UNLOCKED, not fillable yet","field":"phase_1A","previous":"LOCKED","reason":"Score and gates pass; stop realignment owed."},{"current":"ETF outflows (measured)","field":"capitulation source","previous":"liquidations (carried)","reason":"The stale credit was retired and replaced by a measured one."},{"current":"4.00-4.25","field":"policy_rate","previous":"3.75-4.00","reason":"Fed hike on Dec 9."},{"current":"EXPIRED","field":"position.status","previous":"DATA_LIMITED","reason":"Same export, now 127 days old."}],"companion_framework":{"framework":"flying_rocket","gates":6,"rationale":"Computed with the Java companion tool from the same snapshot. Channel B (51.7% below the one-year high, under a falling 200-day average). Legs: rally extension 2 (bounce 15.64%), daily momentum 0 (RSI 38.5), resistance 0 of 4, bear structure 2 of 3, sentiment 0 of 3. No penalty. Gates 6 of 9 (1, 2, 4, 6, 7, 8). No stall confirmation and the score is below 13, so no short unlocks.","score":4,"status":"AVAILABLE"},"cross_validation":{"rationale":"Fallen Knives mechanical 14 against Flying Rocket 4 is the expected inverse. While BTC is more than 20% below its one-year high this check carries little evidential weight. A standalone Flying Rocket report is owed because the score crossed the 8 and 11 unlock lines (first report outstanding).","relationship":"Structurally consistent (cap-bound; both >=12 unfalsifiable by construction)","status":"CONSISTENT"},"data_gaps":[{"field":"position_ledger","impact":"The newest export is 127 days old, so it is EXPIRED under CLAUDE.md Rule 8 even though the tool labels it FRESH under its event-driven policy. Custody is also UNEXPLAINED. No holding, cost, profit or cash figure is stated.","source_ids":["ledger"],"status":"EXPIRED"},{"field":"etf_daily_table","impact":"Farside and SoSoValue were blocked in this session. Flows come from news reports citing SoSoValue, so the exact trailing-month total and YTD are missing. The 2% test passes on December alone.","source_ids":["etf_daily","etf_aum"],"status":"DATA_LIMITED"},{"field":"true_LTH_30d","impact":"No direct 30-day long-term-holder series. Reported declines are distorted by re-addressing. Gate 8 stays dark.","source_ids":["lth"],"status":"DATA_LIMITED"},{"field":"liquidation_distribution","impact":"No full 90-day series. Today is judged outside the top decile from larger reported prints, not from a computed percentile.","source_ids":["liq_now"],"status":"DATA_LIMITED"},{"field":"primary_cryptography_sources","impact":"NSA, Delving Bitcoin and lab statements were read only through search extracts and secondary coverage.","source_ids":["advisory","ruffing"],"status":"DATA_LIMITED"},{"field":"macro_series","impact":"FRED real yield, HY OAS, NFCI and net liquidity failed to load. No current 2-year yield was found.","source_ids":["realyield"],"status":"DATA_LIMITED"}],"deployment":{"deployed_pct":"0","dry_pct":"100","throttle_released":false,"tranches":[{"channel":null,"deployed":false,"entry_price":null,"pct":"10","phase":"1A","prior_stop":null,"prior_time_stop":null,"rationale":"UNLOCKED on score (13 vs 8) and gates (4 vs 3; 4 [V] vs 2). No fill authorised yet: spot is above the new 43,000-47,000 ladder, and the carried stops (50,000 and 55,000) sit above spot, so a fill would have no valid stop. Binding constraint: stop realignment, which needs a fresh ledger export.","state":"DRY","stop":null,"tag":"FK-P1A-BTC-20261220-0850","time_stop":null},{"channel":null,"deployed":false,"entry_price":null,"pct":"15","phase":"1B","prior_stop":null,"prior_time_stop":null,"rationale":"Score met (13 vs 11). One gate short (4 vs 5), and Phase 1A is not filled. The conviction path is unavailable for the same reason. Prospective zone 38,000-42,000.","state":"LOCKED","stop":null,"tag":"FK-P1B-BTC-20261220-0850","time_stop":null},{"channel":null,"deployed":false,"entry_price":null,"pct":"30","phase":"2","prior_stop":null,"prior_time_stop":null,"rationale":"Two score points short (13 vs 15) and two gates short (4 vs 6). No zone named.","state":"LOCKED","stop":null,"tag":"FK-P2-BTC-20261220-0850","time_stop":null},{"channel":null,"deployed":false,"entry_price":null,"pct":"45","phase":"3","prior_stop":null,"prior_time_stop":null,"rationale":"Three mechanical points short (14 vs 17) and three gates short (4 vs 7). No zone named.","state":"LOCKED","stop":null,"tag":"FK-P3-BTC-20261220-0850","time_stop":null}]},"ev":{"arithmetic_status":"CHECKED","note":"3-30 day horizon. The baseline for scores 11-14 is 30/35/22/13; the live downtrend moves six points from Rally to Retest (+4) and Bear (+2). The old bands (62,000-86,000) all sit above spot, so new ones were measured from current structure. They were lowered, not raised into a bounce.","probability_sum":1,"scenarios":[{"high":"59000","low":"51000","mid":"55000","name":"Rally","probability":0.24,"rationale":"A close above 51,100 confirms the higher low and opens the early-December gap towards 59,000."},{"high":"51000","low":"44000","mid":"47500","name":"Range","probability":0.35,"rationale":"Base-building between the mid-December closes and the Dec 9 high while the cryptography question stays open."},{"high":"44000","low":"40500","mid":"42250","name":"Retest","probability":0.26,"rationale":"A return to the Dec 5 low on thin holiday liquidity or renewed ETF selling."},{"high":"40500","low":"32000","mid":"36250","name":"Bear","probability":0.15,"rationale":"The panic low breaks, most plausibly on confirmation that secp256k1 is affected or on forced selling."}],"stated_ev":"46247.5","vs_spot_pct":"-2.1300"},"events":[{"as_of":"2026-12-02","impact":"NSA, CISA and the White House cyber office: AI firms disclosed findings affecting some cryptography in use. The curve Bitcoin uses was not named.","name":"US cryptography advisory","status":"AVAILABLE"},{"as_of":"2026-12-05","impact":"40,833 on Binance, three sessions after a 58,935 close; about $3.74B liquidated market-wide in 24 hours.","name":"BTC panic low","status":"AVAILABLE"},{"as_of":"2026-12-06","impact":"Binance reported to have moved about 340.5K BTC to fresh addresses; Upbit and Coinbase also re-addressed. Distorts reserve and holder data.","name":"Exchange re-addressing","status":"AVAILABLE"},{"as_of":"2026-12-09","impact":"25bp to 4.00-4.25%.","name":"Fed hike","status":"AVAILABLE"},{"as_of":"2026-12-12","impact":"The maintainer of Bitcoin's signature library argued for leaving secp256k1 quickly; critics said he offered no evidence it is broken.","name":"Ruffing post","status":"AVAILABLE"},{"as_of":"2026-12-18","impact":"Dec 18 +$12.55M ended six straight outflow sessions (Dec 10-17). Dec 14-17 lost $914.9M; the week of Dec 7-11 took in about $571M. December to date is about -$1,706M, which is 3.25% of $52.51B in net assets. November lost a record $6.2B. The latest green streak is one session.","name":"ETF outflow streak ends","status":"AVAILABLE"}],"evidence":{"correlation":{"as_of":"2026-12-18","confidence":"HIGH","rationale":"Computed from aligned session closes. Below 0.7, so no gate surcharge.","source_ids":["binance","snapshot"],"status":"AVAILABLE","unit":"Pearson, 30 daily log returns vs S&P 500","value":"0.50"},"cpi":{"as_of":"2026-12-10","confidence":"MEDIUM","rationale":"Monthly headline -0.1%.","source_ids":["cpi","cpi2"],"status":"AVAILABLE","unit":"percent YoY, November","value":"3.7 headline / 2.9 core"},"crypto_premise":{"as_of":"2026-12-20","confidence":"MEDIUM","rationale":"US agencies said on Dec 2 that AI firms privately disclosed findings affecting some cryptography in use, with no immediate and widespread threat. They did not name secp256k1. No public attack on it has been shown and no theft traced to one was found.","source_ids":["advisory","venturebeat","drake","ruffing","consortium"],"status":"AVAILABLE","unit":"qualitative","value":"UNRESOLVED"},"etf_flows":{"as_of":"2026-12-18","confidence":"MEDIUM","rationale":"Dec 18 +$12.55M ended six straight outflow sessions (Dec 10-17). Dec 14-17 lost $914.9M; the week of Dec 7-11 took in about $571M. December to date is about -$1,706M, which is 3.25% of $52.51B in net assets. November lost a record $6.2B. The latest green streak is one session. The exact trailing-month total was not obtainable, but every session from Nov 19 to Dec 1 was an outflow, so it is larger than the December figure.","source_ids":["etf_daily","etf_dec15","etf_dec16","etf_aum","etf_week","etf_nov"],"status":"AVAILABLE","unit":"USD millions, Dec 1-18","value":"-1706.3"},"exchange_reserves":{"as_of":"2026-12-19","confidence":"LOW","rationale":"NOT CREDITED. Labelled reserves rose 2.4% from Nov 19 to Dec 6, then fell 391K BTC, mostly on Dec 9-12 and Dec 18. Binance alone is reported to have moved about 340.5K BTC to fresh addresses on Dec 6, and Upbit and Coinbase were also re-addressing. This is most likely lost labels, not withdrawals; the dates lag by days, so it is an inference.","source_ids":["coinmetrics","binance_move"],"status":"AVAILABLE","unit":"percent, 30-day change in labelled exchange BTC","value":"-11.99"},"funding":{"as_of":"2026-12-20T08:00:00Z","confidence":"HIGH","rationale":"Positive for six straight settlements. A three-interval negative run did occur on Dec 7-8 and has since reset. The fetch tool reported a longest negative run of zero, which the raw settlements contradict.","source_ids":["binance"],"status":"AVAILABLE","unit":"percent per 8h, latest settlement","value":"0.0083"},"hash_ribbon":{"as_of":"2026-12-19","confidence":"MEDIUM","rationale":"The 30-day average is below the 60-day: miner capitulation is in progress and no buy signal has printed. A separate tracker agrees on the state.","source_ids":["coinmetrics","hashribbon"],"status":"AVAILABLE","unit":"EH/s, 30-day / 60-day average","value":"972.8 / 991.3"},"holder":{"as_of":"2026-12-19","confidence":"LOW","rationale":"Neither half can be credited. Long-term-holder supply is reported down about 344K BTC in five days, and reserves are contaminated by re-addressing. Both are distorted by coins moving between an owner's own addresses.","source_ids":["lth","coinmetrics","binance_move","vaneck"],"status":"AVAILABLE","unit":"leg credit","value":"0"},"liquidations":{"as_of":"2026-12-20","confidence":"MEDIUM","rationale":"Quiet. Larger 24h prints inside the last 90 days include $3.74B (Dec 5), $2.64B (early December), about $729M (mid-December) and $385M (Dec 19), plus several undated reports of $336-503M. Today is very unlikely to be a top-decile day. The credit carried from August is retired.","source_ids":["liq_now","liq_peak","liq_dec3"],"status":"AVAILABLE","unit":"USD millions, market-wide 24h","value":"131"},"payrolls":{"as_of":"2026-12-04","confidence":"MEDIUM","rationale":"Unemployment rate 4.0%.","source_ids":["jobs"],"status":"AVAILABLE","unit":"thousand, November","value":"-6"},"policy_rate":{"as_of":"2026-12-09","confidence":"MEDIUM","rationale":"Raised 25bp, the second hike in three months.","source_ids":["fed"],"status":"AVAILABLE","unit":"percent target range","value":"4.00-4.25"},"real_yield":{"as_of":"2026-12-17","confidence":"LOW","rationale":"Secondary quote of FRED; the FRED endpoint failed.","source_ids":["realyield"],"status":"AVAILABLE","unit":"percent, 10-year TIPS","value":"2.86"},"sentiment":{"as_of":"2026-12-20","confidence":"HIGH","rationale":"Daily 10 / 12 / 13. Twenty consecutive daily prints at or below 15 (Dec 1-20).","source_ids":["sentiment","snapshot"],"status":"AVAILABLE","unit":"F&G three-day average","value":"11.67"},"spot":{"as_of":"2026-12-20T13:38:14.427Z","confidence":"HIGH","rationale":"Three-source synchronized median.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"47254"},"valuation":{"as_of":"2026-12-19","confidence":"MEDIUM","rationale":"MVRV ratio 0.946, so price is below aggregate on-chain cost (about $49.8K, derived). Mass re-addressing marks old coins to current prices and lowers realized cap, which pushes MVRV up. That bias works against this reading, not for it.","source_ids":["coinmetrics","snapshot"],"status":"AVAILABLE","unit":"reconstructed MVRV-Z","value":"-0.087"},"weekly_rsi":{"as_of":"week starting 2026-12-07","confidence":"HIGH","rationale":"260 completed Yahoo weekly closes (Monday 00:00 UTC boundary); 27.95 with the live week included.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"Wilder RSI-14","value":"27.93"}},"falsifiers":[{"claim":"The 40,833 low holds and BTC is basing","condition":"A daily close below 42,500 by Jan 8 weakens it; a close below 40,800 ends it.","status":"AVAILABLE"},{"claim":"D1 = -1.0 is warranted","condition":"Retire it if an official or peer-reviewed source clears secp256k1, or if 30-day stablecoin supply growth turns positive. Re-argue by the third report from now.","status":"AVAILABLE"},{"claim":"The investment premise is intact","condition":"A verified private-key recovery from a public key, theft attributed to one, or an official statement that secp256k1 is practically breakable. Any of these fires the narrative-break exit.","status":"AVAILABLE"}],"gates":{"active":9,"measurement_basis":{"1":"LIT [V]: 20 consecutive daily F&G prints at or below 15; seven needed.","2":"LIT [V]: weekly RSI 27.93, below 30.","3":"LIT [V]: MVRV-Z -0.087, below 1.","4":"LIT [V]: December-to-date outflow alone is about 3.25% of assets; 2% needed.","5":"DARK [T]: 30-day hash rate 972.8 EH/s is below the 60-day 991.3. Relights when the 30-day crosses back above.","6":"DARK [T]: spot is 31.11% below the 200-week average of 68,593. Relights above about 63,106.","7":"DARK [V]: $131M of liquidations today. The $3.74B flush was on Dec 5 and is no longer current. Relights on a new top-decile day.","8":"DARK [V]: holder data distorted by re-addressing. Relights on an entity-adjusted 30-day rise in long-term-holder supply.","9":"DARK [T]: Fed hiked on Dec 9, real yield 2.86%, dollar index 106.29. Relights on an actual easing in rates, or an official statement clearing secp256k1.","correlation":"0.50, below 0.7. No surcharge."},"na":[],"passed":[1,2,3,4],"thresholds":{"p1a":3,"p1b":5,"p2":6,"p3":7}},"identity":{"asset":"BTC","date":"2026-12-20","filename":"btc_fallen_knives_20261220_0850.json","framework":"fallen_knives","local_time":"08:50","timezone":"America/New_York"},"market":{"ath":{"as_of":"2025-10-06","note":"CoinGecko all-time high.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"126080"},"drawdown_pct":{"as_of":"2026-12-20T13:38:14.427Z","note":"Versus all-time high.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"62.52"},"metrics":{"adr5":{"as_of":"2026-12-19","note":"Binance, five full UTC sessions Dec 15-19. The snapshot figure of 2,095.91 included the partial Dec 20 session and was replaced.","source_ids":["binance"],"status":"AVAILABLE","unit":"USD","value":"2407.53"},"brent":{"as_of":"2026-12-18","note":"Brent front month; five-session change +3.57%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"87.8"},"coinbase_premium":{"as_of":"2026-12-19","note":"Coinbase versus Binance daily close.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"0.007"},"dow":{"as_of":"2026-12-18","note":"Last close.","source_ids":["DJI"],"status":"AVAILABLE","unit":"index","value":"49574.63"},"dry_powder_yield":{"as_of":"2026-12-18","note":"13-week T-bill discount rate; the cost of idle cash, not a stablecoin yield.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent annualized","value":"4.29"},"dvol":{"as_of":"2026-12-20T13:38:14.427Z","note":"Deribit implied-volatility index. Context only.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"69.4"},"dxy":{"as_of":"2026-12-18","note":"US Dollar Index; five-session change +0.74%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"106.29"},"futures_cvd_24h":{"as_of":"2026-12-20T12:00:00.000Z","note":"Binance only, completed 4h bars.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"-148260713.63"},"futures_cvd_3d":{"as_of":"2026-12-20T12:00:00.000Z","note":"Binance only, completed 4h bars.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"180458747.52"},"gold":{"as_of":"2026-12-18","note":"COMEX front month; five-session change -1.76%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"3677.9"},"low_cycle":{"as_of":"2026-12-05","note":"Binance low of the decline; the retest low was 42,507 on Dec 16.","source_ids":["binance"],"status":"AVAILABLE","unit":"USD","value":"40832.87"},"ma200":{"as_of":"2026-12-20T13:38:14.427Z","note":"200-day average, falling 3.76% over 20 sessions.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"68814.19"},"ma50":{"as_of":"2026-12-20T13:38:14.427Z","note":"50-day average, below the 200-day.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"59613.66"},"move":{"as_of":"2026-12-18","note":"Bond volatility; five-session change -0.63%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"87.04"},"nasdaq_composite":{"as_of":"2026-12-18","note":"Nasdaq Composite; five-session change +5.51%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"24888.18"},"oi_vs_90d_high":{"as_of":"2026-12-19","note":"Binance futures open interest versus its 90-day high. Context only.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"-41.518"},"rv30":{"as_of":"2026-12-20T13:38:14.427Z","note":"30-day realized volatility, 99th percentile of two years. Context only.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent annualized","value":"85.59"},"skew":{"as_of":"2026-12-20T13:38:14.427Z","note":"10% OTM put minus call, Jan 8 expiry; positive means downside hedges cost more. Context only.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"vol points","value":"7.11"},"sma200w":{"as_of":"2026-12-20T13:38:14.427Z","note":"200-week average; spot is 31.11% below it.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"68593.06"},"spot_cvd_24h":{"as_of":"2026-12-20T12:00:00.000Z","note":"Binance only, completed 4h bars.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"20243014.17"},"spot_cvd_3d":{"as_of":"2026-12-20T12:00:00.000Z","note":"Binance only, completed 4h bars.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"213446178.32"},"spx":{"as_of":"2026-12-18","note":"S&P 500; five-session change +3.33%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"7301.33"},"stablecoin_supply":{"as_of":"2026-12-20","note":"DefiLlama; -2.79% over 30 days and -7.26% over 90 days.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"170004118121"},"us10y":{"as_of":"2026-12-18","note":"US 10-year nominal yield; five-session change +1.97%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"percent","value":"4.98"},"vix":{"as_of":"2026-12-18","note":"VIX; five-session change -25.20%.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"index","value":"17.39"},"wti":{"as_of":"2026-12-18","note":"Front month.","source_ids":["CLF"],"status":"AVAILABLE","unit":"USD","value":"80.69"}},"reconciliation":{"method":"Median of three synchronized independent sources","note":"Spread 0.084% is genuine simultaneous dispersion and far below 0.5%, so EV is not recomputed at the extremes. Yahoo (frozen bar) and Kraken (no venue timestamp) are excluded but agree within 0.02%.","quotes":[{"as_of":"2026-12-20T13:37:40+00:00","instrument":"CoinGecko bitcoin","source_ids":["snapshot"],"state":"LIVE","status":"AVAILABLE","value":"47254"},{"as_of":"2026-12-20T13:38:05.011000+00:00","instrument":"Binance BTCUSDT","source_ids":["snapshot"],"state":"LIVE","status":"AVAILABLE","value":"47292.21"},{"as_of":"2026-12-20T13:38:04.486000+00:00","instrument":"Coinbase BTC-USD","source_ids":["snapshot"],"state":"LIVE","status":"AVAILABLE","value":"47252.46"},{"as_of":null,"instrument":"Yahoo BTC-USD BTC-USD","note":"frozen bar close — never enters the median","source_ids":["snapshot"],"state":"EXCLUDED","status":"DATA_LIMITED","value":"47250.33"},{"as_of":null,"instrument":"Kraken XBTUSD","note":"EXCLUDED — quote freshness is unknown (timestamp and recognized timestamp kind are required)","source_ids":["snapshot"],"state":"EXCLUDED","status":"DATA_LIMITED","value":"47249.1"}],"spread_pct":"0.084","status":"AVAILABLE"},"regime":{"active_downtrend":true,"bounce_age_sessions":15,"bounce_pct":15.64,"gap_narrowed_20":false,"gap_now_pct":13.37,"insufficient":null,"label":"Downtrend below a falling 200-day average, stabilising above a panic low","low_40s":40863.93,"ma200":68814.19,"ma200_falling":true,"ma200_slope20_pct":-3.76,"ma50":59613.66,"ma50_below_ma200":true,"price_below_ma200":true,"rsi14":38.53,"rsi14_confidence":"ok","sessions_low_to_high":4,"structure_b":false,"trend_residual":"YES (bearish): below the 50-day, 200-day and 200-week averages. The Dec 16 low (42,507) sits above the Dec 5 low (40,833), but that higher low is unconfirmed until price closes above the 51,100 swing high.","within_3pct_of_ma200":false,"within_3pct_of_ma50_from_below":false},"spot":{"as_of":"2026-12-20T13:38:14.427Z","note":"Median of CoinGecko 47,254, Binance 47,292.21 and Coinbase 47,252.46, all venue-timestamped within two minutes of each other.","source_ids":["snapshot"],"status":"AVAILABLE","unit":"USD","value":"47254"}},"narrative":{"arguments":{"companion_computation":"Computed with the Java companion tool from the same snapshot. Channel B (51.7% below the one-year high, under a falling 200-day average). Legs: rally extension 2 (bounce 15.64%), daily momentum 0 (RSI 38.5), resistance 0 of 4, bear structure 2 of 3, sentiment 0 of 3. No penalty. Gates 6 of 9 (1, 2, 4, 6, 7, 8). No stall confirmation and the score is below 13, so no short unlocks.","ev_calibration":"The prior EV was -8.51% and BTC then fell 43.60%: right sign, but far too small. The negative streak is now 20 report dates with 9 of 19 completed intervals correct (47.4%), counted by hand by extending the prior audit. Contradicted in the majority, so EV remains a systematic bias, not a forecast. It is corroborative only and does not support the stance.","flow_panel":"Binance only, completed 4h bars through 2026-12-20T12:00Z. Spot CVD +$20.2M (24h), +$213.4M (3d), +$557.0M (7d). Futures CVD -$148.3M (24h), +$180.5M (3d), -$63.4M (7d). Open interest -3.06% (24h), +0.95% (3d). One provider family, context only.","standalone_fr_obligation":"OWED. Trigger: the primary FK score crossed the Phase 1A and 1B unlock lines. Fired 2026-12-20. Reports outstanding: 1.","stop_migration_ledger":["No migration. Realignment owed: catastrophic 50,000 to 36,000 and compound price line 55,000 to 40,800, both away from price."],"tier1_calendar":"Next five US sessions: Dec 21, 22, 23, 24 (early close 13:00 ET) and 28; markets are shut Dec 25. One tier-1 release falls inside: November PCE, Wed Dec 23 08:30 ET, alongside the Q3 GDP estimate. After that: FOMC minutes Wed Dec 30 14:00 ET, payrolls Fri Jan 8 08:30 ET, CPI Wed Jan 13 08:30 ET. The January FOMC date was not verified."},"bear_case":"The security of Bitcoin's signature curve is in question and unresolved, ETFs lost about $1.7B in December, the Fed is hiking, and price is 31% below its 200-week average.","bull_case":"Below aggregate on-chain cost, weekly RSI under 28, 20 days of extreme fear, steady spot absorption above the Dec 5 low, and much less leverage.","primary_action":{"rationale":"Export the ledger. Phase 1A passes score and gates, but carried stops sit above spot and the book is unverified.","status":"AVAILABLE","value":"WAIT_PREPARE_PHASE_1A"},"rationale":"### Analyst read\nBTC is cheap, washed out and possibly impaired, and the rubric only sees the first two. It fell from a 58,935 close to a 40,833 low in three sessions after US agencies said AI firms had found weaknesses in some deployed cryptography. Buyers have since absorbed a second sell-off above that low. Price is below the average on-chain cost of all coins, weekly RSI is under 28, and fear has been extreme for 20 straight days. On those measures this is the setup the framework was built to buy.\n\nThe difference this time is the cause. Earlier washouts in this series were about leverage, rates or flows. This one is about whether the signature scheme that defines ownership is sound. Public evidence says no attack on secp256k1 has been shown. Credible people close to the code still want to leave it quickly, and the underlying findings are not public. That question is close to binary, and no leg or gate measures it.\n\nMy view: a base is more likely than a collapse (59% for Range or Rally against 15% for Bear), and a small, laddered first tranche is reasonable once it can carry a valid stop. Anything larger should wait for evidence about the curve.\n\n### What the rubric misses\n- **Bearish: the premise.** Valuation earns 5 of 5 by assuming BTC returns to its cost basis. That assumes ownership stays secure.\n- **Bearish: dollar liquidity.** Stablecoin supply is down 2.79% in 30 days and 7.26% in 90.\n- **Bullish: absorption.** Binance spot buying was net positive over 24 hours (+$20.2M), three days (+$213.4M) and seven days (+$557.0M) while price slipped 2.8% on the week. This is one venue and counts as one factor.\n- **Bullish: leverage is out.** Binance open interest is 41.5% below its 90-day high.\n\n### Data traps this month\nTwo widely quoted readings are not usable:\n- **Exchange reserves down 12%.** This would have added 1.5 points and lifted the mechanical score to 16, past the Phase 2 line. Labelled balances were rising until exchanges began moving coins to new addresses. It gets zero.\n- **Long-term holders dumping.** The reported 344K BTC drop overlaps the same re-addressing. It is not counted as selling or as accumulation.\n\n### Narrative-break check\n**Not fired.** The trigger is a critical security breach. What exists is an advisory that does not name the curve, unpublished claims, and calls to migrate. It fires on a verified key recovery, a theft attributed to one, or an official statement that secp256k1 is practically breakable. In that case the rule is to exit 100%.\n\n### Why Phase 1A is unlocked but not fillable\n1. **Score and gates pass.** Adjusted 13 against 8; four gates, all value gates, against three.\n2. **Price is above the ladder.** Every zone carried from the last report (54,000-61,000) is above spot. The new ladder is 43,000-47,000, and spot is 47,254.\n3. **There is no valid stop.** The carried levels, 50,000 and 55,000, are above spot. Moving them down is allowed only as the first calibration of a new campaign, and that needs proof the book is flat. The $48-53K and below-$48K zones were named in June, which could support re-anchoring the 50,000 floor alone, but not the 55,000 line.\n\nA fresh ledger export resolves the third point. If it shows BTC flat, the proposed plan is below. If it shows a holding, the stop question must be answered for that holding first.\n\n| Step | Proposed setting |\n|---|---|\n| Phase 1A, 10% of book | Thirds at 46,500 / 44,750 / 43,000 |\n| Phase 1B, 15% (locked) | 38,000-42,000 |\n| Catastrophic stop | 36,000, set before the first fill |\n| Compound stop | Two weekly closes below 40,800 and mechanical score below 12 |\n| Loss if a full 1A from 44,750 hits 36,000 | About 2.0% of book |\n\nWaiting has a real cost. Spot is only 0.5% above the ladder, and BTC traded inside it as recently as 13:00 UTC today (46,511 on Binance) before a 1.6% jump. The missing export, more than price, is what blocks the first tranche.\n\n### Probability and EV\n3-30 day horizon. The baseline for scores 11-14 is 30/35/22/13; the live downtrend moves six points from Rally to Retest (+4) and Bear (+2). The old bands (62,000-86,000) all sit above spot, so new ones were measured from current structure. They were lowered, not raised into a bounce.\n\n0.24 x 55,000 + 0.35 x 47,500 + 0.26 x 42,250 + 0.15 x 36,250 = **46,247.50, or -2.13% versus spot.** By scenario: Rally +3.93, Range +0.18, Retest -2.75, Bear -3.49 points. The Range midpoint is slightly above spot and the distance of the lower bands carries the sign, so this is **geometry-driven: a risk-adjusted number, not a directional forecast**. BTC rose 1.78% over the trailing two weeks, against the negative EV.\n\nRange is where price most likely ends up, not how far it may travel. The likelier path extreme is lower, in the 32,000-44,000 Retest and Bear bands (41% combined). This does not claim the low is in.\n\nThe prior EV was -8.51% and BTC then fell 43.60%: right sign, but far too small. The negative streak is now 20 report dates with 9 of 19 completed intervals correct (47.4%), counted by hand by extending the prior audit. Contradicted in the majority, so EV remains a systematic bias, not a forecast. It is corroborative only and does not support the stance. The EV consistency check does not apply because the mechanical score is 14, one point below its line.\n\n### Discretion\n- **D1 = -1.0** (mechanical 14 to adjusted 13). Two independent factors: the unresolved cryptography question and shrinking stablecoin supply. It changes no unlock today. Falsifiers are listed in section 9.\n- **D2: not available.** Phase 1B is one gate short, but Phase 1A must be filled first.\n- **D4:** no cell deviates more than 10 points from baseline.\n- **Deep-Value Override: not applicable.** It needs a filled tranche and a mechanical score of 15.\n\n| Date | Channel | Call | Size | Stop | Falsifier | Status |\n|---|---|---|---|---|---|---|\n| Sep 21 | D1 | 0 | 0% | none | n/a | closed, no position |\n| Sep 21 | D4 | 20/40/25/15, bands 62,000-86,000 | 0% | none | Sep 25 support, Sep 30 PCE | closed: price later fell far below every band |\n| Dec 20 | D1 | -1.0 | 0% | none | secp256k1 cleared, or stablecoins growing | live |\n\n### Exit and trim status\nNo trigger can be confirmed as fired.\n- **Score drop of 6 or more; score 3 or less with a 40% gain:** no.\n- **Greed 75+ for seven days with weekly RSI above 70; MVRV-Z above 3:** no.\n- **ETF outflows of 3% of assets after a sustained inflow regime:** the outflow half is met (about 3.25% in December alone). The inflow half depends on when a position was opened, so it cannot be tested. If you held BTC through an inflow streak of five or more sessions, this rule calls for a 25% trim.\n- **Narrative break:** no, see above.\n\n### Bull and bear scorecard\n**Bull (6):** price below aggregate on-chain cost; weekly RSI 27.9; 20-day fear streak; spot absorption on three horizons; Dec 16 low above Dec 5 low; open interest 41.5% below its high.\n\n**Bear (7):** unresolved cryptography; about $1.7B of ETF outflows in December; Fed at 4.00-4.25% with a 2.86% real yield; 31% below the 200-week average and under a falling 200-day; miner capitulation in progress; stablecoin supply shrinking; about a third of supply still in addresses with exposed keys.\n\nNet: one point bearish. The balance is within one and EV is demoted, so no claim is made that a bottom is in.\n\n### Verdict and actions\nAdjusted 13/20, mechanical 14, four of nine gates, EV -2.13% (corroborative only), F&G 13. **Stance: wait, with Phase 1A prepared.** The accumulation reading is strong, and it is attached to a risk the framework cannot measure.\n\n1. Export the ledger now. It is what stands between an unlocked Phase 1A and a fillable one.\n2. Do not buy at market. If the export shows BTC flat, re-run this report to activate the 43,000-47,000 ladder with the 36,000 stop.\n3. Do not go beyond Phase 1A until a fifth gate lights.\n4. If you self-custody BTC on addresses that have already spent, check your wallet provider's guidance on moving to a fresh address, and beware of scams posing as migration help.\n5. Exit in full if a narrative-break condition is verified, whatever the score says.\n6. Re-check after PCE on Dec 23.\n\n> IF price trades into 43,000-47,000 with stops realigned, THEN Phase 1A fills in thirds.\n> IF BTC closes above 51,100, THEN the higher low is confirmed and the downtrend adjustment is reviewed; the ladder is not chased.\n> IF BTC closes below 40,800, THEN the base has failed and only the 38,000-42,000 zone matters, still subject to a fifth gate.\n","summary":"BTC scores 13/20 (mechanical 14, D1 -1.0) with 4 of 9 gates lit. Phase 1A is unlocked on score and gates, but cannot be filled until stops are realigned, which needs a fresh ledger export."},"out_of_scope":["No exchange order was placed, changed or cancelled.","No framework parameter, threshold or tool code was changed.","The standalone Flying Rocket report owed below was not produced in this run."],"position":{"asset":"BTC","attribution":{"active_tags":[],"note":"Open deals in the ledger carry no phase tag.","status":"UNKNOWN"},"basis":{"avg_cost":null,"reason":"The ledger saw sales of coins it never saw bought, so cost is unknown.","reliable":false,"total_cost":null},"custody":{"reason":"Live balance and fill replay disagree, and no recorded transfer explains the gap.","status":"UNEXPLAINED"},"dry_powder":null,"futures":[],"pnl":{"realized":null,"reason":"Custody and basis defects rule out a profit figure.","status":"DATA_LIMITED","unrealized":null},"quantity":null,"reconciliation":"Position Reconciliation: the prior report called the same Aug 15 export FRESH. Its own clock is now 127 days old and its balances date from Jul 5, so this report treats it as EXPIRED and uses a cold-start plan (0% deployed, 100% dry). That is a planning state, not a statement that the account is flat.","status":"EXPIRED"},"position_controls":{"action":{"rationale":"No holding can be confirmed, so no stop, trim or exit is sized. No level is absolutely best; a best-available control needs a reconciled position. Keep any stop you already have. No live order was changed.","status":"DATA_LIMITED","value":"NO_POSITION_CLAIM"},"required":true,"status":"DATA_LIMITED"},"report_id":"btc_fallen_knives_20261220_0850","risk_controls":{"carry":{"dry_powder_yield_pct":"4.29","note":"13-week T-bill, Dec 18. Opportunity cost of waiting.","status":"AVAILABLE","veto":false},"concentration":{"note":"Current BTC weight cannot be computed.","planned_pct":"0","status":"DATA_LIMITED"},"ratchet":{"note":"Moving the carried stops down is only allowed as a first calibration of a new campaign (needs confirmation that the book is flat), or for the catastrophic floor alone by activating a zone named in an earlier report.","parameters_changed":false,"status":"OWED"},"stops":{"catastrophic":"50000","coherence":false,"compound":"55000 AND mechanical<12","deepest_zone_floor":"38000","note":"Carried 50,000 strictly below the deepest named floor 38,000: FAIL. Proposed 36,000 below 38,000: PASS. No position is attached to the carried levels. The compound stop has its price half met (two weekly closes below 55,000) but not its score half (mechanical 14). Nothing was migrated in this report.","proposed_catastrophic":"36000","proposed_coherence":true,"proposed_compound":"40800 AND mechanical<12","status":"STOP REALIGNMENT OWED"},"time_stops":{"note":"No confirmed fill. A Phase 1A fill would carry a 90-day review date set at fill.","status":"NOT_APPLICABLE"}},"run":{"prior_report_id":"btc_fallen_knives_20260921_0541","prior_report_sha256":"9159e14ec71b527f907e870a5765f9ea82aa89b84c0781520d1c3e6a05457261","run_id":"20261220-1338-727b0dc3","snapshot_id":"sha256:727b0dc338cd3b7d7e5a3b0470bdc1133b20684178b0e526fe087ce9570afeba","tool_hashes":{"compute":"sha256:a79ebb055145873293e1dc430bafe940879de8f12f271bac03c8fa1a5187be4c","launcher":"sha256:d76783ffa0bf1ced47afce55473cdb9650d00f231c6f854d0e566817b15d3228","reporting_emitter":"sha256:4e7b6095895787e5e8d4bd8326018a783ced09d99148535c94e7521695698715","snapshot":"sha256:a6366d932179156206b4a9dcc0432b4dd20b118f8a71c9d21ec12b495f35c211"}},"schema":"report-machine/2","score":{"adjusted":13,"caps":[{"field":"attainable_ceiling","reason":"5+4+5+3+3. No structural pins on BTC; missing holder data is uncertainty, not a cap.","value":20},{"field":"line_states","reason":"Checked Aug 22, Sep 7, Sep 21 and Dec 20. Disclosure only; moves no line.","value":"P1A >=8 LIVE (met); P1B >=11 LIVE (met); P2 >=15 VACUOUS-BLOCKING; P3 mechanical >=17 VACUOUS-BLOCKING; Override mechanical >=15 VACUOUS-BLOCKING, still evaluated; Compound stop mechanical <12 LIVE (not met)"}],"discretion":-1,"legs":{"capitulation":1,"holder":0,"momentum":4,"sentiment":4,"valuation":5},"mechanical":14,"penalties":[],"raw":13,"rounding":"half-up"},"sources":{"CLF":{"as_of":"2026-12-18T21:59:53Z","kind":"market quote","name":"Yahoo WTI front month","note":"Last available","retrieved_at":"2026-12-20T13:44:30Z","url":"https://query1.finance.yahoo.com/v8/finance/chart/CL%3DF?range=5d&interval=1d"},"DJI":{"as_of":"2026-12-18T21:40:41Z","kind":"market quote","name":"Yahoo Dow Jones","note":"Last close","retrieved_at":"2026-12-20T13:44:30Z","url":"https://query1.finance.yahoo.com/v8/finance/chart/%5EDJI?range=5d&interval=1d"},"advisory":{"as_of":"2026-12-02","kind":"web search extract","name":"ComplexDiscovery on the NSA/CISA/White House statement","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://complexdiscovery.com/nsa-cisa-and-the-white-house-cyber-office-say-ai-firms-disclosed-discoveries-affecting-some-cryptography-in-use/"},"binance":{"as_of":"2026-12-20","kind":"exchange API","name":"Binance spot daily/weekly klines and settled funding","note":"Funding: https://fapi.binance.com/fapi/v1/fundingRate?symbol=BTCUSDT&limit=200","retrieved_at":"2026-12-20T13:40:04Z","url":"https://api.binance.com/api/v3/klines?symbol=BTCUSDT&interval=1d&limit=120"},"binance_move":{"as_of":"2026-12-07","kind":"web search extract","name":"CryptoTimes on Binance cold-wallet re-addressing","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.cryptotimes.io/2026/12/07/binance-moves-15-billion-in-bitcoin-to-cold-wallets-under-post-quantum-plan/"},"cal_bls":{"as_of":"2026-12-20","kind":"web search extract","name":"BLS Employment Situation schedule","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.bls.gov/schedule/news_release/empsit.htm"},"cal_fed":{"as_of":"2026-12-09","kind":"web search extract","name":"Federal Reserve meeting calendar","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.federalreserve.gov/monetarypolicy/fomccalendars.htm"},"cal_pce":{"as_of":"2026-12-18","kind":"web search extract","name":"MLQ week-ahead: PCE and Q3 GDP Dec 23","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://mlq.ai/news/week-ahead-pce-inflation-q3-gdp-and-paychex-in-a-christmas-shortened-week/"},"coinmetrics":{"as_of":"2026-12-19","kind":"on-chain API","name":"Coin Metrics Community API","note":"MVRV, exchange supply and hash rate; recent days can be revised.","retrieved_at":"2026-12-20T13:40:04Z","url":"https://community-api.coinmetrics.io/v4/timeseries/asset-metrics"},"consortium":{"as_of":"2026-12","kind":"web search extract","name":"Bitcoin Magazine on Bitcoin Security Consortium: no public attack","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://bitcoinmagazine.com/news/bitcoin-security-consortium-valsorda"},"cpi":{"as_of":"2026-12-10","kind":"web search extract","name":"BLS CPI home","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.bls.gov/cpi/"},"cpi2":{"as_of":"2026-12-10","kind":"web search extract","name":"StockTitan, November CPI year-on-year","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.stocktitan.net/articles/november-2026-cpi-inflation-report"},"drake":{"as_of":"2026-12-03","kind":"web search extract","name":"Unchained on Justin Drake claim","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://unchainedcrypto.com/justin-drake-says-ai-found-an-attack-on-bitcoins-curve-tells-binance-to-migrate-asap/"},"etf_aum":{"as_of":"2026-12-18","kind":"web search extract","name":"KuCoin flash citing SoSoValue, net assets and Dec 18 flow","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.kucoin.com/news/flash/bitcoin-spot-etfs-see-12-55m-net-inflow-ending-six-day-outflow-streak"},"etf_daily":{"as_of":"2026-12-18","kind":"web search extract","name":"TokenPost citing SoSoValue, Dec 18 ETF flow","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.tokenpost.com/news/investing/78914"},"etf_dec15":{"as_of":"2026-12-15","kind":"web search extract","name":"TokenPost citing SoSoValue, Dec 15 ETF flow","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.tokenpost.com/news/investing/76362"},"etf_dec16":{"as_of":"2026-12-16","kind":"web search extract","name":"TokenPost citing SoSoValue, Dec 16 ETF flow","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.tokenpost.com/news/investing/77123"},"etf_nov":{"as_of":"2026-12-02","kind":"web search extract","name":"The Block, record November outflow","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.theblock.co/newsletters/the-daily/2026-12-02-bitcoin-etfs-record-6-2-billion-outflows-november-fidelity-hyperliquid-fund-trust-more-crypto-news-448336"},"etf_week":{"as_of":"2026-12-11","kind":"web search extract","name":"Wisevoter, week of Dec 7-11 and December month-to-date","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://wisevoter.com/world/us/2026/12/12/us-spot-bitcoin-etfs-weekly-inflows-december-2026"},"fed":{"as_of":"2026-12-09","kind":"web search extract","name":"Advisor Perspectives, Fed decision Dec 9","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.advisorperspectives.com/dshort/updates/2026/12/09/feds-interest-rate-decision-december-9-2026"},"hashribbon":{"as_of":"2026-12-16","kind":"web search extract","name":"Coineras Hash Ribbons tracker","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://coineras.com/analytics/hash-ribbons"},"jobs":{"as_of":"2026-12-04","kind":"web search extract","name":"BLS Employment Situation, November","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.bls.gov/news.release/empsit.htm"},"ledger":{"as_of":"2026-08-15T09:30:02Z","kind":"position ledger","name":"Newest ledger export","note":"holdings_as_of 2026-07-05; 127 days old at report time.","retrieved_at":"2026-12-20T13:50:49Z","url":"exports/position-snapshot-2026-08-15_09-30-02-628Z.json"},"liq_dec3":{"as_of":"2026-12","kind":"web search extract","name":"CryptoBriefing citing CoinGlass, $2.64B in 24h","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://cryptobriefing.com/crypto-liquidations-2-64-billion-coinglass/"},"liq_now":{"as_of":"2026-12-20","kind":"web search extract","name":"TokenPost, 24h liquidations Dec 20","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://tokenpost.com/news/investing/79035"},"liq_peak":{"as_of":"2026-12-05","kind":"web search extract","name":"KuCoin flash citing CoinGlass, $3.74B in 24h","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.kucoin.com/news/flash/global-crypto-liquidations-exceed-3-74-billion-in-24-hours-rank-fifth-on-coinglass-history-list"},"lth":{"as_of":"2026-12","kind":"web search extract","name":"NewsBTC citing Glassnode Week 49, long-term-holder supply","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.newsbtc.com/bitcoin-news/bitcoin-long-term-holders-1-84-million-btc"},"options":{"as_of":"2026-12-13","kind":"web search extract","name":"Blockchain Reporter on Dec 25 expiry","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://blockchainreporter.net/bitcoin-options-expiry-december-25-max-pain/"},"prior":{"as_of":"2026-09-21T09:41:00Z","kind":"prior report","name":"Previous BTC Fallen Knives report","note":"Historical evidence only.","retrieved_at":"2026-12-20T13:50:49Z","url":"reports/btc_fallen_knives_20260921_0541.json"},"realyield":{"as_of":"2026-12-17","kind":"web search extract","name":"Dave Weisberger Substack quoting FRED DFII10","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://daveweisberger.substack.com/p/if-the-10-year-yield-falls-below"},"ruffing":{"as_of":"2026-12-12","kind":"web search extract","name":"Bitcoin.com News on Tim Ruffing and critics","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://news.bitcoin.com/featured/bitcoin-cryptographer-urges-secp256k1-exit-as-critics-demand-proof/"},"sentiment":{"as_of":"2026-12-20","kind":"sentiment API","name":"Alternative.me Fear & Greed (pinned provider)","note":"Daily series","retrieved_at":"2026-12-20T13:40:04Z","url":"https://api.alternative.me/fng/?limit=40"},"snapshot":{"as_of":"2026-12-20T13:38:14.427Z","kind":"computed live snapshot","name":"Java numeric snapshot (CoinGecko, Binance, Coinbase, Yahoo, Alternative.me, Coin Metrics, Deribit, DefiLlama)","note":"Stored in gitignored data/runs. Weekly and daily candles from Yahoo; spot panel venue-timestamped.","retrieved_at":"2026-12-20T13:38:14.427Z","url":"data/runs/20261220-1338-727b0dc3/snapshot.json"},"vaneck":{"as_of":"2026-12-17","kind":"web search extract","name":"VanEck Mid-December 2026 Bitcoin ChainCheck","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://www.vaneck.com/us/en/blogs/digital-assets/vaneck-mid-december-2026-bitcoin-chaincheck/"},"venturebeat":{"as_of":"2026-12","kind":"web search extract","name":"VentureBeat on the NSA advisory and expert inference","note":"Read through web-search extracts; the page itself was not opened.","retrieved_at":"2026-12-20T13:43:40Z","url":"https://venturebeat.com/security/nsa-cites-ai-discoveries-in-encryption-warning-as-a-cryptographer-says-the-threat-may-not-require-quantum-computers"},"zones":{"as_of":"2026-06-13","kind":"prior report","name":"Jun 13 report naming the $48-53K and <$48K zones","note":"Historical evidence only.","retrieved_at":"2026-12-20T13:50:49Z","url":"reports/btc_fallen_knives_20260613_1030.md"}},"stale_inputs":["Liquidation credit carried since Aug 22 is retired: today is measured and does not qualify.","True long-term-holder supply has been unavailable for more than three reports. The free Coin Metrics tier does not carry it, so the holder leg stays at 0.","No BTC Fallen Knives report was published between Sep 21 and Dec 20, so the fall from $83.8K to $40.8K was not tracked by this series."],"substitutions":[],"tagging":{"active_tags":[],"entries":[{"canonical_tag":"FK-P1A-BTC-20261220-0850","decision":"STAND_DOWN","instrument_class":"crypto","phase":"1A"},{"canonical_tag":"FK-P1B-BTC-20261220-0850","decision":"LOCKED","instrument_class":"crypto","phase":"1B"},{"canonical_tag":"FK-P2-BTC-20261220-0850","decision":"LOCKED","instrument_class":"crypto","phase":"2"},{"canonical_tag":"FK-P3-BTC-20261220-0850","decision":"LOCKED","instrument_class":"crypto","phase":"3"}],"instrument_class":"crypto","reserved_tags":["FK-P1A-BTC-20261220-0850","FK-P1B-BTC-20261220-0850","FK-P2-BTC-20261220-0850","FK-P3-BTC-20261220-0850"],"schema":"report-phase-registry/2","status":"REGISTERED"},"timestamps":{"data_as_of":"2026-12-20T13:38:14.427Z","generated_at":"2026-12-20T13:50:49Z","report_at":"2026-12-20T13:50:00Z","timezone":"America/New_York"},"verdict":{"primary_action":{"rationale":"Export the ledger. Phase 1A passes score and gates, but carried stops sit above spot and the book is unverified.","status":"AVAILABLE","value":"WAIT_PREPARE_PHASE_1A"},"statement":"13/20 adjusted, 4 of 9 gates. Phase 1A is unlocked on score and gates but not fillable: stop realignment is owed and the ledger is expired. Wait, prepare the 43,000-47,000 ladder, and export the ledger.","status":"WAIT"},"watchlist":[{"item":"Ledger export","status":"EXPIRED","trigger":"Run an export now. If BTC is flat, a new campaign can set coherent stops and the next report can authorise Phase 1A."},{"item":"Tier-1 calendar","status":"AVAILABLE","trigger":"Next five US sessions: Dec 21, 22, 23, 24 (early close 13:00 ET) and 28; markets are shut Dec 25. One tier-1 release falls inside: November PCE, Wed Dec 23 08:30 ET, alongside the Q3 GDP estimate. After that: FOMC minutes Wed Dec 30 14:00 ET, payrolls Fri Jan 8 08:30 ET, CPI Wed Jan 13 08:30 ET. The January FOMC date was not verified."},{"item":"PCE, Wed Dec 23 08:30 ET","status":"AVAILABLE","trigger":"A hot core print with higher real yields supports the Retest case. A soft print helps gate 9 but does not light it alone."},{"item":"Options expiry, Fri Dec 25 08:00 UTC","status":"AVAILABLE","trigger":"Roughly $9.5-10B on Deribit, in thin holiday liquidity. Reported max pain near $64,000 is not a target."},{"item":"secp256k1 status","status":"AVAILABLE","trigger":"Any official or peer-reviewed statement naming or clearing the curve. This outranks every other item."},{"item":"Phase 1A ladder","status":"AVAILABLE","trigger":"43,000-47,000, resting only, active only after stops are realigned."},{"item":"Phase 1B fifth gate","status":"AVAILABLE","trigger":"Most likely from a hash-ribbon recovery (gate 5) or a new liquidation flush (gate 7)."}]}
```
