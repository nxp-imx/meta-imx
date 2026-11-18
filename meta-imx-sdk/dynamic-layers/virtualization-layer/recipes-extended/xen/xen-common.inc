SRCBRANCH = "lf-6.18.54_2.2.0"
XEN_SRC ?= "git://github.com/nxp-imx/imx-xen.git;protocol=https"
SRC_URI = " ${XEN_SRC};branch=${SRCBRANCH} \
            file://0001-ARM-Drop-ThumbEE-support.patch"
SRCREV = "c33da9dc5736b602eb7ea9b595e2b8ed47f36b04"
XEN_REL = "4.21.imx"
PV = "${XEN_REL}+stable"
