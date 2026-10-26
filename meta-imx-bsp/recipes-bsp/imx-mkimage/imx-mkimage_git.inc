# Copyright 2017-2024 NXP

DEPENDS = "zlib-native openssl-native"

SRC_URI = "${IMX_MKIMAGE_SRC};branch=${SRCBRANCH} \
           file://0001-iMX8M-soc.mak-use-native-mkimage-from-sysroot.patch \
"
IMX_MKIMAGE_SRC ?= "git://github.com/nxp-imx/imx-mkimage.git;protocol=https"
SRCBRANCH = "lf-6.18.54_2.2.0"
SRCREV = "a793980766079b2e6bb4cb5e3f2ce418c6db9f9a" 

BOOT_TOOLS = "imx-boot-tools"
SYSROOT_DIRS += "/boot"
