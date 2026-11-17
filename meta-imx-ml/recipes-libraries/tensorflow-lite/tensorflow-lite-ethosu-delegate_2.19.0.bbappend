
require tensorflow-lite-${PV}.inc

SRCBRANCH_ethosu = "lf-6.18.54_2.2.0"
SRCREV_ethosu = "8838e02276ada9e3c56281a37665aa80036b43bb"
SRC_URI:remove = "file://0001-ethosu_drv.h-Fix-gcc15-build-issues.patch"

DEPENDS += "ethos-u-vela"

RDEPENDS:${PN} += "tensorflow-lite ethos-u-vela"
