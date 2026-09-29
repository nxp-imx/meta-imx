# Copyright 2023-2026 NXP
SUMMARY = "NXP i.MX EdgeLock 2GO IoT Agent"
DESCRIPTION = "NXP i.MX EdgeLock 2GO IoT Agent"
SECTION = "base"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=175792518e4ac015ab6696d16c4f607e"
DEPENDS = "smw el2go-agent-mbedtls"

PV = "7.0.0+git"

SRC_URI = "${EL2GO_AGENT_SRC};branch=${SRCBRANCH}"
EL2GO_AGENT_SRC ?= "git://github.com/NXP/el2go-agent;protocol=https"
SRCBRANCH = "master"
SRCREV = "e409a898035cec30a97a398a4130bdf6c50c131d" 

inherit cmake pkgconfig

CFLAGS[unexport] = "1"
CPPFLAGS[unexport] = "1"
AS[unexport] = "1"
LD[unexport] = "1"

ASNEEDED = ""

EXTRA_OECMAKE = " \
    -DCMAKE_SYSROOT=${STAGING_DIR_HOST} \
    -DNXP_SMW_DIR=${STAGING_LIBDIR}/cmake \
    -DVERBOSE=1 \
    -DBUILD_TESTING=ON \
"

PKG_CONFIG_PATH:prepend = "${STAGING_DIR_HOST}/usr/local/el2go/${baselib}/pkgconfig:"

CFLAGS:append = " -DMBEDTLS_SSL_MAX_CONTENT_LEN=4096 -DMBEDTLS_USE_PSA_CRYPTO"

OECMAKE_TARGET_COMPILE += "build_tests"
OECMAKE_TARGET_INSTALL += "install_tests"

PACKAGES =+ "${PN}-tests"

FILES:${PN}-tests = "${bindir}/*el2go*test* ${datadir}/el2go/*"

COMPATIBLE_MACHINE = "(imx-nxp-bsp)"
