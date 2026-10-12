SRCBRANCH = "imx-4.21.y"
XEN_SRC ?= "git://github.com/nxp-imx/imx-xen.git;protocol=https"
SRC_URI = " ${XEN_SRC};branch=${SRCBRANCH} \
            file://0001-ARM-Drop-ThumbEE-support.patch"
SRCREV = "b2bb0d417533f077f74cbd31fd096a4c830c128e"
XEN_REL = "4.21.imx"
PV = "${XEN_REL}+stable"
