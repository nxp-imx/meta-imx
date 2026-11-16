# Copyright 2017-2024 NXP

DEPENDS = "zlib-native openssl-native"

SRC_URI = "${IMX_MKIMAGE_SRC};branch=${SRCBRANCH} \
           file://0001-iMX8M-soc.mak-use-native-mkimage-from-sysroot.patch \
"
IMX_MKIMAGE_SRC ?= "git://github.com/nxp-imx/imx-mkimage.git;protocol=https"
SRCBRANCH = "lf-6.18.54_2.2.0"
SRCREV = "5a65fd9dfde8275509adf569e4f8f1af1509274e"

BOOT_TOOLS = "imx-boot-tools"
SYSROOT_DIRS += "/boot"
