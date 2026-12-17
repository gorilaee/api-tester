# Token cost report (cost-weighted)

- **Raw tokens:** 479.0K (479,034)
- **Cost-weighted:** 156.1K (156,052) cost-equivalent input tokens
- **Overstatement:** raw is **3.07x** the real cost (cache_read bills 0.1x; output 5x). Judge spend by the cost-weighted number.

| Token type | weight | raw | cost-weighted |
|---|---:|---:|---:|
| input_tokens | x1.00 | 109,978 | 109,978 |
| cache_creation_input_tokens | x1.25 | 0 | 0 |
| cache_read_input_tokens | x0.10 | 367,185 | 36,718 |
| output_tokens | x5.00 | 1,871 | 9,355 |

## By skill (cost-weighted, descending)

| Skill | turns | raw | cost-weighted | % of cost |
|---|---:|---:|---:|---:|
| mega-sdd:mega-sdd | 5 | 479,034 | 156,052 | 100.0% |

> Cost weights are Opus price ratios relative to 1 uncached input token (input x1, cache_creation x1.25, cache_read x0.1, output x5). The cost-weighted total is a price-faithful unit, not a raw count.
