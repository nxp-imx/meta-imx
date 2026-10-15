FILESEXTRAPATHS:prepend:imx-nxp-bsp := "${THISDIR}/${PN}:"

# Use NXP customized version
SRC_URI:remove:imx-nxp-bsp = "http://w1.fi/releases/hostapd-${PV}.tar.gz"
SRC_URI:append:imx-nxp-bsp = " ${FSL_MIRROR}/${BP}-${IMX_SRCREV_ABBREV}.tar.gz"
IMX_SRCREV_ABBREV = "fe03c932"
SRC_URI[sha256sum] = "d5c1005e1a998c63ffb3dbfdddf711e1756a301e664d34265823bc5c38513f45"

S = "${UNPACKDIR}/${BP}-${IMX_SRCREV_ABBREV}"

do_configure:append() {
    # Use NXP defconfig
    install -m 0644 ${B}/hostapd/defconfig ${B}/hostapd/.config
}
