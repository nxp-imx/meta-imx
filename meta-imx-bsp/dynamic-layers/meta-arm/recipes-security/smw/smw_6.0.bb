# Copyright 2020-2026 NXP
require recipes-security/optee/optee.inc

SUMMARY = "NXP i.MX Security Middleware Library"
DESCRIPTION = "NXP i.MX Security Middleware Library"
SECTION = "base"
LICENSE = "Apache-2.0 & BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ff20c8e51b28869d9cdec70a818d163f \
                    file://${PSA_ARCH_TESTS_SRC_PATH}/LICENSE.md;md5=2a944942e1496af1886903d274dedb13"

DEPENDS = " \
    python3-cryptography-native \
    json-c \
    optee-client \
    optee-os-tadevkit \
    sqlite3 \
"

SRC_URI = "${SMW_LIB_SRC};branch=${SRCBRANCH_smw};name=smw \
           ${PSA_LIB_SRC};branch=${SRCBRANCH_psa};name=psa;destsuffix=${BB_GIT_DEFAULT_DESTSUFFIX}/${PSA_ARCH_TESTS_SRC_PATH}"
SMW_LIB_SRC ?= "git://github.com/nxp-imx/imx-smw.git;protocol=https"
PSA_LIB_SRC ?= "git://github.com/ARM-software/psa-arch-tests.git;protocol=https"
PSA_ARCH_TESTS_SRC_PATH = "../psa-arch-tests"

SRCBRANCH_smw = "release/version_6.x"
SRCBRANCH_psa = "main"
SRCREV_smw = "d1926f8d946a407b34fc652a4760e6a9b0dc6511" 
SRCREV_psa = "463cb95ada820bc6f758d50066cf8c0ed5cc3a02"
SRCREV_FORMAT = "smw_psa"

inherit cmake features_check python3native

REQUIRED_MACHINE_FEATURES = "optee"

PACKAGECONFIG ??= "${PACKAGECONFIG_DRIVERS} ${PACKAGECONFIG_FEATURES}"
PACKAGECONFIG_DRIVERS                = ""
PACKAGECONFIG_DRIVERS:mx8x-nxp-bsp   = "ele-seco"
PACKAGECONFIG_DRIVERS:mx8ulp-nxp-bsp = "ele"
PACKAGECONFIG_DRIVERS:mx91-nxp-bsp   = "ele"
PACKAGECONFIG_DRIVERS:mx93-nxp-bsp   = "ele"
PACKAGECONFIG_DRIVERS:mx937-nxp-bsp  = "ele ela"
PACKAGECONFIG_DRIVERS:mx943-nxp-bsp  = "ele ela"
PACKAGECONFIG_DRIVERS:mx95-nxp-bsp   = "ele"
PACKAGECONFIG_DRIVERS:mx952-nxp-bsp  = "ele ela"

PACKAGECONFIG_FEATURES               = ""
PACKAGECONFIG_FEATURES:mx91-nxp-bsp  = "tls"
PACKAGECONFIG_FEATURES:mx93-nxp-bsp  = "tls tpm2"
PACKAGECONFIG_FEATURES:mx937-nxp-bsp = "tls"
PACKAGECONFIG_FEATURES:mx943-nxp-bsp = "tls"
PACKAGECONFIG_FEATURES:mx95-nxp-bsp  = "tls"
PACKAGECONFIG_FEATURES:mx952-nxp-bsp = "tls"

PACKAGECONFIG[ele] = "-DELE_ROOT=${STAGING_DIR_HOST},,imx-secure-enclave,,,ele-seco"
PACKAGECONFIG[ele-seco] = "-DSECO_ROOT=${STAGING_DIR_HOST},,imx-secure-enclave-seco,,,ele"
PACKAGECONFIG[ela] = "-DENABLE_ELA=ON,-DENABLE_ELA=OFF,imx-secure-enclave-prime"
PACKAGECONFIG[tls] = "-DENABLE_TLS=ON,-DENABLE_TLS=OFF,openssl"
PACKAGECONFIG[tpm2] = "-DTSS2_ROOT=${STAGING_DIR_HOST},,tpm2-tss"

CFLAGS[unexport] = "1"
CPPFLAGS[unexport] = "1"
AS[unexport] = "1"
LD[unexport] = "1"

# setting the linker options
TARGET_LDFLAGS:remove = "${DEBUG_PREFIX_MAP}"

EXTRA_OECMAKE = " \
    -DYOCTO_BUILD=ON \
    -DTA_DEV_KIT_ROOT=${TA_DEV_KIT_DIR} \
    -DTEEC_ROOT=${STAGING_DIR_HOST} \
    -DJSONC_ROOT="${COMPONENTS_DIR}/${TARGET_ARCH}/json-c/usr" \
    -DPSA_ARCH_TESTS_SRC_PATH=${PSA_ARCH_TESTS_SRC_PATH} \
    -DTEE_TA_DESTDIR=${nonarch_base_libdir} \
"

OECMAKE_TARGET_COMPILE += "build_tests"
OECMAKE_TARGET_INSTALL += "install_tests"

PACKAGES =+ "${PN}-tests"

FILES:${PN} += "${nonarch_base_libdir}/optee_armtz/*"
FILES:${PN} += "${datadir}/${BPN}-cli/*"
FILES:${PN} += "${datadir}/${BPN}/config/*"
RDEPENDS:${PN} = "bash"

INSANE_SKIP:${PN}-dbg = "buildpaths"

FILES:${PN}-tests = "${bindir}/*test*"
FILES:${PN}-tests += "${datadir}/${BPN}/tests/*"
FILES:${PN}-tests += "${datadir}/${BPN}/pkcs11/tests/*"
FILES:${PN}-tests += "${datadir}/${BPN}-cli/tests/*"

RDEPENDS:${PN}-tests = "cmake"
INSANE_SKIP:${PN}-tests = "buildpaths"

PACKAGE_ARCH = "${MACHINE_SOCARCH}"

COMPATIBLE_MACHINE = "(imx-nxp-bsp)"
