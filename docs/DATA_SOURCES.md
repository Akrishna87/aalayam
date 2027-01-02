# Data sources & verification

## What the data is
Each temple entry has: name, city, state, deity, approximate opening/darshan hours, main poojas/aartis, and a good-to-know note.

## Where v1 timings came from
v1 timings are **approximate, commonly published darshan hours** for major temples, written conservatively (ranges with `~`, seasonal closures noted for Kedarnath, Badrinath and Sabarimala). Precise pooja times were deliberately **not** invented where they are not widely published; those entries describe the poojas generically (e.g. "morning / evening poojas").

## Known limits
- Timings change on festivals, eclipses, Brahmotsavam/Utsavam days, and by season (many temples shift ~30-60 minutes in winter).
- Some temples run multiple sessions with breaks (e.g. Padmanabhaswamy, Eklingji) — summarised, not exhaustive.
- Ticketed sevas/aartis (Tirupati, Kashi Mangala Aarti, Mahakaleshwar Bhasma Aarti) need advance booking; the app notes this but does not book anything.

## How to verify / improve an entry
1. Prefer the temple's official website / trust / HR&CE / TTD / devasthanam page.
2. Cross-check with a second source (state tourism or a recent visitor report).
3. Update `TempleData.java`, keep the `~` unless the official source is exact, and mention the source in the commit message.

## Future live data
A future version could fetch verified timings from official temple APIs/feeds where they exist. Until then, offline curated data + the in-app "verify before visiting" warning is the honest approach.

## Divya Desams & maps (v1.2)
The 108 Divya Desams follow the traditional regional list (Chola Nadu 40, Nadu Nadu 2, Thondai Nadu 22, Vada Nadu 11, Malai Nadu 13, Pandya Nadu 18, celestial 2). Newly added Divya Desams use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple. Google Maps links use stored coordinates where reasonably known (Arupadai Veedu), otherwise a temple+city search query, which Google resolves to the place; no API key or location permission is used.

