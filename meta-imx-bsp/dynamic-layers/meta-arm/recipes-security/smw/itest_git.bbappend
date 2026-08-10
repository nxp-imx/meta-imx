# Copyright 2026 NXP
SRCBRANCH = "master"
SRCREV = "cbd3ac6b7e2c17d939a5268c6bf8e9eee847ca21"

FILESEXTRAPATHS:prepend := "${THISDIR}/itest:"
SRC_URI += "file://0001-Fix-prime_tests-typo.patch"

PACKAGECONFIG:mx937-nxp-bsp  ??= "ele ele-seco prime"
