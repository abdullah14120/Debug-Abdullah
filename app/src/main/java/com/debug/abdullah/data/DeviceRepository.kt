package com.debug.abdullah.data

import com.debug.abdullah.model.DeviceProfile

object DeviceRepository {

    val devices: List<DeviceProfile> = listOf(
        // Samsung Galaxy Series
        DeviceProfile(
            manufacturer = "samsung",
            model = "SM-A125U",
            device = "a12u",
            product = "a12usq",
            board = "k65v1_64_bsp_titan_rat",
            os = "11",
            build = "samsung/a12usq/a12u:11/RP1A.200720.012/A125USQU2BUG2:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "samsung",
            model = "SM-A145F",
            device = "a14",
            product = "a14xx",
            board = "s5e3830",
            os = "13",
            build = "samsung/a14xx/a14:13/TP1A.220624.014/A145FXXU3AWF2:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "samsung",
            model = "SM-A346E",
            device = "a34x",
            product = "a34xnsxx",
            board = "mt6877",
            os = "14",
            build = "samsung/a34xnsxx/a34x:14/UP1A.231005.007/A346EXXU5BWL1:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "samsung",
            model = "SM-A546E",
            device = "a54x",
            product = "a54xnsxx",
            board = "s5e8835",
            os = "14",
            build = "samsung/a54xnsxx/a54x:14/UP1A.231005.007/A546EXXU6BWL2:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "samsung",
            model = "SM-S908B",
            device = "b0s",
            product = "b0sxxx",
            board = "s5e9925",
            os = "13",
            build = "samsung/b0sxxx/b0s:13/TP1A.220624.014/S908BXXU6CWH5:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "samsung",
            model = "SM-S918B",
            device = "dm3q",
            product = "dm3qxxx",
            board = "kalama",
            os = "14",
            build = "samsung/dm3qxxx/dm3q:14/UP1A.231005.007/S918BXXU3BWJM:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "samsung",
            model = "SM-S928B",
            device = "e3q",
            product = "e3qxxx",
            board = "pineapple",
            os = "14",
            build = "samsung/e3qxxx/e3q:14/UP1A.231005.007/S928BXXU2AXE4:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "samsung",
            model = "SM-G991B",
            device = "o1s",
            product = "o1sxxx",
            board = "exynos2100",
            os = "13",
            build = "samsung/o1sxxx/o1s:13/TP1A.220624.014/G991BXXU8EWE3:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "samsung",
            model = "SM-F946B",
            device = "q5q",
            product = "q5qxxx",
            board = "kalama",
            os = "14",
            build = "samsung/q5qxxx/q5q:14/UP1A.231005.007/F946BXXU2CXE2:user/release-keys",
            isFoldable = true
        ),

        // Google Pixel Series
        DeviceProfile(
            manufacturer = "Google",
            model = "Pixel 6",
            device = "oriole",
            product = "oriole",
            board = "oriole",
            os = "13",
            build = "google/oriole/oriole:13/TQ3A.230901.001/10750268:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Google",
            model = "Pixel 7",
            device = "panther",
            product = "panther",
            board = "panther",
            os = "14",
            build = "google/panther/panther:14/AP1A.240305.019.A1/11445699:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Google",
            model = "Pixel 7a",
            device = "lynx",
            product = "lynx",
            board = "lynx",
            os = "14",
            build = "google/lynx/lynx:14/AP2A.240605.024/11860263:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Google",
            model = "Pixel 8",
            device = "shiba",
            product = "shiba",
            board = "shiba",
            os = "14",
            build = "google/shiba/shiba:14/AP2A.240805.005/12025142:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Google",
            model = "Pixel 8 Pro",
            device = "husky",
            product = "husky",
            board = "husky",
            os = "15",
            build = "google/husky/husky:15/AP3A.241005.015/12366759:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Google",
            model = "Pixel 9 Pro",
            device = "caiman",
            product = "caiman",
            board = "caiman",
            os = "15",
            build = "google/caiman/caiman:15/AP4A.241205.013/12621605:user/release-keys"
        ),

        // Xiaomi / Redmi / POCO Series
        DeviceProfile(
            manufacturer = "Xiaomi",
            model = "22101316G",
            device = "ruby",
            product = "ruby_global",
            board = "ruby",
            os = "13",
            build = "Redmi/ruby_global/ruby:13/TP1A.220624.014/V14.0.6.0.TMOMIXM:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Xiaomi",
            model = "23021RAA2Y",
            device = "tapas",
            product = "tapas_global",
            board = "bengal",
            os = "13",
            build = "Redmi/tapas_global/tapas:13/TKQ1.221114.001/V14.0.9.0.TMTMIXM:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Xiaomi",
            model = "2311DRK48G",
            device = "duchamp",
            product = "duchamp_global",
            board = "duchamp",
            os = "14",
            build = "POCO/duchamp_global/duchamp:14/UP1A.230905.011/OS1.0.8.0.UNLMIXM:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Xiaomi",
            model = "23127PN0CG",
            device = "houji",
            product = "houji_global",
            board = "pineapple",
            os = "14",
            build = "Xiaomi/houji_global/houji:14/UKQ1.230804.001/OS1.0.12.0.UNCMIXM:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Xiaomi",
            model = "2201116SG",
            device = "veux",
            product = "veux_global",
            board = "holi",
            os = "12",
            build = "Redmi/veux_global/veux:12/SKQ1.211006.001/V13.0.7.0.SKCMIXM:user/release-keys"
        ),

        // OnePlus Series
        DeviceProfile(
            manufacturer = "OnePlus",
            model = "CPH2449",
            device = "OP594DL1",
            product = "CPH2449",
            board = "kalama",
            os = "14",
            build = "OnePlus/CPH2449/OP594DL1:14/UKQ1.230924.001/T.183e548-1:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "OnePlus",
            model = "CPH2581",
            device = "OP595DL1",
            product = "CPH2581EEA",
            board = "pineapple",
            os = "14",
            build = "OnePlus/CPH2581EEA/OP595DL1:14/UKQ1.230924.001/U.1924e77-2:user/release-keys"
        ),

        // OPPO, Motorola, Sony, Realme, Nothing, Vivo
        DeviceProfile(
            manufacturer = "OPPO",
            model = "CPH2525",
            device = "OP5555L1",
            product = "CPH2525",
            board = "taro",
            os = "13",
            build = "OPPO/CPH2525/OP5555L1:13/TP1A.220905.001/S.1135d6e-2:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "motorola",
            model = "moto g power 5G - 2023",
            device = "devonf",
            product = "devonf_g",
            board = "devonf",
            os = "13",
            build = "motorola/devonf_g/devonf:13/T1TNS33.14-80-6-3/a5e82d:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "motorola",
            model = "motorola edge 40",
            device = "lyriq",
            product = "lyriq_g",
            board = "mt6879",
            os = "14",
            build = "motorola/lyriq_g/lyriq:14/U1TL34.115-13/8c3e2:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Sony",
            model = "XQ-DQ72",
            device = "pdx234",
            product = "XQ-DQ72",
            board = "kalama",
            os = "14",
            build = "Sony/XQ-DQ72/pdx234:14/67.1.A.2.208/067001A0020208A0034890211:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "realme",
            model = "RMX3741",
            device = "RE58C2L1",
            product = "RMX3741",
            board = "taro",
            os = "13",
            build = "realme/RMX3741/RE58C2L1:13/TP1A.220905.001/R.112a4d3-1:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "Nothing",
            model = "A065",
            device = "Pong",
            product = "Pong",
            board = "taro",
            os = "14",
            build = "Nothing/Pong/Pong:14/UKQ1.231217.001/2406201540:user/release-keys"
        ),
        DeviceProfile(
            manufacturer = "vivo",
            model = "V2307",
            device = "PD2307F_EX",
            product = "PD2307F_EX",
            board = "mt6886",
            os = "14",
            build = "vivo/PD2307F_EX/PD2307F_EX:14/UP1A.231005.007/compiler04121942:user/release-keys"
        )
    )
}
