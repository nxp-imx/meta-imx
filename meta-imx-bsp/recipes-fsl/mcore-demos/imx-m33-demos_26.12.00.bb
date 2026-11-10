# Copyright 2026 NXP
# Released under the MIT license (see COPYING.MIT for the terms)

require imx-mcore-demos.inc

LIC_FILES_CHKSUM:mx8ulp-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d" 

LIC_FILES_CHKSUM:mx93-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d" 

SRC_URI[imx8ulp.sha256sum] = "6d7c5c0774c528c92b8b9193a47d046319d961d6fb662b6b9625d02fd04fb79b"

SRC_URI[imx93.sha256sum] = "17018f94ed876cbc64bd34a6268fef49968abed9a04a6942aedac0b321eb29f6"

COMPATIBLE_MACHINE = "(mx8ulp-nxp-bsp|mx93-nxp-bsp)"