## Nearby coordinates (v2.4)
Near-me distances use approximate town/city centres curated by hand in `Nearby.java` (temple's own coordinates where already known, e.g. Arupadai Veedu). They are straight-line approximations for sorting/filtering, labelled with `~` in the app — not survey-grade temple locations. The Google Maps button remains the way to get exact directions. The user's location is read on the phone only to compute these distances; it is never stored or transmitted.

## Shakti Peethams & Chennai local (v2.5)
The Shakti Peethams collection follows the **51-entry Tantra Chudamani (Peethanirnaya) list** as commonly printed: Hinglaj (Pakistan) to Lanka/Nagapooshani (Sri Lanka), including sites in Bangladesh, Nepal and Tibet. Lists vary (51 vs 52 with Magadh/Patna, 18 Maha Shakti Peethams, 108 in other Puranas) and several identifications are disputed (Sharkarare, Jayanti, Ramgiri, Panchsagar, Shri Parvat, Karnat, Lanka) — the app uses the site pilgrims commonly visit and notes the other claim in the temple note. Famous Devi temples from the 18 Maha / regional traditions (Kolhapur, Tulja Bhavani, Chintpurni, Jogulamba, Tara Tarini, Vindhyavasini, Pavagadh, Danteshwari etc.) stay in the app untagged by this collection. New Shakti and Chennai-local entries use generic approximate darshan hours marked approximate until verified per temple; seasonal/permit-only sites (Manasarovar, Hinglaj access) say so in-app.

## Karnataka batch (v2.6, 2026-12-21)
Daily temple batch 1 of the state-wise series: 36 well-known Karnataka temples (Bengaluru, Mysuru region, Hoysala, Malnad, Kodagu, coast, north Karnataka) added to the 13 already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; heritage monuments (Somnathapura Keshava, Hampi Vittala) are labelled as heritage sites with no regular pooja, and access-restricted sites (Himavad Gopalaswamy forest entry, Sigandur ferry) say so in-app. Near-me coordinates are approximate town centres in `Nearby.java`.

## Kerala batch (v2.7, 2026-12-22)
Daily temple batch 2 of the state-wise series: 36 well-known Kerala temples (Thiruvananthapuram/south, central Kerala, Ernakulam/Thrissur incl. the Nalambalam Rama-brothers set, Malabar and Kasaragod) added to the 19 already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; seasonal/restricted access is stated in-app (Mangala Devi Kumily opens only on Chitra Pournami, Kottiyoor Vaisakha festival shrine, Rajarajeshwara entry tradition). Near-me coordinates are approximate town centres in `Nearby.java`.

## Andhra Pradesh/Telangana batch (v2.8, 2026-12-23)
Daily temple batch 3 of the state-wise series: 22 Andhra Pradesh + 14 Telangana temples added to the 14 AP / 5 Telangana already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; Medaram notes the biennial Sammakka Sarakka jatara (simple shrine between festivals) and Ramappa is labelled UNESCO heritage. Near-me coordinates are approximate town centres in `Nearby.java`.

## Maharashtra batch (v2.9, 2026-12-24)
Daily temple batch 4 of the state-wise series: 36 well-known Maharashtra temples (Mumbai/Konkan, Pune/Satara, Nashik, Marathwada, Vidarbha, Kolhapur/Sangli) added to the 23 already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; Elephanta is labelled a UNESCO heritage cave temple with daytime-only hours, and the Aundha Nagnath / Parli Vaijnath local Jyotirlinga traditions are noted in-app without tagging them into the 12-Jyotirlinga collection. Near-me coordinates are approximate town centres in `Nearby.java`.

## Uttar Pradesh batch (v2.10, 2026-12-25)
Daily temple batch 5 of the state-wise series: 36 well-known Uttar Pradesh temples (Varanasi, Prayagraj, Ayodhya, Braj, Lucknow, Kanpur, Gorakhpur, Vindhyachal, Agra, Meerut, Jhansi, Chitrakoot, Bundelkhand) added to the 15 already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; Deogarh Dashavatara is labelled a Gupta-era heritage temple with daytime hours, and Lalita Devi / Devi Patan Shakti traditions are noted without tagging them into the 51-Shakti-Peetham collection. Near-me coordinates are approximate town centres in `Nearby.java`.

## Gujarat batch (v2.11, 2026-12-26)
Daily temple batch 6 of the state-wise series: 36 well-known Gujarat temples (Ahmedabad, Gandhinagar, north Gujarat, central Gujarat, Vadodara, Surat, Saurashtra, Dwarka coast, Kutch) added to the 7 already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; Modhera Sun Temple is labelled a heritage monument with daytime hours and no regular pooja, Stambheshwar notes the tide-submerged lingam, and Bet Dwarka notes boat access. Near-me coordinates are approximate town centres in `Nearby.java`.

## Rajasthan + Madhya Pradesh batch (v2.12, 2026-12-27)
Daily temple batch 7 of the state-wise series: 18 Rajasthan + 18 Madhya Pradesh temples added to the 10 Rajasthan / 9 Madhya Pradesh already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; heritage sites (Kiradu, Khajuraho Kandariya Mahadev, Gwalior Sas Bahu, Mitawali and Bhedaghat Chausath Yogini) are labelled heritage with daytime hours, Tanot notes possible border ID checks, and Ujjain Kal Bhairav notes its liquor-offering tradition. Near-me coordinates are approximate town centres in `Nearby.java`.

## Uttarakhand + Himachal Pradesh batch (v2.13, 2026-12-28)
Daily temple batch 8 of the state-wise series: 18 Uttarakhand + 18 Himachal Pradesh temples added to the 12 Uttarakhand / 7 Himachal Pradesh already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; Rudranath and Madhyamaheshwar are labelled seasonal Panch Kedar shrines, Katarmal Sun and Masroor rock-cut are labelled heritage with daytime hours, and Triloknath notes its shared Hindu-Buddhist tradition and seasonal road access. Near-me coordinates are approximate town centres in `Nearby.java` (the two Baijnaths - Kumaon and Kangra - carry separate full city keys so neither overwrites the other).

## West Bengal + Odisha batch (v2.14, 2026-12-29)
Daily temple batch 9 of the state-wise series: 18 West Bengal + 18 Odisha temples added to the 18 West Bengal / 6 Odisha already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; Gundicha is labelled mostly closed except the Rath Yatra stay, Jor Bangla and Rajarani are labelled heritage with daytime hours, and Darjeeling Mahakal notes its shared Hindu-Buddhist tradition. Near-me coordinates are approximate town centres in `Nearby.java` (Bishnupur, Bankura carries a full city key so it cannot clash with any other Bishnupur).

## North-East + Bihar/Jharkhand/Chhattisgarh batch (v2.15, 2026-12-30)
Daily temple batch 10 of the state-wise series: 25 North-East temples (Assam 9, Arunachal Pradesh 3, Manipur 3, Meghalaya 2, Nagaland 2, Sikkim 3, Tripura 3) + Bihar 4 + Jharkhand 3 + Chhattisgarh 4 added to the temples already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; Malinithan and Bhoramdeo are labelled heritage with daytime hours, Parashuram Kund notes its Makar Sankranti peak and possible inner-line permit rules, and Siddheshwar Dham Namchi is noted as Char Dham replicas (not tagged into the Char Dham collection). No Mizoram temple was added because no well-known Hindu temple there could be verified for this batch. Near-me coordinates are approximate town centres in `Nearby.java` (full city keys for Udaipur, Tripura and Chandrapur, Janjgir-Champa so neither clashes with its Rajasthan/Maharashtra namesake).

## Goa/Punjab/Haryana/Delhi/Jammu & Kashmir batch (v2.16, 2026-12-31)
Daily temple batch 11 of the state-wise series, completing it: Goa 8 + Punjab 7 + Haryana 7 + Delhi 7 + Jammu & Kashmir 7 added to the temples already in the app. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple; Pinjore Bhima Devi, Martand Sun and Awantipora Avantiswami are labelled heritage ruins with daytime hours and no regular pooja, Tambdi Surla notes forest entry, and the Srinagar hill shrines note security checks. Near-me coordinates are approximate town centres in `Nearby.java` (Delhi neighbourhood and Srinagar hill keys are full city keys so they resolve to the right area). Next series: Paadal Petra Sthalams.

## Paadal Petra Sthalams batch 1 (v2.17, 2027-01-01)
First batch of the Paadal Petra series: the 274 Shiva temples sung by Appar, Sambandar and Sundarar in the Tevaram (traditional count 274, regional lists vary slightly). Batch 1 adds 36 well-known temples (Kaveri-delta Chola Nadu highlights, Nadu Nadu, Thondai Nadu, Kongu Nadu, one Pandya, Thiruvanchikulam in Kerala, and the two Eezha Nadu temples in Sri Lanka — Koneswaram and Ketheeswaram) and tags 32 Paadal Petra temples already in the app, so the new Paadal Petra collection chip shows 68 of 274. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple. Near-me coordinates are approximate town centres in `Nearby.java`. Coming batches add the remaining temples region by region; the chip count grows each batch until the 274 are complete.

## Paadal Petra Sthalams batch 2 (v2.18, 2027-01-02)
Second batch of the Paadal Petra series: 36 well-known temples added (Chola Nadu around Trichy/Kumbakonam/Mayiladuthurai/Chidambaram/Poompuhar, Pandya Nadu Kalayarkoil/Thiruvedakam/Piranmalai/Thirupputhur/Thiruppoovanam, Nadu Nadu Virudhachalam/Thiruvennainallur/Thiruvamathur, Thondai Nadu Takkolam/Thirumaagaral/Thiruvothur, Kongu Nadu Thirumuruganpoondi/Venchamaakoodal) and 3 Paadal Petra temples already in the app tagged in place (Adi Kumbeswarar as Thirukudamookku, Kanjanur, Gokarna Mahabaleshwar as Thirukokarnam, the Tulu Nadu temple), so the Paadal Petra collection chip shows 107 of 274. The traditional count used by the app is 274; some modern lists count 275-276 with later-recognised hymns (e.g. Thiruvidaivai), and the northern sites (Indraneela Parvatham, Kailash) have no single visitable temple entry yet, so they are not added until their batches. Entries use generic approximate darshan hours (~6 AM-12 PM, ~4-8:30 PM) marked approximate until verified per temple. Near-me coordinates are approximate town centres in `Nearby.java`.
