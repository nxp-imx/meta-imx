PACKAGECONFIG ?= "egl ${@bb.utils.filter('DISTRO_FEATURES', 'wayland x11', d)}"

PACKAGECONFIG[egl] = ",,virtual/egl"
PACKAGECONFIG[x11] = ",,libxcb libx11 libxrandr"

CTSDIR = "/opt/${BPN}"

# Keep both the BSP manifest and newer meta-openembedded revisions usable.
NXP_CTS_3_2_14_PATCH_DIR := "${THISDIR}/opengl-es-cts-3.2.14:"
FILESEXTRAPATHS:prepend = "${@d.getVar('NXP_CTS_3_2_14_PATCH_DIR') if d.getVar('PV') in ('3.2.14.0', '3.2.14.1') else ''}"

SRC_URI:append = "${@bb.utils.contains_any('PV', '3.2.14.0 3.2.14.1', ' \
    file://0001-MGS-4031-Report-NotSupported-for-OpenVG-tests-on-non.patch \
    file://0002-CL489625-escts-3.2.8-Fix-escts3.2.8-fail-on-8mm-boar.patch \
', '', d)}"
