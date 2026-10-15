FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

DEPENDS:append:imx-nxp-bsp = " readline"

SRC_URI:remove:imx-nxp-bsp = "http://w1.fi/releases/wpa_supplicant-${PV}.tar.gz \
                              file://0001-macsec_linux-Hardware-offload-requires-Linux-headers.patch \
"
SRC_URI:remove = "file://0002-defconfig-Update-Opportunistic-Wireless-Encryption-O.patch \
                  file://0004-defconfig-Uncomment-CONFIG_IEEE80211BE-y.patch"

SRC_URI:append:imx-nxp-bsp = " ${FSL_MIRROR}/wpa_supplicant-${PV}-${IMX_SRCREV_ABBREV}.tar.gz"
IMX_SRCREV_ABBREV = "fe03c932"
SRC_URI[sha256sum] = "169d08ad4461d2879b5cde69a48f7b3b96bf9566874fea49944df8a08493ca0d"

S = "${UNPACKDIR}/wpa_supplicant-${PV}-${IMX_SRCREV_ABBREV}"

do_configure:append:imx-nxp-bsp () {
    # Use NXP version of defconfig
    cp wpa_supplicant/defconfig wpa_supplicant/.config
}
