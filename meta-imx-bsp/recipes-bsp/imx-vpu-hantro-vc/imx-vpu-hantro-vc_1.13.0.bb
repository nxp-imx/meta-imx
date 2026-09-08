# Copyright 2019-2025 NXP

DESCRIPTION = "i.MX VC8000E encoder library"
LICENSE = "Proprietary"
LIC_FILES_CHKSUM = "file://COPYING;md5=bc649096ad3928ec06a8713b8d787eac"

SRC_URI[sha256sum] = "1e774d3bb6eb9df5c3bf2617a9c4abc800916a1b9db33160cab9d1c338b4747c"
IMX_SRCREV_ABBREV = "db465f8"

inherit fsl-eula2-unpack2 fsl-eula-recent

COMPATIBLE_MACHINE = "(mx8mp-nxp-bsp)"
