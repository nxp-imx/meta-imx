# Use the latest revision

LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=ef4f968b9dae8ba406390cd617c2301d"

SRC_URI = "${IMX_FIRMWARE_SRC};branch=${SRCBRANCH}"
IMX_FIRMWARE_SRC ?= "git://github.com/nxp-imx/imx-firmware.git;protocol=https"
SRCBRANCH = "lf-6.18.54_2.2.0"
SRCREV = "ed42ba3c4899c41c8964c27c4ece667ed5af6214" 

do_install() {
    install -d ${D}${nonarch_base_libdir}/firmware/nxp
    oe_runmake install INSTALLDIR=${D}${nonarch_base_libdir}/firmware/nxp
}

PACKAGES:remove = "\
    ${PN}-nxp8997-sdio \
    ${PN}-nxpiw416-sdio \
"
RDEPENDS:${PN}-all-sdio:remove = "\
    ${PN}-nxp8997-sdio \
    ${PN}-nxpiw416-sdio \
"
