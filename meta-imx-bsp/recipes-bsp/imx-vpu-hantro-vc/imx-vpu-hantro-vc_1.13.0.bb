# Copyright 2019-2025 NXP

DESCRIPTION = "i.MX VC8000E encoder library"
LICENSE = "Proprietary"
LIC_FILES_CHKSUM = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d"

SRC_URI[sha256sum] = "98d9c8a1b1ca032567022cd8477e5fd46ac43c83ef2735d353dfaced9e99f401"
IMX_SRCREV_ABBREV = "db465f8"

inherit fsl-eula2-unpack2 fsl-eula-recent

COMPATIBLE_MACHINE = "(mx8mp-nxp-bsp)"
