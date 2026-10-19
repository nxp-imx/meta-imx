# Copyright 2026 NXP
# Released under the MIT license (see COPYING.MIT for the terms)

require imx-mcore-demos.inc

LIC_FILES_CHKSUM:mx8mn-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d" 
LIC_FILES_CHKSUM:mx8mnul-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d" 

LIC_FILES_CHKSUM:mx8mp-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d" 
LIC_FILES_CHKSUM:mx8mpul-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d"

LIC_FILES_CHKSUM:mx937-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d" 

LIC_FILES_CHKSUM:mx95-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d" 

LIC_FILES_CHKSUM:mx952-nxp-bsp = "file://COPYING;md5=ef4f968b9dae8ba406390cd617c2301d" 

SRC_URI[imx8mn.sha256sum] = "93fe9832d2dbf78f6c7c6066ab55f2d2fe90212f6733146e1ed398b79d0476c0"
SRC_URI[imx8mnddr3l.sha256sum] = "7419769b5407fc036c9da93b091c5cf8e3ed5e022f8309c5c5eac9b9c92f2c0e"

SRC_URI[imx8mp.sha256sum] = "6b6716eb27b07c37da39eaed0ac047dd1e85d3ffd7664bac2ccb17acf0432fba"

SRC_URI[imx937.sha256sum] = "9ace5daf6122f2b056da16009e30e7a9eca02ec993248dc86c45e5b63e8a65fe"

SRC_URI[imx95.sha256sum] = "31dc59acfcd2676172cfe8aa8c000f721435470bc7a4953190ec7c90f6876dd9"

SRC_URI[imx952.sha256sum] = "a3548dd2f1597334026fae61d2d78e1fe310c18e5a9b5e2c4e3e48cdea48ace0"

COMPATIBLE_MACHINE = "(mx8mn-nxp-bsp|mx8mnul-nxp-bsp|mx8mp-nxp-bsp|mx8mpul-nxp-bsp|mx937-generic-bsp|mx95-nxp-bsp|mx952-nxp-bsp)"
