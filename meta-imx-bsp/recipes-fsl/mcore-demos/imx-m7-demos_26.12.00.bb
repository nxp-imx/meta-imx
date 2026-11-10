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

SRC_URI[imx8mn.sha256sum] = "96537d5f24a9e94121587dba3eafcc076d208ace27a96253fd79855119534096"
SRC_URI[imx8mnddr3l.sha256sum] = "498cc1a926664902ec238233769dd0ae2cf827aa4a2648c97c9ae36f28f2732a"

SRC_URI[imx8mp.sha256sum] = "747f49e51a88296d7bd0e49680b04844d867d4998c845c6763fb030cf3263686"

SRC_URI[imx937.sha256sum] = "9ace5daf6122f2b056da16009e30e7a9eca02ec993248dc86c45e5b63e8a65fe"

SRC_URI[imx95.sha256sum] = "31dc59acfcd2676172cfe8aa8c000f721435470bc7a4953190ec7c90f6876dd9"

SRC_URI[imx952.sha256sum] = "a3548dd2f1597334026fae61d2d78e1fe310c18e5a9b5e2c4e3e48cdea48ace0"

COMPATIBLE_MACHINE = "(mx8mn-nxp-bsp|mx8mnul-nxp-bsp|mx8mp-nxp-bsp|mx8mpul-nxp-bsp|mx937-generic-bsp|mx95-nxp-bsp|mx952-nxp-bsp)"
