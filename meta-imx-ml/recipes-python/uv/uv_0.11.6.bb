SUMMARY = "uv - An extremely fast Python package manager, written in Rust"
DESCRIPTION = "uv is a fast Python package installer and resolver written in Rust by Astral."
HOMEPAGE = "https://github.com/astral-sh/uv"
LICENSE = "MIT | Apache-2.0"
LIC_FILES_CHKSUM = "\
    file://LICENSE-APACHE;md5=86d3f3a95c324c9479bd8986968f4327 \
    file://LICENSE-MIT;md5=45674e482567aa99fe883d3270b11184 \
"

DEPENDS += "\
    openssl \
    zlib \
"

SRC_URI = "git://github.com/astral-sh/uv.git;protocol=https;branch=main"
SRCREV = "65950801cc3c609b65be34938bb407ab6e30a9fe"

inherit cargo pkgconfig

require uv-crates.inc

export OPENSSL_DIR = "${STAGING_DIR_HOST}${prefix}"
export OPENSSL_LIB_DIR = "${STAGING_LIBDIR}"
export OPENSSL_INCLUDE_DIR = "${STAGING_INCDIR}"

RDEPENDS:${PN} += "python3-core"
INSANE_SKIP:${PN} += "already-stripped"
