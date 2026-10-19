# Copyright 2026 NXP
# Released under the MIT license (see COPYING.MIT for the terms)

require imx-mcore-demos.inc

LIC_FILES_CHKSUM:mx8ulp-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d" 

LIC_FILES_CHKSUM:mx93-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d"

SRC_URI[imx8ulp.sha256sum] = "30ade7cb05ebf1f37e66e00b3f55f2cd9e9a5461f05bd57b6dc774f7d69814da"

SRC_URI[imx93.sha256sum] = "75fb88f746fcf30b8c371caad5ca8dd8ff5b99f8e2fef24ab8bf78e8d6fd218e"

COMPATIBLE_MACHINE = "(mx8ulp-nxp-bsp|mx93-nxp-bsp)"

