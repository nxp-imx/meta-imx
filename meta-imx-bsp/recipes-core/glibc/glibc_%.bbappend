# Workaround for oe-core glibc-package.inc missing ${MLPREFIX} on runtime
# dependencies (YOCIMX-9816). The upstream RDEPENDS overrides are correct in
# name but lack the multilib prefix, so lib32 variants fail to resolve.
RDEPENDS:${MLPREFIX}libnss-db = "${PN}-utils"
RDEPENDS:${PN}-dev = "${MLPREFIX}linux-libc-headers-dev"
