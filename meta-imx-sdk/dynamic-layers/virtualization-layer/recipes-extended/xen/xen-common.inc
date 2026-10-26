SRCBRANCH = "lf-6.18.54_2.2.0"
XEN_SRC ?= "git://github.com/nxp-imx/imx-xen.git;protocol=https"
SRC_URI = " ${XEN_SRC};branch=${SRCBRANCH} \
            file://0001-ARM-Drop-ThumbEE-support.patch"
SRCREV = "4b356905c7cc4a61315f3751679707ddc5d64447" 
XEN_REL = "4.21.imx"
PV = "${XEN_REL}+stable"
